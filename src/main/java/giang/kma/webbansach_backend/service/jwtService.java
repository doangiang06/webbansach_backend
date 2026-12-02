package giang.kma.webbansach_backend.service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import giang.kma.webbansach_backend.entity.NguoiDung;
import giang.kma.webbansach_backend.entity.Quyen;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component

public class jwtService {
    // chìa khóa bí mật
    private static final String SECRET =
            "5367566B59703373367639792F423F4528482B4D6251655468576D5A71347437";
            @Autowired 
            private  UserService userService;
            
// tạo jwwt tê đăng nhập 
            public String generateToken(String tenDangNhap ){
                Map<String,Object> claims = new HashMap<>();
                NguoiDung nguoiDung= userService.findByUsername(tenDangNhap);
                boolean isAdmin = false;
                boolean isStaff = false;
                boolean isUser = false;
                if(nguoiDung!=null&&nguoiDung.getDanhSachQuyen().size()>0){
                    List<Quyen> list = nguoiDung.getDanhSachQuyen();
                    for(Quyen quyen : list){
                        if(quyen.getTenQuyen().equals("ADMIN")){
                            isAdmin=true;
                        }
                        if(quyen.getTenQuyen().equals("STAFF")){
                            isStaff=true;
                        }
                         if(quyen.getTenQuyen().equals("USER")){
                            isUser=true;
                        }
                    }
                    

                }
                claims.put("isAdmin", isAdmin);
                claims.put("isStaff", isStaff);
                claims.put("isUser", isUser);
              
                return createToken(claims,tenDangNhap);

            }
            //tạo jwwt vơi scacs claim đã chọn 
            private String createToken(Map<String,Object> claims,String tenDangNhap){
                return Jwts.builder()
                        .setClaims(claims)
                        .setSubject(tenDangNhap)
                        .setIssuedAt(new Date(System.currentTimeMillis()))
                        .setExpiration(new Date(System.currentTimeMillis() + 30 * 60 * 1000))// tự đọng hét hạn sau 30 phút
                        .signWith(SignatureAlgorithm.HS256,getSignKey())
                        .compact();
            }
            // lấy serect ky
            private Key getSignKey(){
                byte[] keyBytes =Decoders.BASE64.decode(SECRET);
                return Keys.hmacShaKeyFor(keyBytes);
            }
            // trích xuất thông tin
            private Claims extractAllClaims(String token){
                return Jwts.parserBuilder()
                        .setSigningKey(getSignKey())
                        .build()
                        .parseClaimsJws(token)
                        .getBody();
            }
            //trích xuất thông tin cho 1 claim
            public <T> T extractClaim(String token,java.util.function.Function<Claims,T> claimsResolver){
                final Claims claims = extractAllClaims(token);
                return claimsResolver.apply(claims);
            }
            // kiêm tra token còn thời hạn không 
            public Date extractExpiration(String token){
                return extractClaim(token,Claims::getExpiration);
            }
             public String extractUsername(String token){
                return extractClaim(token,Claims::getSubject);
            }
            // kiêm tra jwwt đã hết hạn chưa
             private Boolean isTokenExpired(String token){
                return extractExpiration(token).before(new Date());
            }
            // kiểm tra xem token có  hợp lệ không
            public Boolean validateToken(String token,UserDetails userDetails){
                final String tenDangNhap = extractUsername(token);
                return (tenDangNhap.equals(userDetails.getUsername()) && !isTokenExpired(token));
            }
           


}
