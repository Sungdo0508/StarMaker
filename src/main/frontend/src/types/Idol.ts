import type {IdolMember} from "./IdolMember.ts";
import type {Album} from "./Album.ts";


export default interface Idol {
    id: number;
    name: string;
    engName: string;
    groupType: string;
    sex: string;
    debut: string;
    idolGroupMember: IdolMember[];
    album: Album[];
    fandomName: string;
}