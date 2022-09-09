package com.example.BE.Services;

import com.example.BE.ExceptionsHandling.findSuppliersBySuppliersIdNotFoundException;
import com.example.BE.Models.ERole;
import com.example.BE.Models.Login;
import com.example.BE.Models.Roles;
import com.example.BE.Models.Suppliers;
import com.example.BE.Repos.RolesRepos;
import com.example.BE.Repos.SuppliersRepos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
public class SuppliersServices {
    private SuppliersRepos suppliersRepos;
    private LoginServices loginServices;
    private RolesRepos rolesRepos;
    @Autowired
    public SuppliersServices(SuppliersRepos suppliersRepos, LoginServices loginServices, RolesRepos rolesRepos) {
        this.suppliersRepos = suppliersRepos;
        this.loginServices = loginServices;
        this.rolesRepos = rolesRepos;
    }

    @Autowired
    PasswordEncoder encoder;


    public Suppliers insertSuppliers(Suppliers suppliers){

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


        return suppliersRepos.save(suppliers);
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
