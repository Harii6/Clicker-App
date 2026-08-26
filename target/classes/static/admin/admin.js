const AutoClickerApi = new ApiHandler(
    "http://localhost:8081/api/autoclickers",
    "autoClickerTable",
    [
        { id: "name", inputId: "name" },
        { id: "cost", inputId: "cost" },
        { id: "cps", inputId: "cps_autoclicker" },
        { id: "title", inputId: "title" }
    ]
);

const UpgradeApi = new ApiHandler(
    "http://localhost:8081/api/upgrades",
    "upgradeTable",
    [
         { id: "name", inputId: "name" },
         { id: "cost", inputId: "cost" },
         { id: "title", inputId: "title" },
         { id: "cpsMulti", inputId: "cpsMulti_upgrade" },
         { id: "clickMulti", inputId: "clickMulti_upgrade" }
    ]
);

function getApi() {
    const type = document.getElementById("entityType").value;
    return type === "autoclicker" ? AutoClickerApi : UpgradeApi;
}

document.getElementById("createBtn").addEventListener("click", () => getApi().create());

document.getElementById("updateBtn").addEventListener("click", () => {
    const id = document.getElementById("idInput").value;
    getApi().update("idInput");
});

document.getElementById("deleteBtn").addEventListener("click", () => {
    const id = document.getElementById("idInput").value;
    getApi().delete("idInput");
});

document.getElementById("getOneBtn").addEventListener("click", () => {
    getApi().loadOne("idInput");
});

document.getElementById("getAllBtn").addEventListener("click", () => {
    getApi().loadAll();
});