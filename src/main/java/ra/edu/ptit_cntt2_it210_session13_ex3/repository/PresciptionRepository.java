package ra.edu.ptit_cntt2_it210_session13_ex3.repository;

import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import org.springframework.stereotype.Repository;
import ra.edu.ptit_cntt2_it210_session13_ex3.model.PrescriptionDetail;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PresciptionRepository {
    @OneToMany(mappedBy = "prescription", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    private List<PrescriptionDetail> details = new ArrayList<>();
}
