import { useState } from "react";
import StudentList from "./components/StudentList";
import AddStudent from "./components/AddStudent";
import StudentService from "./services/StudentService";

function App() {

  const [students, setStudents] = useState([]);

  const loadStudents = () => {
    StudentService.getAllStudents()
      .then(response => {
        setStudents(response.data);
      })
      .catch(error => {
        console.error(error);
      });
  };

  return (
    <div>
      <h1>Student Management UI</h1>

      {/* ✅ pass function as prop */}
      <AddStudent refreshStudents={loadStudents} />

      <hr />

      {/* ✅ pass data as prop */}
      <StudentList students={students} loadStudents={loadStudents} />
    </div>
  );
}

export default App;