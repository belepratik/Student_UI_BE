import axios from "axios";

// Base URL of Spring Boot backend
const API_BASE_URL = "http://localhost:8080/api";

class StudentService {

  getAllStudents() {
    return axios.get(`${API_BASE_URL}/students`);
  }

  addStudent(student){
    return axios.post(`${API_BASE_URL}/student`, student);
  }

}

export default new StudentService();