function convert(){
    const x=parseFloat(document.getElementById("temp").value);
    const from=document.getElementById("from").value;
    const to=document.getElementById("to").value;

    if(isNaN(x)){
        showResult("Enter a valid number");
        return;
    }

    if(from === to){
        showResult(x+" "+to);
        return;
    }

    let result;
    if (from === "C") {
        if (to === "F") result = ctof(x);
        else result = ctok(x);
      }
    
    else if (from === "F") {
        if (to === "C") result = ftoc(x);
        else result = ftok(x);
      }
    
    else {
        if (to === "C") result = ktoc(x);
        else result = ktof(x);
      }
    
    showResult(result + " " + to); 

    if (from === "K" && x < 0) {
        showResult("Kelvin cannot be negative");
        return;
    }
      
    function ctof(x) {
        return x * 9 / 5 + 32;
    }

    function ctok(x) { 
        return x + 273.15;
    }
    function ftoc(x) {
     return (x - 32) * 5 / 9; 
    }
    function ftok(x) { 
    return (x - 32) * 5 / 9 + 273.15; 
    }
    function ktoc(x) { 
    return x - 273.15; 
    }
    function ktof(x) { 
    return (x - 273.15) * 9 / 5 + 32;
    }
    function showResult(text) {
      document.getElementById("result").innerText = text;
    }
}