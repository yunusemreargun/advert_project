package com.example.advertproject.service;

import com.example.advertproject.model.Campaign;
import com.example.advertproject.repository.CampaignRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CampaignService {

    @Autowired
    private CampaignRepository campaignRepository;

    public List<Campaign> getAllCampaigns() {
        return campaignRepository.findAll();
    }

    public Campaign saveCampaign(Campaign campaign) {
        return campaignRepository.save(campaign);
    }

    public Campaign getCampaignById(Long id) {
        Optional<Campaign> optional = campaignRepository.findById(id);
        return optional.orElse(null);
    }

    public void deleteCampaign(Long id) {
        campaignRepository.deleteById(id);
    }
}
