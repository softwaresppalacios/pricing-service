package com.sp.parking.pricing.domain.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class RatePlanRule {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(nullable = false)
  private UUID tenantId;
  @Column(nullable = false)
  private String vehicleType;
  @Column(nullable = false)
  private String displayName;
  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private PricingModel pricingModel;
  private BigDecimal flatAmount;
  /** Valor de la primera hora (o fraccion de ella). */
  private BigDecimal hourlyAmount;
  /** Valor por hora del tiempo despues de la primera hora; los minutos se cobran proporcionalmente. */
  private BigDecimal additionalHourAmount;
  /** Fraccion: ya no interviene en el calculo; se conserva por compatibilidad con reglas guardadas. */
  private BigDecimal fractionAmount;
  private int fractionMinutes;
  private BigDecimal dayAmount;
  private boolean applyDailyCap;
  private Integer rateIncreaseAfterHours;
  private BigDecimal rateIncreaseAmount;
  private BigDecimal lostTicketFee;
  /** false = tipo de vehiculo eliminado (se conserva para el historial y para cobrar tickets anteriores). */
  private boolean active;
  /**
   * CAR o MOTORCYCLE. Desde que cada tipo tiene sus propios espacios solo decide si guarda cascos (MOTORCYCLE)
   * y el icono; las llaves las decide usesKeySlot. Null en reglas antiguas: se deduce del tipo base.
   */
  @Column(length = 20)
  private String category;
  /**
   * Si los vehiculos de este tipo tienen placa. Sin placa (bicicletas, patinetas...) se registran y se buscan
   * por la cedula del dueño. Null en reglas antiguas: la bicicleta no tiene placa, los demas si.
   */
  private Boolean requiresPlate;
  /**
   * Espacios propios de este tipo de vehiculo (cada tipo tiene su propia zona). Null = nunca configurado:
   * carro y moto conservan la capacidad que tenia la sede; los demas tipos no tienen espacios.
   */
  private Integer spaceCapacity;
  /**
   * Prefijo de los codigos de sus espacios. Los 4 basicos lo tienen fijo (C, M, P, B); a los tipos agregados
   * se les asigna uno propio de 2 o 3 letras que no cambia aunque se renombre el tipo.
   */
  @Column(length = 4)
  private String spacePrefix;
  /**
   * Si deja las llaves en el tablero. Null en reglas antiguas: carro y carga pesada si, moto y bicicleta no,
   * y los tipos agregados segun se parquearan como carro o como moto.
   */
  private Boolean usesKeySlot;
}
