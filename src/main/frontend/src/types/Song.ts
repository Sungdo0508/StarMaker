import type {IdolMember} from "./IdolMember.ts";

export interface Song {
    id: number;
    songName: string;
    isTitle: boolean;
    songInAlbum: string;
    songIdolMember: IdolMember[];
    length: string;
}