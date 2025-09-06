package ProgramingLearning;

public class employee {

    public String employeeName;
    public String employeeAddress;
    public int employeeId;

    public employee(String employeeName, String employeeAddress, int employeeId) {
        this.employeeName = employeeName;
        this.employeeAddress = employeeAddress;
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getEmployeeAddress() {
        return employeeAddress;
    }

    public void setEmployeeAddress(String employeeAddress) {
        this.employeeAddress = employeeAddress;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }


}