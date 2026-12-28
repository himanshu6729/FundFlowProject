package com.fundFlow.entities;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class InvestmentOffer {

	  @Column(nullable = false, precision = 15, scale = 2)
	    private BigDecimal amount;

	    @Column(precision = 5, scale = 2)
	    private BigDecimal equityPercentage;

	    @Column(length = 1000)
	    private String message;

	    @Enumerated(EnumType.STRING)
	    private OfferStatus status;

	    private Integer version;

	    private Boolean isCurrent = true;
//One user can create multiple investment offers.
	    @ManyToOne
	    @JoinColumn(name = "created_by", nullable = false)
	    private User createdBy;
	    
//One negotiation can contain multiple offers and counter-offers.
	    @ManyToOne
	    @JoinColumn(name = "negotiation_id", nullable = false)
	    private Negotiation negotiation;
	    
//one offer can have multiple counter-offers linked to it through parentOffer.
	    @ManyToOne
	    @JoinColumn(name = "parent_offer_id")
	    private InvestmentOffer parentOffer;
}
