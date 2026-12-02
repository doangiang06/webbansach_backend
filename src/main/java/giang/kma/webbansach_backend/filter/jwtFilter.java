package giang.kma.webbansach_backend.filter;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import giang.kma.webbansach_backend.service.UserService;
import giang.kma.webbansach_backend.service.jwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@Component
public class jwtFilter extends OncePerRequestFilter{
    @Autowired 
    private jwtService jwtService;
    @Autowired 
    private UserService userService;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        // TODO Auto-generated method stub
        String authHeader=request.getHeader("Authorization");
        String token = null;
        String username = null;
        if(authHeader!=null && authHeader.startsWith("Bearer ")){
            token = authHeader.substring(7);// cắt chuỗi từ vi trí thứ 7 đẻ lấy token
            username = jwtService.extractUsername(token);// lấy username từ token 
        }
        if(username != null
    && SecurityContextHolder.getContext().getAuthentication() == null){

    UserDetails userDetails =
            userService.loadUserByUsername(username);

    // kiểm tra token hợp lệ
    if(jwtService.validateToken(token, userDetails)){
        
        UsernamePasswordAuthenticationToken authToken =
                new UsernamePasswordAuthenticationToken(// tạo ra token mới
                        userDetails,
                        null,
                        userDetails.getAuthorities());// lấy ra quyền hạn

        authToken.setDetails(
                new WebAuthenticationDetailsSource()
                        .buildDetails(request));// từ 1 chuỗi token lấy ra thông ti người dùng

        SecurityContextHolder.getContext()
                .setAuthentication(authToken);
    }
}

filterChain.doFilter(request, response);// mỗi lần request gửi lên server thì sẽ đi qua filter này để kiểm tra token hợp lệ hay không
        
    }


}
