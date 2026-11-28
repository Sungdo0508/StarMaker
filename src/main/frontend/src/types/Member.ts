import type {Idol} from "./Idol.ts";

export interface Member {
    id: number;
    name: string;
    email: string;
    password: string;
    nickname: string;
    role: string;
    fans: Idol[];
    birthday: string;
    address: string;
    phone: number;
    point: number;
    level: number;

}