
/*function showTasks(){
    let taskList = document.getElementById("taskList");
    
    if(!taskList){
        return ;
    }

    taskList.innerHTML = "";
    let taskArray = JSON.parse(localStorage.getItem("tasks")) || [];

    for(let i=0; i<taskArray.length; i++){
        taskList.innerHTML +=  `
        <tr>
            <td>${taskArray[i]}</td>
            <td>
                <button onclick="deleteTask(${i})">Delete</button>
            </td>
        </tr>
        `;
    }
}

function deleteTask(index){
    let taskArray = JSON.parse(localStorage.getItem("tasks"));
    taskArray.splice(index,1);
    localStorage.setItem("tasks", JSON.stringify(taskArray));
    showTasks();
}*/