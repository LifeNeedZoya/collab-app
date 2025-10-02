package com.collab.app.models;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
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
@Table(name = "cards")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "list_id", nullable = false)
    private ListEntity list;

    @Column(nullable = false)
    private String title;

    @Column
    private String description;

    @Column(nullable = false)
    private Integer position;

    @Column(name = "due_date")
    private LocalDateTime dueDate;

    @Column(name = "due_complete", nullable = false)
    private Boolean dueComplete = false;

    @Column(name = "start_date")
    private LocalDateTime startDate;

    @Column(name = "cover_image_url")
    private String coverImageUrl;

    @Column(name = "cover_color")
    private String coverColor;

    @Column(name = "is_archived", nullable = false)
    private Boolean isArchived = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by", nullable = false)
    private User createdBy;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Relationships
    @OneToMany(mappedBy = "card", cascade = CascadeType.ALL)
    private List<CardMember> members;

    @OneToMany(mappedBy = "card", cascade = CascadeType.ALL)
    private List<CardLabel> cardLabels;

    @OneToMany(mappedBy = "card", cascade = CascadeType.ALL)
    private List<Checklist> checklists;

    @OneToMany(mappedBy = "card", cascade = CascadeType.ALL)
    private List<Comment> comments;

    @OneToMany(mappedBy = "card", cascade = CascadeType.ALL)
    private List<Attachment> attachments;

    @OneToMany(mappedBy = "card", cascade = CascadeType.ALL)
    private List<CardCustomFieldValue> customFieldValues;

    @OneToMany(mappedBy = "card", cascade = CascadeType.ALL)
    private List<Activity> activities;
}