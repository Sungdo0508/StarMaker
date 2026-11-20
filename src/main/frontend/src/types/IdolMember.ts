import type {Idol} from "./Idol.ts";
import type {Song} from "./Song.ts";

export interface IdolMember {
    id: number;
    name: string;
    idol: Idol[];
    nationality: string;
    birthday: string;
    groupMembers: Idol[];
    sungSongs: Song[];
}