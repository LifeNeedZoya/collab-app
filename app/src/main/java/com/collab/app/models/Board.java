package com.collab.app.models;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "boards")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Board {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workspace_id")
    private Workspace workspace;

    @Column(nullable = false)
    private String name;

    @Column
    private String description;

    @Column(nullable = false)
    private String slug;

    @Column(name = "background_color")
    private String backgroundColor;

    @Column(name = "background_image_url")
    private String backgroundImageUrl;

    @Column(nullable = false)
    private String visibility = "private";

    @Column(name = "is_closed", nullable = false)
    private Boolean isClosed = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by", nullable = false)
    private User createdBy;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @ElementCollection
    @CollectionTable(name = "board_starred", joinColumns = @JoinColumn(name = "board_id"))
    @Column(name = "user_id")
    private List<UUID> starredBy;

    // Relationships
    @OneToMany(mappedBy = "board", cascade = CascadeType.ALL)
    private List<BoardMember> members;

    @OneToMany(mappedBy = "board", cascade = CascadeType.ALL)
    private List<ListEntity> listEntities;

    @OneToMany(mappedBy = "board", cascade = CascadeType.ALL)
    private List<Label> labels;

    @OneToMany(mappedBy = "board", cascade = CascadeType.ALL)
    private List<CustomField> customFields;

    @OneToMany(mappedBy = "board", cascade = CascadeType.ALL)
    private List<Activity> activities;
}