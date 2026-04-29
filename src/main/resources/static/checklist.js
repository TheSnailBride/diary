// // const list = document.getElementById("list");
// // const createBtn = document.getElementById("create-btn");
// //
// // let todos = [];
// //
// // // 초기 할 일 목록 6개 생성
// // for (let i = 0; i < 6; i++) {
// //     todos.push({
// //         id: new Date().getTime() + i,
// //         text: "",
// //         complete: false
// //     });
// // }
// //
// // createBtn.addEventListener('click', createNewTodo);
// //
// // function createNewTodo(){
// //     if (todos.length >= 6) {
// //         return;
// //     }
// //
// //     const item = {
// //         id: new Date().getTime(),
// //         text: "",
// //         complete: false
// //     }
// //
// //     todos.unshift(item);
// //
// //     const {itemEl, inputEl, editBtnEl, removeBtnEl} = createTodoElement(item);
// //
// //     list.prepend(itemEl);
// //
// //     inputEl.removeAttribute("disabled");
// //
// //     inputEl.focus();
// //     saveToLocalStorage();
// // }
// //
// // function createTodoElement(item){
// //     const itemEl = document.createElement('div');
// //     itemEl.classList.add('item');
// //
// //     const checkboxEl = document.createElement('input');
// //     checkboxEl.type = 'checkbox';
// //     checkboxEl.checked = item.complete;
// //
// //     if(item.complete){
// //         itemEl.classList.add("complete");
// //     }
// //
// //     const inputEl = document.createElement("input");
// //     inputEl.type = "text";
// //     inputEl.value = item.text;
// //     inputEl.setAttribute("disabled", "");
// //
// //     const actionsEl = document.createElement("div");
// //     actionsEl.classList.add("actions");
// //
// //     const editBtnEl = document.createElement("button");
// //     editBtnEl.classList.add("material-icons");
// //     editBtnEl.innerText = "edit";
// //
// //     const removeBtnEl = document.createElement("button");
// //     removeBtnEl.classList.add("material-icons", "remove-btn");
// //     removeBtnEl.innerText = "remove_circle";
// //
// //     checkboxEl.addEventListener("change", () => {
// //         item.complete = checkboxEl.checked;
// //
// //         if(item.complete){
// //             itemEl.classList.add("complete");
// //         } else {
// //             itemEl.classList.remove("complete");
// //         }
// //         saveToLocalStorage();
// //     })
// //
// //     inputEl.addEventListener("input", () => {
// //         item.text = inputEl.value;
// //     })
// //
// //     inputEl.addEventListener("blur", () => {
// //         inputEl.setAttribute("disabled", "");
// //         saveToLocalStorage();
// //     })
// //
// //     editBtnEl.addEventListener("click", () => {
// //         inputEl.removeAttribute("disabled");
// //         inputEl.focus();
// //     })
// //
// //     removeBtnEl.addEventListener("click", () => {
// //         todos = todos.filter(t => t.id != item.id);
// //
// //         itemEl.remove();
// //         saveToLocalStorage();
// //     })
// //
// //     actionsEl.append(editBtnEl);
// //     actionsEl.append(removeBtnEl);
// //
// //     itemEl.append(checkboxEl);
// //     itemEl.append(inputEl);
// //     itemEl.append(actionsEl);
// //
// //     return { itemEl, inputEl, editBtnEl, removeBtnEl}
// // }
// //
// // function saveToLocalStorage() {
// //     const data = JSON.stringify(todos);
// //     localStorage.setItem("my_todos", data);
// // }
// //
// // function loadFromLocalStorage() {
// //     const data = localStorage.getItem("my_todos");
// //     if(data){
// //         todos = JSON.parse(data);
// //     }
// // }
// //
// // function displayTodo(){
// //     loadFromLocalStorage();
// //     for(let i = 0; i < todos.length; i++){
// //         const item = todos[i];
// //         const { itemEl } = createTodoElement(item);
// //         list.append(itemEl);
// //     }
// // }
// //
// // // 초기 할 일 목록 표시
// // displayTodo();
//
// const list = document.getElementById("list");
// const createBtn = document.getElementById("create-btn");
//
// let todos = [];
//
// // 초기 할 일 목록 6개 생성
// for (let i = 0; i < 6; i++) {
//     todos.push({
//         id: new Date().getTime() + i,
//         name: `task ${i + 1}`,
//         text: "",
//         complete: false
//     });
// }
//
// createBtn.addEventListener('click', createNewTodo);
//
// function createNewTodo() {
//     if (todos.length >= 6) {
//         return;
//     }
//
//     const item = {
//         id: new Date().getTime(),
//         name: `task ${todos.length + 1}`,
//         text: "",
//         complete: false
//     };
//
//     todos.unshift(item);
//
//     const { itemEl, inputEl, editBtnEl, removeBtnEl } = createTodoElement(item);
//
//     list.prepend(itemEl);
//
//     inputEl.removeAttribute("disabled");
//
//     inputEl.focus();
//     saveToLocalStorage();
//     updateForm();
// }
//
// function createTodoElement(item) {
//     const itemEl = document.createElement('div');
//     itemEl.classList.add('item');
//
//     const checkboxEl = document.createElement('input');
//     checkboxEl.type = 'checkbox';
//     checkboxEl.checked = item.complete;
//
//     if (item.complete) {
//         itemEl.classList.add("complete");
//     }
//
//     const inputEl = document.createElement("input");
//     inputEl.type = "text";
//     inputEl.value = item.text;
//     inputEl.setAttribute("disabled", "");
//
//     const actionsEl = document.createElement("div");
//     actionsEl.classList.add("actions");
//
//     const editBtnEl = document.createElement("button");
//     editBtnEl.classList.add("material-icons");
//     editBtnEl.innerText = "edit";
//
//     const removeBtnEl = document.createElement("button");
//     removeBtnEl.classList.add("material-icons", "remove-btn");
//     removeBtnEl.innerText = "remove_circle";
//
//     checkboxEl.addEventListener("change", () => {
//         item.complete = checkboxEl.checked;
//
//         if (item.complete) {
//             itemEl.classList.add("complete");
//         } else {
//             itemEl.classList.remove("complete");
//         }
//         saveToLocalStorage();
//         updateForm();
//     });
//
//     inputEl.addEventListener("input", () => {
//         item.text = inputEl.value;
//     });
//
//     inputEl.addEventListener("blur", () => {
//         inputEl.setAttribute("disabled", "");
//         saveToLocalStorage();
//         updateForm();
//     });
//
//     editBtnEl.addEventListener("click", () => {
//         inputEl.removeAttribute("disabled");
//         inputEl.focus();
//     });
//
//     removeBtnEl.addEventListener("click", () => {
//         todos = todos.filter(t => t.id != item.id);
//
//         itemEl.remove();
//         saveToLocalStorage();
//         updateForm();
//     });
//
//     actionsEl.append(editBtnEl);
//     actionsEl.append(removeBtnEl);
//
//     itemEl.append(checkboxEl);
//     itemEl.append(inputEl);
//     itemEl.append(actionsEl);
//
//     return { itemEl, inputEl, editBtnEl, removeBtnEl };
// }
//
// function saveToLocalStorage() {
//     const data = JSON.stringify(todos);
//     localStorage.setItem("my_todos", data);
// }
//
// function loadFromLocalStorage() {
//     const data = localStorage.getItem("my_todos");
//     if (data) {
//         todos = JSON.parse(data);
//     }
// }
//
// function displayTodo() {
//     loadFromLocalStorage();
//     for (let i = 0; i < todos.length; i++) {
//         const item = todos[i];
//         const { itemEl } = createTodoElement(item);
//         list.append(itemEl);
//     }
// }
//
// function updateForm() {
//     const form = document.getElementById("todoForm");
//     form.innerHTML = "";
//     todos.forEach(todo => {
//         const input = document.createElement("input");
//         input.type = "hidden";
//         input.name = "todos";
//         input.value = JSON.stringify(todo);
//         form.appendChild(input);
//     });
// }
//
// displayTodo();
// updateForm();
//
