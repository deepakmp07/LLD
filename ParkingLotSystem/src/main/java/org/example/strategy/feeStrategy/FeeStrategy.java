package org.example.strategy.feeStrategy;

import org.example.entities.ParkingTicket;

public interface FeeStrategy {
    double calculateFee(ParkingTicket parkingTicket);
}
