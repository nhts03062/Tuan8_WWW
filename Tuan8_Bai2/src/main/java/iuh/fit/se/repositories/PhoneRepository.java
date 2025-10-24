/*
 * @ (#) .java    1.0
 * Copyright (c)  IUH. All rights reserved.
 */
package iuh.fit.se.repositories;

import iuh.fit.se.entities.Phone;
import iuh.fit.se.entities.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/*
 * @description
 * @author: Huu Thai
 * @date:
 * @version: 1.0
 */
public interface PhoneRepository extends JpaRepository<Phone, Long> {
    List<Phone> findByNhaCungCap(Supplier nhaCungCap);
}
