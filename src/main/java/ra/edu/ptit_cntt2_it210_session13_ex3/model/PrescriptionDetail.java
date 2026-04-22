package ra.edu.ptit_cntt2_it210_session13_ex3.model;

import jakarta.persistence.*;

@Entity
@Table(name = "prescription_details")
public class PrescriptionDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "prescription_id")
    private Long prescriptionId;
    private String detail;
}
