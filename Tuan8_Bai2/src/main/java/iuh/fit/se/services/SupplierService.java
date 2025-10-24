/*
 * @ (#) .java    1.0
 * Copyright (c)  IUH. All rights reserved.
 */
package iuh.fit.se.services;/*
 * @description
 * @author: Huu Thai
 * @date:
 * @version: 1.0
 */

import iuh.fit.se.entities.Supplier;

import java.util.List;

public interface SupplierService {
    Supplier findById(Long id);

    List<Supplier> findAll();
}
