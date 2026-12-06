import React from "react";
import type { IdolMember } from "../types/IdolMember.ts";
import type { Album } from "../types/Album.ts";
import type Idol from "../types/Idol.ts";



export default function MainPage() {
    const [isAddingIdol, setIsAddingIdol] = React.useState<boolean>(false);
    const [idol, setIdol] = React.useState<Partial<Idol>>({});
    const [idolMember, setIdolMember] = React.useState<Partial<IdolMember>>({});
    const [album, setAlbum] = React.useState<Partial<Album>>({});

    const createIdol = async () => {
        {
            const response = await fetch("/api/idols", {
                method: "POST",
                headers: {"Content-Type": "application/json"},
                body: JSON.stringify(idol)}
            );

            if (response.ok) {
                setIsAddingIdol(false);
                setIdol({});
                alert("아이돌이 성공적으로 등록되었습니다.")
            } else {
                alert("아이돌 객체 생성에 실패했습니다,");
            }

        }
    }
    const openCreateIdolModal = () => {
        setIsAddingIdol(true);
    }

    return (
        <div className=
        'main-page bg-[skyblue] text-2xl border-3 border-[black]'>
            <button className= "add-idoltap-button bg-[#8eea32] justify-center border-2 border-amber-500 py-[0.25em] px-[1em]
            z-50 rounded-lg items-center fixed inset-y-0 overflow-y-auto p-6"
                    onClick={() => openCreateIdolModal()}>
                아이돌 추가
            </button>
            {isAddingIdol && (
            <div className="add-idol-zone">
                <input type="text" name="name" value={idol.name ?? ""}
                       onChange={(e) => setIdol({...idol, name: e.target.value})}
                       className="add-idol-name" placeholder="이름"/>
                <select name="groupType" className="select-idol-groupType" value={idol.groupType ?? ""}
                        onChange={(e) => setIdol({...idol, groupType: e.target.value})}>
                    <option value="">그룹 유형 선택</option>
                    <option value="GROUP">그룹</option>
                    <option value="SOLO">솔로</option>
                </select>
                <select name="sex" className="select-idol-sex" value={idol.sex ?? ""}
                        onChange={(e) => setIdol({...idol, sex: e.target.value})}>
                    <option value="">성별 선택</option>
                    <option value="MALE">보이그룹</option>
                    <option value="FEMALE">걸그룹</option>
                    <option value="MIXED">혼성</option>
                </select>
                <input type="date" name="debut" className="debut-date" placeholder="데뷔일" value={idol.debut ?? ""}
                       onChange={(e) => setIdol({...idol, debut: e.target.value})}>
                </input>
                <input type="text" name="idolMember" className="add-idol-member" placeholder="멤버 추가"
                       value={idolMember.name ?? ""}
                       onChange={(e) => setIdolMember({...idolMember, name: e.target.value})}/>
                <input type="text" name="album" className="add-idol-album" placeholder="앨범 추가"
                       value={album.name ?? ""}
                       onChange={(e) => setAlbum({...album, name: e.target.value})}
                />
                <input type="text" name="fandomName" className={"add-idol-fandom"} placeholder="팬덤"
                       value={idol.fandomName ?? ""}
                       onChange={(e) => setIdol({...idol, fandomName: e.target.value})}
                />
                <button type="button" className="add-idol-button" onClick={createIdol}>
                    추가하기
                </button>
            </div>
            )}
        </div>
    )
}

