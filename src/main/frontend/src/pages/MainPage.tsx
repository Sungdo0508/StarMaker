import React from "react";
import type { IdolMember } from "../types/IdolMember.ts";
import type { Album } from "../types/Album.ts";
import type Idol from "../types/Idol.ts";


export default function MainPage() {
    const [isAddingIdol, setIsAddingIdol] = React.useState<boolean>(false);
    const [idol, setIdol] = React.useState<Partial<Idol>>({});
    const [idolMember, setIdolMember] = React.useState<Partial<IdolMember>>({});
    const [album, setAlbum] = React.useState<Partial<Album>>({});
    const [idolList, setIdolList] = React.useState<Idol[]>([]);
    const [isEditingIdol ,setIsEditingIdol] = React.useState<boolean>(false);
    const [updateIdol, setUpdateIdol] = React.useState<Partial<Idol>>({});

    const isModalOpen = isAddingIdol || isEditingIdol;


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
                await getIdolList();
                alert("아이돌이 성공적으로 등록되었습니다.")
            } else {
                alert("아이돌 객체 생성에 실패했습니다,");
            }

        }
    }
    const openCreateIdolModal = () => {
        setIsAddingIdol(prev => !prev);
    }

    React.useEffect(() => {
        void getIdolList();
    }, []);

    const getIdolList = async () => {
        const response = await fetch("/api/idols");

        if (response.ok) {
            const data = await response.json();
            setIdolList(data);
        }
    };

    const editIdol = async () => {
        if (updateIdol.id == null) {
            alert("수정할 아이돌이 선택되지 않았습니다.");
            return;
        }
        const idolData = await fetch(`/api/idols/${updateIdol.id}`, {
            method: "PATCH",
            headers: {"Content-Type": "application/json"},
            body: JSON.stringify(updateIdol)
        });
        if (idolData.ok ) {
            setIsEditingIdol(false);
            setUpdateIdol({});
            await getIdolList();
            alert("아이돌이 성공적으로 수정되었습니다.")
        }
        else {
            alert("아이돌 수정을 실패했습니다")
        }
    }

    const openEditIdolModal = (item: Idol) => {
        setUpdateIdol({...item});
        setIsEditingIdol(true);
    }

    return (
            <div className="main-content">
                {!isModalOpen && (
                <div className="main-zone">
                    <p className="site-name">STARMAKER</p>
                    <button className= "add-idolTap-button btn-primary"
                            onClick={() => openCreateIdolModal()}>아이돌 추가 </button>
                        {idolList.map(item => (
                            <div className="idol-content" key={item.id}>
                                <a href={`/api/idols/${encodeURIComponent(item.engName)}`}>
                                    {item.name}
                                </a>
                                <button className="edit-idol btn-primary"
                                        onClick={() => openEditIdolModal(item)}> 수정하기
                                </button>
                            </div>
                        ))
                        }
                </div>
                )
                }
                    {isAddingIdol && (
                        <div className="add-modal modal-overlay">
                            <div className="add-idol-zone modal-content">
                                <button type="button" className="close-button" onClick={() => setIsAddingIdol(false)}>X</button>
                                <input type="text" name="name" className="add-idol-name"
                                       value={idol.name ?? ""} placeholder="이름"
                                       onChange={(e) => setIdol({...idol, name: e.target.value})}
                                />
                                <input type="text" name="engName" className="add-idol-engName"
                                       value={idol.engName ?? ""} placeholder="영어 이름"
                                       onChange={(e) => setIdol({...idol, engName: e.target.value})}
                                />
                                <select name="groupType" className="select-idol-groupType" value={idol.groupType ?? ""}
                                    onChange={(e) => setIdol({...idol, groupType: e.target.value})}>
                                    <option value="">그룹 유형 선택</option>
                                    <option value="GROUP">그룹</option>
                                    <option value="SOLO">솔로</option>
                                </select>
                                <select name="sex" className="select-idol-sex" value={idol.sex ?? ""}
                                    onChange={(e) => setIdol({...idol, sex: e.target.value})}>
                                    <option value="">성별 선택</option>
                                    <option value="MALE">보이그룹/남성</option>
                                    <option value="FEMALE">걸그룹/여성</option>
                                    <option value="MIXED">혼성</option>
                                </select>
                                <input type="date" name="debut" className="add-debut-date" placeholder="데뷔일"
                                       value={idol.debut ?? ""}
                                       onChange={(e) => setIdol({...idol, debut: e.target.value})}>
                                </input>
                                <input type="text" name="idolMember" className="add-idol-member" placeholder="멤버 추가"
                                       value={idolMember.name ?? ""}
                                       onChange={(e) => setIdolMember({...idolMember, name: e.target.value})}/>
                                <input type="text" name="album" className="add-idol-album" placeholder="앨범 추가"
                                   value={album.name ?? ""}
                                   onChange={(e) => setAlbum({...album, name: e.target.value})}
                                />
                                <input type="text" name="fandomName" className="add-idol-fandom" placeholder="팬덤"
                                   value={idol.fandomName ?? ""}
                                   onChange={(e) => setIdol({...idol, fandomName: e.target.value})}
                                />
                                <button type="button" className="add-idol-button btn-primary" onClick={createIdol}>
                                    추가하기
                                </button>
                            </div>
                        </div>
                    )
                    }

                    {isEditingIdol && (
                        <div className="edit-idol-zone modal-overlay">
                            <div className="edit-idol-zone modal-content">
                                <button type="button" className="close-button" onClick={() => setIsEditingIdol(false)}>X</button>
                                <input type="text" name="name" className="edit-idol-name"
                                   value={updateIdol.name ?? ""}
                                   onChange={(e) => setUpdateIdol({...updateIdol, name: e.target.value})}>
                                </input>
                                <input type="text" name="engName" className="edit-idol-engName"
                                       value={updateIdol.engName}
                                       onChange={(e) => setUpdateIdol({...updateIdol, engName: e.target.value})}>
                                </input>
                                <select name="groupType" className="edit-idol-groupType"
                                    value={updateIdol.groupType ?? ""}
                                    onChange={(e) => setUpdateIdol({...updateIdol, groupType: e.target.value})}>
                                    <option value="GROUP">그룹</option>
                                    <option value="SOLO">솔로</option>
                                </select>
                                <select name="sex" className="edit-idol-sex"
                                    value={updateIdol.sex}
                                    onChange={(e) => setUpdateIdol({...updateIdol, sex: e.target.value})}>
                                    <option value="MALE">보이그룹/남성</option>
                                    <option value="FEMALE">걸그룹/여성</option>
                                    <option value="MIXED">혼성</option>
                                </select>
                                <input type="date" name="debut" className="edit-debut-date"
                                       value={updateIdol.debut}
                                       onChange={(e) => setUpdateIdol({...updateIdol, debut: e.target.value})}>
                                </input>
                                <input type="text" name="fandomName" className="edit-idol-fandom"
                                   value={updateIdol.fandomName}
                                   onChange={(e) => setUpdateIdol({...updateIdol, fandomName: e.target.value})}>
                                </input>
                                <button type="button" className="edit-idol-button btn-primary" onClick={editIdol} >
                                수정하기
                                </button>
                            </div>
                        </div>
                    )
                    }

            </div>
    )
}

