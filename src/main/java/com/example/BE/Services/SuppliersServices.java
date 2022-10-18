package com.example.BE.Services;

import com.example.BE.ExceptionsHandling.findSuppliersBySuppliersIdNotFoundException;
import com.example.BE.Models.ERole;
import com.example.BE.Models.Login;
import com.example.BE.Models.Roles;
import com.example.BE.Models.Suppliers;
import com.example.BE.Repos.RolesRepos;
import com.example.BE.Repos.SuppliersRepos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import javax.transaction.Transactional;
import java.io.UnsupportedEncodingException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
public class SuppliersServices {
    private SuppliersRepos suppliersRepos;
    private LoginServices loginServices;
    private RolesRepos rolesRepos;

    private JavaMailSender mailSender;
    @Autowired
    PasswordEncoder encoder;

    @Autowired
    public SuppliersServices(SuppliersRepos suppliersRepos, LoginServices loginServices, RolesRepos rolesRepos, JavaMailSender mailSender) {
        this.suppliersRepos = suppliersRepos;
        this.loginServices = loginServices;
        this.rolesRepos = rolesRepos;
        this.mailSender = mailSender;
    }




    public Suppliers insertSuppliers(Suppliers suppliers) throws MessagingException, UnsupportedEncodingException {

        Set<Roles> roles = new HashSet<>();
        Roles userRole = rolesRepos.findByName(ERole.ROLE_SUPPLIER)
                .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
        roles.add(userRole);

//insertTologin
        Login login = new Login();
        login.setUsername(suppliers.getEmail());
        login.setPassword(encoder.encode("123"));
        login.setStatus("Active");
        login.setRoles(roles);
        loginServices.insertLogin(login);

        suppliers.setLogin(login);



       char f = suppliers.getFirstName().charAt(0);
        char l = suppliers.getLastName().charAt(0);
        String codes = Character.toString(f) + Character.toString(l);
        suppliers.setSupplierCode(codes.toUpperCase());

        sendVerificationEmail(suppliers.getEmail(), suppliers.getFirstName(), suppliers.getEmail(), login.getPassword());



        return suppliersRepos.save(suppliers);
    }

    private void sendVerificationEmail(String email,String name,String username,String password)
            throws MessagingException, UnsupportedEncodingException {
        String fromAddress = "WAHEED";
        String senderName = "Notification email";
        String subject = "Your account has been created";
        String content = "Dear <b>[[name]]</b>,<br>"
                + "Please use your USERNAME as <b>[[email]]</b> and <b>[[password]]</b> as PASSWORD to login in the system<br>"
                + "<h3><a href=\"[[URL]]\">GO TO LOGIN SCREEN</a></h3>"
                + "Thank you,<br>"
                + "Abdulwaheed.";

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message);
        helper.setFrom(fromAddress, senderName);
        helper.setTo(email);
        helper.setSubject(subject);

        content = content.replace("[[name]]", name);
        content = content.replace("[[username]]", username);
        content = content.replace("[[password]]", password);
        content = content.replace("[[email]]", email);

//        String loginURL = siteURL + "url for login page";

//        content = content.replace("[[URL]]", loginURL);

        helper.setText(content, true);

        mailSender.send(message);

        System.out.println("Email has been sent");
    }


    public List<Suppliers> selectAllSuppliers(){
        return suppliersRepos.findAll();
    }

    public Suppliers findSuppliersBySuppliersId(UUID id){
        return suppliersRepos.findSuppliersBySupplierId(id).orElseThrow(()-> new findSuppliersBySuppliersIdNotFoundException("The FishBoat Information are not found"));
    }

    @Transactional
    public Suppliers UpdatesSuppliers(Suppliers suppliers){
        return suppliersRepos.save(suppliers);
    }

    public void deleteFishBoatsByFishBoatId(UUID id){
        suppliersRepos.deleteFishBoatsBySupplierId(id);
    }
}
