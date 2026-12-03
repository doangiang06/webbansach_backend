package giang.kma.webbansach_backend.security;
import lombok.AllArgsConstructor;
import lombok.Data;
@Data 


public class jwtResponse {
    private String jwt;
    private String roles; // Thêm dòng này

    public jwtResponse(String jwt, String roles) { // Sửa constructor
        this.jwt = jwt;
        this.roles = roles;
    }

    public String getJwt() { return jwt; }
    public void setJwt(String jwt) { this.jwt = jwt; }

    public String getRoles() { return roles; }
    public void setRoles(String roles) { this.roles = roles; }
}
