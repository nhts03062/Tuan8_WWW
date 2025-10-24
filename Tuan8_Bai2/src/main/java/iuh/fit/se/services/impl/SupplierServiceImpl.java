/*
 * @ (#) .java    1.0
 * Copyright (c)  IUH. All rights reserved.
 */
package iuh.fit.se.services.impl;

import iuh.fit.se.entities.Supplier;
import iuh.fit.se.repositories.SupplierRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/*
 * @description
 * @author: Huu Thai
 * @date:
 * @version: 1.0
 */
@Service
@AllArgsConstructor
public class SupplierServiceImpl implements iuh.fit.edu.services.SupplierService {
    private final SupplierRepository supplierRepository;

    @Override
    public Supplier findById(Long id){
        return this.supplierRepository.findById(id).orElse(null);
    }
    @Override
    public List<Supplier> findAll(){
        return this.supplierRepository.findAll();
    }
}
