/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 6-2 Activity: Feature Implementation and Integration Testing
 * Author: Bourama Mangara
 * Date: October 31, 2026
 * Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.namesfeature.data;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class EmailBackfillJob {
    private final NameService nameService;

    public EmailBackfillJob(NameService nameService) {
        this.nameService = nameService;
    }

    // The batch size and delay can be configured in the application.properties file.
    @Value("${email.batch.size:10}")
    private int batchSize;
    // The batch size and delay can be configured in the application.properties file.
    @Scheduled(fixedDelayString ="${email.batch.delay:5000}")
    public void backfillMissingEmails() {
      int updatedCount = nameService.populateMissingEmailsBatch(batchSize);
      if(updatedCount > 0){
        System.out.println("Backfilled " + updatedCount + " missing emails.");
      }
    }
}
