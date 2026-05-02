package br.com.hericlesalves.desafiobackendbancoitau.controller;

import br.com.hericlesalves.desafiobackendbancoitau.dto.StatisticsResponse;
import br.com.hericlesalves.desafiobackendbancoitau.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.DoubleSummaryStatistics;

@RestController
@RequestMapping("/estatisticas")
public class StatisticsController {

    @Autowired
    private TransactionService transactionService;

    @GetMapping
    public ResponseEntity<StatisticsResponse> getStatistic() {
        DoubleSummaryStatistics stats = transactionService.getStatistics();
        return ResponseEntity.ok(new StatisticsResponse(stats));
    }
}
