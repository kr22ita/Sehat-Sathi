// Simple tab switcher
function showTab(id) {
  document.querySelectorAll('.tab').forEach(t => t.style.display = 'none');
  document.getElementById(id).style.display = 'block';
}

// ----- Patients -----
const pForm = document.getElementById('patientForm');
const pList = document.getElementById('patientsList');
const ashaChk = document.getElementById('asha');
const symptoms = document.getElementById('symptoms');

async function refreshPatients() {
  const res = await fetch('/api/patients');
  const data = await res.json();
  pList.innerHTML = '';
  data.forEach(p => {
    const li = document.createElement('li');
    li.textContent = `${p.id}. ${p.name} (age ${p.age}, via ${p.registeredBy}) — ${p.symptoms}`;
    pList.appendChild(li);
  });
}
pForm.addEventListener('submit', async e => {
  e.preventDefault();
  const payload = {
    name: document.getElementById('name').value,
    age: parseInt(document.getElementById('age').value||0),
    symptoms: symptoms.value,
    registeredBy: ashaChk.checked ? 'ASHA Worker' : 'Self'
  };
  await fetch('/api/patients', {
    method:'POST',
    headers:{'Content-Type':'application/json'},
    body:JSON.stringify(payload)
  });
  pForm.reset();
  refreshPatients();

  // 👇 After saving patient, switch to Doctors tab
  showTab('doctors');
  document.getElementById('dname').focus();


});


// ----- Doctors -----
const dForm = document.getElementById('doctorForm');
const dList = document.getElementById('doctorsList');
async function refreshDoctors() {
  const res = await fetch('/api/doctors');
  const data = await res.json();
  dList.innerHTML = '';
  data.forEach(d => {
    const li = document.createElement('li');
    li.textContent = `${d.id}. ${d.name} — ${d.specialization} (${d.availability})`;
    dList.appendChild(li);
  });
}
dForm.addEventListener('submit', async e => {
  e.preventDefault();
  const payload = {
    name: document.getElementById('dname').value,
    specialization: document.getElementById('dspec').value,
    availability: document.getElementById('davail').value
  };
  await fetch('/api/doctors', {
    method:'POST',
    headers:{'Content-Type':'application/json'},
    body:JSON.stringify(payload)
  });
  dForm.reset();
  refreshDoctors();
});

// ----- Appointments -----
const aForm = document.getElementById('appointmentForm');
const aList = document.getElementById('appointmentsList');
async function refreshAppointments() {
  const res = await fetch('/api/appointments');
  const data = await res.json();
  aList.innerHTML = '';
  data.forEach(a => {
    const li = document.createElement('li');
    li.textContent = `Appointment ${a.id}: Patient ${a.patientId} with Doctor ${a.doctorId} — ${a.reason}`;
    aList.appendChild(li);
  });
}
aForm.addEventListener('submit', async e => {
  e.preventDefault();
  const payload = {
    patientId: parseInt(document.getElementById('apid').value),
    doctorId: parseInt(document.getElementById('adid').value),
    reason: document.getElementById('areason').value
  };
  await fetch('/api/appointments', {
    method:'POST',
    headers:{'Content-Type':'application/json'},
    body:JSON.stringify(payload)
  });
  aForm.reset();
  refreshAppointments();
});

// ----- Voice Input for symptoms -----
const voiceBtn = document.getElementById('voiceBtn');
let recognition;
if ('webkitSpeechRecognition' in window || 'SpeechRecognition' in window) {
  const SpeechRecognition = window.SpeechRecognition || window.webkitSpeechRecognition;
  recognition = new SpeechRecognition();
  recognition.lang = 'en-IN';
  recognition.onresult = (e) => {
    const text = Array.from(e.results).map(r=>r[0].transcript).join('');
    symptoms.value = symptoms.value ? symptoms.value + ' ' + text : text;
  };
  recognition.onerror = (err) => {
    console.warn('Speech error', err);
  };
} else {
  if (voiceBtn) {
    voiceBtn.disabled = true;
    voiceBtn.textContent = 'Voice not supported';
  }
}
if (voiceBtn) {
  voiceBtn.addEventListener('click', () => {
    if (!recognition) return;
    try { recognition.start(); } catch(e) { /* ignore */ }
  });
}
async function refreshAppointments() {
  const res = await fetch('/api/appointments');
  const data = await res.json();
  aList.innerHTML = '';
  data.forEach(a => {
    const li = document.createElement('li');
    li.innerHTML = `
      Appointment ${a.id}: Patient ${a.patientId} with Doctor ${a.doctorId} — ${a.reason}
      [Status: ${a.status}]
    `;

    // If pending, show Accept/Reject buttons
    if (a.status === 'Pending') {
      const acceptBtn = document.createElement('button');
      acceptBtn.textContent = "Accept";
      acceptBtn.onclick = async () => {
        await fetch('/api/appointments/' + a.id + '/status?status=Accepted', { method:'PUT' });
        refreshAppointments();
      };

      const rejectBtn = document.createElement('button');
      rejectBtn.textContent = "Reject";
      rejectBtn.onclick = async () => {
        await fetch('/api/appointments/' + a.id + '/status?status=Rejected', { method:'PUT' });
        refreshAppointments();
      };

      li.appendChild(acceptBtn);
      li.appendChild(rejectBtn);
    }

    // If accepted → show video call link
    if (a.status === 'Accepted' && a.meetingLink) {
      const link = document.createElement('a');
      link.href = a.meetingLink;
      link.target = "_blank";
      link.textContent = "Join Video Call";
      li.appendChild(link);
    }

    aList.appendChild(li);
  });
}


// ----- Initial load -----
refreshPatients();
refreshDoctors();
refreshAppointments();
