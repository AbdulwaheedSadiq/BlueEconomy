package com.example.BE.Services;

import com.example.BE.Models.LoanBoat;
import com.example.BE.Models.Payments;
import com.example.BE.Repos.BoatsRepos;
import com.example.BE.Repos.LoanBoatRepos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
public class LoanBoatServices {
    private LoanBoatRepos loanBoatRepos;
    private BoatsRepos boatsRepos;

    private PaymentsServices paymentsServices;

    @Autowired
    public LoanBoatServices(LoanBoatRepos loanBoatRepos, BoatsRepos boatsRepos, PaymentsServices paymentsServices) {
        this.loanBoatRepos = loanBoatRepos;
        this.boatsRepos = boatsRepos;
        this.paymentsServices = paymentsServices;
    }

//    public LoanBoat insertLoanBoat(LoanBoat loanBoat){
//        UUID id = loanBoat.getFishermansGroup().getFishermansGroupId();
//        String location = loanBoatRepos.findLocation(id);
//        String code = "BE/";
//        return loanBoatRepos.save(loanBoat);
//    }

    public String insertLoanBoat(LoanBoat loanBoat){
        UUID Gid = loanBoat.getFishermansGroup().getFishermansGroupId();
        String location = loanBoatRepos.findLocation(Gid);
        int myNo = loanBoat.getMyNumber();

        String SCode = "AM";
        UUID Bid = loanBoat.getBoats().getBoatId();
        String Meter = loanBoatRepos.findMeter(Bid)+"000";

        DateFormat df = new SimpleDateFormat("yy");
        String formatDate = df.format(Calendar.getInstance().getTime());

        Integer cost = boatsRepos.price(Bid);
        loanBoat.setHiredBy("Waheed sadiq Masoud");
        loanBoat.setStatus("NotPaid");
        loanBoat.setCreditCost(cost);



        if (location.equals("unguja")){
            Integer lastNo = loanBoatRepos.lastNumber();
            if (myNo == 0){
                if (lastNo == null){
                    myNo=+1;
                    String code = "BE3."+Meter+myNo +SCode + formatDate;
//                    loanBoat.setCreditCost(cost);
                    loanBoat.setMyNumber(myNo);
                    loanBoat.setBoatCodeNumberGenerated(code);
                    loanBoatRepos.save(loanBoat);


                    //testing insertion in payments
                    Payments p = new Payments();
                    p.setAmmountCredited(cost);
                    p.setFishermansGroup1(loanBoat.getFishermansGroup());
                    p.setLoanBoat1(loanBoat);
                    p.setStatus("NotYet");
                    p.setAmmountDebited(0);
                    paymentsServices.insertPayments(p);

                }else{
                    int lastNo1= lastNo + 1;

                    String code = "BE3."+Meter+lastNo1+SCode+ formatDate;
//                    System.out.println(Meter);
//                    System.out.println(code);
//                    loanBoat.setCreditCost(loanBoat.getBoats().getCost());
                    loanBoat.setMyNumber(lastNo1);
                    loanBoat.setBoatCodeNumberGenerated(code);
                    loanBoatRepos.save(loanBoat);

                    //testing insertion in payments
                    Payments p = new Payments();
                    p.setAmmountCredited(cost);
                    p.setFishermansGroup1(loanBoat.getFishermansGroup());
                    p.setAmmountDebited(0);
                    p.setLoanBoat1(loanBoat);
                    paymentsServices.insertPayments(p);
                }

            }else{
                System.out.println("my NUmber is not equal to 0 from unguja");

            }
//            loanBoatRepos.save(loanBoat);
        }else if(location.equals("pemba") ) {
            Integer lastNo = loanBoatRepos.lastNumber();
            if (myNo == 0){
                if (lastNo == null){
                    myNo=+1;
                    String code = "BE4."+Meter+myNo+SCode +formatDate;
//                    loanBoat.setCreditCost(loanBoat.getBoats().getCost());
                    loanBoat.setMyNumber(myNo);
                    loanBoat.setBoatCodeNumberGenerated(code);
                    loanBoatRepos.save(loanBoat);

                    //testing insertion in payments
                    Payments p = new Payments();
                    p.setAmmountCredited(cost);
                    p.setFishermansGroup1(loanBoat.getFishermansGroup());
                    p.setAmmountDebited(0);
                    p.setLoanBoat1(loanBoat);
                    paymentsServices.insertPayments(p);
                }else{
                    int lastNo1= lastNo + 1;

                    String code = "BE4."+Meter+lastNo1 +SCode +formatDate;
//                    System.out.println(Meter);
//                    System.out.println(code);
//                    loanBoat.setCreditCost(loanBoat.getBoats().getCost());
                    loanBoat.setMyNumber(lastNo1);
                    loanBoat.setBoatCodeNumberGenerated(code);

                    loanBoatRepos.save(loanBoat);

                    //testing insertion in payments
                    Payments p = new Payments();
                    p.setAmmountCredited(cost);
                    p.setFishermansGroup1(loanBoat.getFishermansGroup());
                    p.setLoanBoat1(loanBoat);
                    p.setAmmountDebited(0);
                    paymentsServices.insertPayments(p);
                }

            }else{
                System.out.println("my NUmber is not equal to 0 from pemba");

            }
        } else {
            System.out.println("We do not know your location");
        }
       return location;
    }

    public List<LoanBoat> selectAllLoanBoat(){
        return loanBoatRepos.findAll();
    }


    @Transactional
    public LoanBoat UpdateLoanBoat(LoanBoat loanBoat){
        return loanBoatRepos.save(loanBoat);
    }

    public void deleteLoanBoatByLoanBoatId(UUID id){
        loanBoatRepos.deleteLoanBoatByLoanBoatId(id);
    }
}
