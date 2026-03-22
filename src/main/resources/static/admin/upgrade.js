const UpgradeApi = new ApiHandler(
    "http://localhost:8080/api/upgrades",
    "upgradesList", // your UL id (though this name is bad, fix it later)
    [
        { id: "name", inputId: "nameUpgradeInput" },
        { id: "cost", inputId: "costUpgradeInput" },
        { id: "title", inputId: "titleUpgradeInput" },
        { id: "cpsMulti", inputId: "cpsMultiUpgradeInput" },
        { id: "clickMulti", inputId: "clickMultiUpgradeInput" }
    ]
);

// FIXED: using the correct variable (UpgradeApi, not employeeApi)
document.getElementById("addUpgradeBtn")
    .addEventListener('click', () => UpgradeApi.create());

document.getElementById("updateUpgradeBtn")
    .addEventListener('click', () => UpgradeApi.update("UpgradeID"));

document.getElementById("deleteUpgradeBtn")
    .addEventListener('click', () => UpgradeApi.delete("UpgradeID"));

document.getElementById("loadUpgradeBtn")
    .addEventListener('click', () => UpgradeApi.loadAll());

document.getElementById("loadUpgradeBtnOne")
    .addEventListener('click', () => UpgradeApi.loadOne("UpgradeID"));