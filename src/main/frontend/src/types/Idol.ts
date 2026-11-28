import type {IdolMember} from "./IdolMember.ts";
import type {Album} from "./Album.ts";
import type {Song} from "./Song.ts";
import type {Member} from "./Member.ts";

export interface Idol {
    id: number;
    name: string;
    groupType: string;
    sex: string;
    debut: string;
    idolGroupMember: IdolMember[];
    album: Album[];
    fandom: Member[];
    songIdolMember: Song[];
}