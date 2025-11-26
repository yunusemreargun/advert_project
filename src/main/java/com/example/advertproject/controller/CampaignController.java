package com.example.advertproject.controller;

import com.example.advertproject.model.Campaign;
import com.example.advertproject.service.CampaignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CampaignController {

    @Autowired
    private CampaignService campaignService;

    @GetMapping("/campaigns")
    public String listCampaigns(Model model) {
        model.addAttribute("campaigns", campaignService.getAllCampaigns());
        model.addAttribute("campaign", new Campaign());
        return "campaigns";
    }

    @PostMapping("/campaigns")
    public String saveCampaign(@ModelAttribute("campaign") Campaign campaign) {
        campaignService.saveCampaign(campaign);
        return "redirect:/campaigns";
    }

    @GetMapping("/campaigns/edit/{id}")
    public String editCampaignForm(@PathVariable Long id, Model model) {
        model.addAttribute("campaign", campaignService.getCampaignById(id));
        return "edit_campaign";
    }

    @PostMapping("/campaigns/{id}")
    public String updateCampaign(@PathVariable Long id, @ModelAttribute("campaign") Campaign campaign) {
        Campaign existingCampaign = campaignService.getCampaignById(id);
        existingCampaign.setId(id);
        existingCampaign.setName(campaign.getName());
        existingCampaign.setDescription(campaign.getDescription());
        existingCampaign.setStartDate(campaign.getStartDate());
        existingCampaign.setEndDate(campaign.getEndDate());
        campaignService.saveCampaign(existingCampaign);
        return "redirect:/campaigns";
    }

    @GetMapping("/campaigns/delete/{id}")
    public String deleteCampaign(@PathVariable Long id) {
        campaignService.deleteCampaign(id);
        return "redirect:/campaigns";
    }
}
