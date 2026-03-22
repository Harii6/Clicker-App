const AutoClickerApi = new ApiHandler(
    "http://localhost:8080/api/autoclickers",
    "AutoClickersList",
    [
        { id: "name", inputId: "AutoClickerNameInput" },
        { id: "cost", inputId: "AutoClickerCostInput" },
        { id: "cps", inputId: "cpsInput" },
        { id: "title", inputId: "titleInput" }
    ]
);



document.getElementById("addAutoClickerBtn")
    .addEventListener('click', () => AutoClickerApi.create());

document.getElementById("updateAutoClickerBtn")
    .addEventListener('click', () => AutoClickerApi.update("AutoClickerID"));

document.getElementById("deleteAutoClickerBtn")
    .addEventListener('click', () => AutoClickerApi.delete("AutoClickerID"));

document.getElementById("loadAutoClickerBtn")
    .addEventListener('click', () => AutoClickerApi.loadAll());

document.getElementById("loadAutoClickerBtnOne")
    .addEventListener('click', () => AutoClickerApi.loadOne("AutoClickerID"));