import type {Idol} from "./Idol.ts";
import type {Song} from "./Song.ts";

export interface Album {
    id: number;
    name: string;
    title: string;
    description: string;
    image: string;
    idolAlbum: Idol[];
    songInAlbum: Song[];
    albumReleaseDate: string;
}