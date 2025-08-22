package com.moneybags.model;

import jakarta.persistence.*;
import org.antlr.v4.runtime.misc.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name="transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String transactionId;

    @Enumerated(EnumType.STRING)
    private Enums.TransactionType type;

    @Column
    private String sourceAccountId;

    @Column
    private String destinationAccountId;

    @Column
    private BigDecimal amount;

    @Column
    private String currency;

    @Enumerated(EnumType.STRING)
    private Enums.TransactionStatus status;

    @Column
    private String referenceId; //type_srcAccountId[:4]_destinationAccountId[:4]_time

    @Column
    private String initiatedBy;

    @Column
    private String channel;

    @Column
    private LocalDateTime initiatedAt;

    @Column
    private LocalDateTime completedAt;

    @Column
    private String description;

    //    @OneToOne(cascade = CascadeType.ALL)
//    private TransactionMetadata metadata;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }


    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public Enums.TransactionType getType() {
        return type;
    }

    public void setType(Enums.TransactionType type) {
        this.type = type;
    }

    public String getSourceAccountId() {
        return sourceAccountId;
    }

    public void setSourceAccountId(String sourceAccountId) {
        this.sourceAccountId = sourceAccountId;
    }

    public String getDestinationAccountId() {
        return destinationAccountId;
    }

    public void setDestinationAccountId(String destinationAccountId) {
        this.destinationAccountId = destinationAccountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public Enums.TransactionStatus getStatus() {
        return status;
    }

    public void setStatus(Enums.TransactionStatus status) {
        this.status = status;
    }

    public String getReferenceId() {
        return referenceId;
    }

    public void setReferenceId(String referenceId) {
        this.referenceId = referenceId;
    }

    public String getInitiatedBy() {
        return initiatedBy;
    }

    public void setInitiatedBy(String initiatedBy) {
        this.initiatedBy = initiatedBy;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public LocalDateTime getInitiatedAt() {
        return initiatedAt;
    }

    public void setInitiatedAt(LocalDateTime initiatedAt) {
        this.initiatedAt = initiatedAt;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Transaction that = (Transaction) o;
        return Objects.equals(transactionId, that.transactionId) && type == that.type && Objects.equals(sourceAccountId, that.sourceAccountId) && Objects.equals(destinationAccountId, that.destinationAccountId) && Objects.equals(amount, that.amount) && Objects.equals(currency, that.currency) && status == that.status && Objects.equals(referenceId, that.referenceId) && Objects.equals(initiatedBy, that.initiatedBy) && Objects.equals(channel, that.channel) && Objects.equals(initiatedAt, that.initiatedAt) && Objects.equals(completedAt, that.completedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, transactionId, type, sourceAccountId, destinationAccountId, amount, currency, status, referenceId, initiatedBy, channel, initiatedAt, completedAt, description);
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", transactionId='" + transactionId + '\'' +
                ", type=" + type +
                ", sourceAccountId='" + sourceAccountId + '\'' +
                ", destinationAccountId='" + destinationAccountId + '\'' +
                ", amount=" + amount +
                ", currency='" + currency + '\'' +
                ", status=" + status +
                ", referenceId='" + referenceId + '\'' +
                ", initiatedBy='" + initiatedBy + '\'' +
                ", channel='" + channel + '\'' +
                ", initiatedAt=" + initiatedAt +
                ", completedAt=" + completedAt +
                ", description='" + description + '\'' +
                '}';
    }
}
