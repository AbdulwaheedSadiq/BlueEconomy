package com.example.BE.Services;

import com.example.BE.ExceptionsHandling.findFishermansGroupMembersByGroupMembersIdIdNotFoundException;
import com.example.BE.Models.FishermansGroupMembers;
import com.example.BE.Repos.FishermansGroupMembersRepos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.UUID;

@Service
public class FishermansGroupMembersServices {
    private FishermansGroupMembersRepos fishermansGroupMembersRepos;

    @Autowired
    public FishermansGroupMembersServices(FishermansGroupMembersRepos fishermansGroupMembersRepos) {
        this.fishermansGroupMembersRepos = fishermansGroupMembersRepos;
    }

    public FishermansGroupMembers insertFishermansGroupMembers(FishermansGroupMembers fishermansGroupMembers){
        return fishermansGroupMembersRepos.save(fishermansGroupMembers);
    }

    public List<FishermansGroupMembers> selectAllFishermansGroupMembers(){
        return fishermansGroupMembersRepos.findAll();
    }

    public FishermansGroupMembers findFishermansGroupMembersId(UUID id){
        return fishermansGroupMembersRepos.findFishermansGroupMembersByGroupMembersId(id).orElseThrow(()-> new findFishermansGroupMembersByGroupMembersIdIdNotFoundException("The FishermansGroupMembers Information are not found"));
    }

    @Transactional
    public FishermansGroupMembers UpdateFishermansGroupMembers(FishermansGroupMembers fishermansGroupMembers){
        return fishermansGroupMembersRepos.save(fishermansGroupMembers);
    }

    public void deleteFishermansGroupMembersId(UUID id){
        fishermansGroupMembersRepos.deleteFishermansGroupByGroupMembersId(id);
    }
}
