import type Idol from "../types/Idol.ts";

export default function IdolPage(item: Idol) {
    return (
    <div className="idol-page main-zone">
        <p className="site-name">{item.name}</p>
    </div>
)
}