package com.example.demo.service;

import com.example.demo.model.Help;
import com.example.demo.repository.HelpRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class HelpService {

    private final HelpRepository helpRepository;

    public HelpService(HelpRepository helpRepository) {
        this.helpRepository = helpRepository;
    }

    public List<Help> getAllHelpsOrderByDateDesc() {
        return helpRepository.findAllWithDetailsOrderByCreatedAtDesc();
    }
}
