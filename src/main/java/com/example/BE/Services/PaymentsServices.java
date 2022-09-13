package com.example.BE.Services;

import com.example.BE.Models.Payments;
import com.example.BE.Repos.PaymentsRepos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.UUID;

@Service
public class PaymentsServices {
    private PaymentsRepos paymentsRepos;

    @Autowired
    public PaymentsServices(PaymentsRepos paymentsRepos) {
        this.paymentsRepos = paymentsRepos;
    }

    public Payments insertPayments(Payments payments){

        return paymentsRepos.save(payments);
    }

    public List<Payments> selectAllPayments(){
        return paymentsRepos.findAll();
    }

//    public Boats findPaymentsById(UUID id){
//        return f.findFishermansGroupMembersId(id).orElseThrow(()-> new findFishermansGroupMembersIdNotFoundException("The FishermansGroupMembers Information are not found"));
//    }

    @Transactional
    public Payments UpdatePayments(Payments payments){
        return paymentsRepos.save(payments);
    }

    public void deletePaymentsByPaymentsId(UUID id){
        paymentsRepos.deletePaymentsByPaymentsId(id);
    }
}
