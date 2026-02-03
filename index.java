let noCount = 0;
let musicStarted = false;
const box = document.getElementById("box");
const bgm = document.getElementById("bgm");

function startMusic() {
  if (!musicStarted) {
    bgm.volume = 0.2;
    bgm.play().catch(() => console.log("Music blocked by browser"));
    musicStarted = true;
  }
}

function escalateMusic() {
  bgm.volume = Math.min(1, 0.2 + noCount * 0.15);
}

function effects() {
  box.classList.remove("shake", "glitch");
  void box.offsetWidth; 
  box.classList.add("shake", "glitch");
}

function updateCounter(element) {
  if (noCount > 0 && noCount < 5)
    element.innerText = `Ignored warning: ${noCount} / 5`;
  else
    element.innerText = "";
}

// Helper to make a button run away
function makeRunAway(btn) {
  btn.style.position = "fixed"; // Use fixed so it moves relative to the screen
  btn.style.zIndex = "1000";
  
  const move = () => {
    const padding = 50;
    const maxX = window.innerWidth - btn.offsetWidth - padding;
    const maxY = window.innerHeight - btn.offsetHeight - padding;
    
    const randomX = Math.max(padding, Math.floor(Math.random() * maxX));
    const randomY = Math.max(padding, Math.floor(Math.random() * maxY));
    
    btn.style.left = randomX + "px";
    btn.style.top = randomY + "px";
  };

  btn.addEventListener("mouseover", move);
  btn.addEventListener("touchstart", move); // For mobile users
}

function reset() {
  box.innerHTML = `
    <div class="counter" id="counter"></div>
    <h1 id="question">Can you leave me?</h1>
    <button class="yes" onclick="leaveYes()">Yes</button>
    <button class="no" onclick="leaveNo()">No</button>
  `;
  updateCounter(document.getElementById("counter"));
}

function leaveYes() {
  startMusic();
  box.innerHTML = `<h1>Good choice 😘</h1>`;
}

function leaveNo() {
  startMusic();
  effects();
  box.innerHTML = `
    <div class="counter" id="counter"></div>
    <h1 id="question">Do you wanna get destroyed in the most beautiful way possible??</h1>
    <button class="yes" id="runaway-yes" onclick="destroyYes()">Yes</button>
    <button class="no" onclick="destroyNo()">No</button>
  `;
  
  updateCounter(document.getElementById("counter"));
  
  // Apply the runaway effect to the NEWLY created Yes button
  const runawayBtn = document.getElementById("runaway-yes");
  makeRunAway(runawayBtn);
}

function destroyYes() {
  // This might never be reached if the button moves perfectly!
  effects();
  reset();
}

function destroyNo() {
  noCount++;
  escalateMusic();
  effects();

  if (noCount >= 5) {
    box.innerHTML = `
      <h1 class="glitch">
        Something is wrong with your head.<br><br>
        You’re definitely gonna regret it!!!<br><br>
        Don’t bother me if it goes wrong.<br>
        I have told you already.
      </h1>
    `;
  } else {
    reset();
  }
}
