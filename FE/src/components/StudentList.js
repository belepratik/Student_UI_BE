import { useEffect } from "react";

function StudentList({ students, loadStudents }) {

  useEffect(() => {
    loadStudents();
  }, []);

  return (
    <div>
      <h2>Student List</h2>

      <ul>
        {students.map(student => (
          <li key={student.id}>
            {student.name} - Class {student.studentClass}
          </li>
        ))}
      </ul>
    </div>
  );
}

export default StudentList;
