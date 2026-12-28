package com.fundFlow.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(
    name = "bookmarks",
    uniqueConstraints = {
        @UniqueConstraint(
            columnNames = {"user_id", "startup_id"}
        )
    }
)
public class Bookmark extends BaseEntity {
	
	//	One user can bookmark multiple startups.
	   @ManyToOne
	    @JoinColumn(name = "user_id", nullable = false)
	    private User user;
	   
	   
	   
//One startup can be bookmarked by multiple users.
	    @ManyToOne
	    @JoinColumn(name = "startup_id", nullable = false)
	    private Startup startup;

}
