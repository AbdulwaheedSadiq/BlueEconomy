package com.example.BE.Services;

import com.example.BE.Models.LoanBoat;
import com.example.BE.Repos.LoanBoatRepos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.UUID;

@Service
public class LoanBoatServices {
    private LoanBoatRepos loanBoatRepos;

    @Autowired
    public LoanBoatServices(LoanBoatRepos loanBoatRepos) {
        this.loanBoatRepos = loanBoatRepos;
    }

    public LoanBoat insertLoanBoat(LoanBoat loanBoat){
        return loanBoatRepos.save(loanBoat);
    }

    public List<LoanBoat> selectAllLoanBoat(){
        return loanBoatRepos.findAll();
    }

//    public Boats findFishermansGroupMembersId(UUID id){
//        return fishermansGroupMembersRepos.findFishermansGroupMembersId(id).orElseThrow(()-> new findFishermansGroupMembersIdNotFoundException("The FishermansGroupMembers Information are not found"));
//    }

    @Transactional
    public LoanBoat UpdateLoanBoat(LoanBoat loanBoat){
        return loanBoatRepos.save(loanBoat);
    }

    public void deleteLoanBoatByLoanBoatId(UUID id){
        loanBoatRepos.deleteLoanBoatByLoanBoatId(id);
    }
}
