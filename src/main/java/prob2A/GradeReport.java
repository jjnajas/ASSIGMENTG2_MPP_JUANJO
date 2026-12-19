package prob2A;

public class GradeReport {

    public class GradeReport {
        private Student student;


        public GradeReport(Student student) {
            if (student == null) {
                throw new IllegalArgumentException("GradeReport requires a non-null Student.");
            }
            this.student = student;
        }

        public Student getStudent() {
            return student;
        }

        @Override
        public String toString() {
            return "GradeReport{studentName='" + student.getName() + "'}";
        }
    }
}
