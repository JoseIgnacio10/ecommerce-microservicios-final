package com.example.Pagos.Repository;

import com.example.Pagos.Model.PagosModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PagosRepository extends JpaRepository<PagosModel, Long> {

    List<PagosModel> findByOrdenId(Long ordenId);

}