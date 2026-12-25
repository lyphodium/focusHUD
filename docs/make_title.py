"""Pixel-art Minecraft-style title banner for focusHUD. Hand-built glyph grids, NEAREST upscale only."""
from PIL import Image

OUT = r"C:\Users\nokea\IdeaProjects\focusHUD\docs\title.png"

# 5x7 block glyphs
G = {
    "F": ["#####", "#....", "#....", "####.", "#....", "#....", "#...."],
    "O": [".###.", "#...#", "#...#", "#...#", "#...#", "#...#", ".###."],
    "C": [".####", "#....", "#....", "#....", "#....", "#....", ".####"],
    "U": ["#...#", "#...#", "#...#", "#...#", "#...#", "#...#", ".###."],
    "S": [".####", "#....", "#....", ".###.", "....#", "....#", "####."],
    "H": ["#...#", "#...#", "#...#", "#####", "#...#", "#...#", "#...#"],
    "D": ["####.", "#...#", "#...#", "#...#", "#...#", "#...#", "####."],
}

# Small gap between words via " "
SEQ = ["F", "O", "C", "U", "S", " ", "H", "U", "D"]

# Palette: gold ramp top to bottom, dark bronze extrusion, ink outline, 4x4 checkerboard
FACE = [
    (255, 240, 160),
    (255, 226, 122),
    (244, 190, 66),
    (232, 162, 54),
    (206, 132, 38),
    (176, 108, 30),
    (150, 88, 24),
]
SIDE = (120, 66, 18)
SIDE2 = (88, 46, 14)
INK = (22, 14, 10)
BG_A = (26, 20, 16)
BG_B = (31, 24, 19)

cell = 2
gw = 5 * cell
gh = 7 * cell
gap = 3
space_w = 9
depth = 2
pad_x = 6
pad_y = 6

total_w = 0
for i, ch in enumerate(SEQ):
    total_w += space_w if ch == " " else gw
    if i < len(SEQ) - 1 and ch != " " and SEQ[i + 1] != " ":
        total_w += gap

w = pad_x * 2 + total_w + depth + 1
h = pad_y * 2 + gh + depth + 1

img = Image.new("RGBA", (w, h), (0, 0, 0, 0))
px = img.load()

for y in range(h):
    for x in range(w):
        px[x, y] = BG_A + (255,) if ((x // 4) + (y // 4)) % 2 == 0 else BG_B + (255,)

mask = set()
x0 = pad_x
for i, key in enumerate(SEQ):
    if key == " ":
        x0 += space_w
        continue
    rows = G[key]
    for gy, row in enumerate(rows):
        for gx, ch in enumerate(row):
            if ch == "#":
                for dy in range(cell):
                    for dx in range(cell):
                        mask.add((x0 + gx * cell + dx, pad_y + gy * cell + dy))
    x0 += gw
    if i < len(SEQ) - 1 and SEQ[i + 1] != " ":
        x0 += gap

# Extrusion down-right
for d in range(depth, 0, -1):
    col = SIDE if d == 1 else SIDE2
    for (x, y) in mask:
        px[x + d, y + d] = col + (255,)

# 1px ink outline around face + extrusion
solid = set(mask)
for d in range(1, depth + 1):
    solid |= {(x + d, y + d) for (x, y) in mask}
for (x, y) in list(solid):
    for nx, ny in ((x - 1, y), (x + 1, y), (x, y - 1), (x, y + 1)):
        if (nx, ny) not in solid and 0 <= nx < w and 0 <= ny < h:
            px[nx, ny] = INK + (255,)

# Gold vertical face ramp
ys = sorted({y for _, y in mask})
y_min, y_max = ys[0], ys[-1]
for (x, y) in mask:
    t = (y - y_min) / max(1, (y_max - y_min))
    px[x, y] = FACE[min(len(FACE) - 1, int(t * len(FACE)))] + (255,)

# Subtle corner sparkles
for sx, sy in ((3, 3), (w - 4, 4), (w - 5, h - 5)):
    if 0 <= sx < w and 0 <= sy < h:
        px[sx, sy] = (255, 244, 190, 255)

big = img.resize((w * 8, h * 8), Image.Resampling.NEAREST)
big.save(OUT)
print("Saved", OUT, big.size)
