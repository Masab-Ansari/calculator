function btn(e){

    var getInput = document.getElementById('input')
    getInput.value += e


}

function eq(){
    var getInput = document.getElementById('input')
    getInput.value = eval(getInput.value)
}


function deleted(){
    var getInput = document.getElementById('input')
    getInput.value = getInput.value.slice(0, -1)
}

function allclear(){
    var getInput = document.getElementById('input')
    getInput.value = ""

}