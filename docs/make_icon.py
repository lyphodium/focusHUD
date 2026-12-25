"""Generates the 32x32 -> 256x256 Ambar-Bochka Team icon for focusHUD (hud_emerald)."""
import sys
from pathlib import Path

KIT_DIR = Path(r"C:\Users\nokea\IdeaProjects\Ambar-IconKit")
sys.path.insert(0, str(KIT_DIR))
from icon_system import make_canvas, export_icon  # noqa: E402

CATEGORY = "hud_emerald"

HEART = [
    ".oo.oo.",
    "oWwoRro",
    "oRRRRro",
    ".oRRro.",
    "..oro..",
    "...o...",
]

HEART_COLS = {
    "o": (10, 10, 10, 255),
    "W": (255, 228, 228, 255),
    "w": (255, 130, 130, 255),
    "R": (240, 48, 48, 255),
    "r": (162, 20, 24, 255),
}


def blend(fg, bg, alpha):
    return (
        round(fg[0] * alpha + bg[0] * (1.0 - alpha)),
        round(fg[1] * alpha + bg[1] * (1.0 - alpha)),
        round(fg[2] * alpha + bg[2] * (1.0 - alpha)),
        255,
    )


def main() -> None:
    out_dir = Path(__file__).resolve().parent
    target = out_dir.parent / "src" / "main" / "resources" / "assets" / "focushud" / "icon.png"
    c = make_canvas(CATEGORY)

    # Row 1: 3 Minecraft hearts fading left -> right (100%, 58%, 28%)
    for (ox, oy, alpha) in ((5, 6, 1.0), (13, 6, 0.58), (21, 6, 0.28)):
        for y, row in enumerate(HEART):
            for x, ch in enumerate(row):
                if ch == ".":
                    continue
                px, py = ox + x, oy + y
                c[py][px] = blend(HEART_COLS[ch], c[py][px], alpha)

    # Row 2: XP bar fading left -> right
    for x in range(5, 27):
        t = (x - 5) / 21.0
        a = max(0.24, 1.0 - 0.76 * t)
        for y in (14, 15, 16):
            fg = (12, 16, 12, 255) if (x in (5, 26) or y in (14, 16)) else (128, 255, 64, 255)
            c[y][x] = blend(fg, c[y][x], a)

    # Row 3: 3 hotbar slots fading left -> right (100%, 58%, 28%)
    for idx, sx in enumerate((5, 13, 21)):
        a = (1.0, 0.58, 0.28)[idx]
        for yy in range(19, 25):
            for xx in range(sx, sx + 6):
                if xx in (sx, sx + 5) or yy in (19, 24):
                    fg = (16, 20, 18, 255)
                elif xx in (sx + 1, sx + 4) or yy in (20, 23):
                    fg = (222, 230, 226, 255) if idx == 0 else (186, 198, 192, 255)
                else:
                    fg = (76, 88, 84, 255)
                c[yy][xx] = blend(fg, c[yy][xx], a)

    export_icon(c, str(target), size_px=256)
    print("Saved", target)


if __name__ == "__main__":
    main()
