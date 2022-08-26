package com.example.BE.Services;

import com.example.BE.ExceptionsHandling.findSuppliersBySuppliersIdNotFoundException;
import com.example.BE.Models.Suppliers;
import com.example.BE.Repos.SuppliersRepos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.UUID;

@Service
public class SuppliersServices {
    private SuppliersRepos suppliersRepos;

    @Autowired
    public SuppliersServices(SuppliersRepos suppliersRepos) {
        this.suppliersRepos = suppliersRepos;
    }

    public Suppliers insertSuppliers(Suppliers suppliers){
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
