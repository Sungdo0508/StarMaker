import type {IdolMember} from "./IdolMember.ts";
import type {Album} from "./Album.ts";
import type {Member} from "./Member.ts";


export default interface Idol {
    id: number;
    name: string;
    groupType: string;
    sex: string;
    debut: string;
    idolGroupMember: IdolMember[];
    album: Album[];
    fandomName: string;
    fandom: Member[];
}