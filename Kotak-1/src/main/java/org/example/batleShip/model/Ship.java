package org.example.batleShip.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Ship {

    String shipId;
    Integer size;
    ShipStatus shipStatus;
    List<CoOrdinates> coOrdinatesList;

}
