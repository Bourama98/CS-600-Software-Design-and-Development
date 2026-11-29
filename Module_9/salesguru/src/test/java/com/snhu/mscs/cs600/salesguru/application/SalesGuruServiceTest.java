/**
 * CS-600: Software Design and Development
 * Southern New Hampshire University
 * 9-1 Project: Application Enhancement and Implementation
 * SalesGuruServiceTest.java for testing the SalesGuruService class.
 * @author: Bourama Mangara
 * @Date: November 14, 2026
 * @Instructor: Professor Christopher Kardell
 */
package com.snhu.mscs.cs600.salesguru.application;

import com.snhu.mscs.cs600.salesguru.domain.company.Company;
import com.snhu.mscs.cs600.salesguru.domain.representative.Representative;
import com.snhu.mscs.cs600.salesguru.infrastructure.persistence.CompanyRepository;
import com.snhu.mscs.cs600.salesguru.infrastructure.persistence.RepresentativeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SalesGuruServiceTest {

    @Mock
    private CompanyRepository companyRepository;
    @Mock
    private RepresentativeRepository representativeRepository;

    /**
     * Test cases for the listCompanies and listRepresentativesForCompany methods in SalesGuruService.
     * These tests cover retrieving companies and representatives for a specific company.
     */
    @Test
    void T22_listCompaniesAndRepresentativesForCompanyReturnRepositoryResults() {
        // Given
        SalesGuruService service = new SalesGuruService(companyRepository, representativeRepository);
        Company company = new Company();
        company.setCustomerNumber(12);
        Representative representative = new Representative();
        representative.setCustomerNumber(12);
        List<Company> companies = List.of(company);
        List<Representative> representatives = List.of(representative);
        when(companyRepository.listCompanies()).thenReturn(companies);
        when(representativeRepository.listRepresentativesForCompany(12)).thenReturn(representatives);

        // When / Then
        assertEquals(companies, service.listCompanies());
        assertEquals(representatives, service.listRepresentativesForCompany(12));
        verify(companyRepository).listCompanies();
        verify(representativeRepository).listRepresentativesForCompany(12);
    }
   /**
     * Test cases for the listRepresentatives method in SalesGuruService.
     * These tests cover retrieving all representatives.
     */
    @Test
    void T24_listRepresentativesDelegatesToRepository() {
        // Given
        SalesGuruService service = new SalesGuruService(companyRepository, representativeRepository);
        List<Representative> representatives = List.of(new Representative(), new Representative());
        when(representativeRepository.listRepresentatives()).thenReturn(representatives);

        // When / Then
        assertEquals(representatives, service.listRepresentatives());
        verify(representativeRepository).listRepresentatives();
        verifyNoInteractions(companyRepository);
    }
}
