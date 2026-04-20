package com.indiebox.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "follows")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Follow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Un usuario no puede seguirse a si mismo.
    @ManyToOne(optional = false)
    @JoinColumn(name = "follower_id", nullable = false)
    private Usuario follower;

    @ManyToOne(optional = false)
    @JoinColumn(name = "following_id", nullable = false)
    private Usuario following;
}
