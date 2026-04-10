import { useState } from "react";
import StudentService from "../services/StudentService";

function AddStudent({ refreshStudents }) {

  const [name, setName] = useState("");
  const [studentClass, setStudentClass] = useState("");
  const [message, setMessage] = useState("");

  const saveStudent = (e) => {
    e.preventDefault();

    if (!name || !studentClass) {
      setMessage("Name and Class are required");
      return;
    }

    const student = { name, studentClass };

    StudentService.addStudent(student)
      .then(() => {
        setMessage("Student added successfully ✅");
        setName("");
        setStudentClass("");
        refreshStudents();

        setTimeout(() => setMessage(""), 3000);
      })
      .catch(() => {
        setMessage("Error adding student ❌");
      });
  };

  return (
    <div>
      <h2>Add Student</h2>

      {message && <p>{message}</p>}

      <form onSubmit={saveStudent}>
        <input
          type="text"
          placeholder="Name"
          value={name}
          onChange={e => setName(e.target.value)}
        />

        <input
          type="number"
          placeholder="Class"
          value={studentClass}
          onChange={e => setStudentClass(e.target.value)}
        />

        <button type="submit">Add Student</button>
      </form>
    </div>
  );
}

export default AddStudent;