package uz.hojiakbar.jpa_relationships.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uz.hojiakbar.jpa_relationships.entity.Address;


@Repository
public interface AddressRepository extends JpaRepository<Address,Long> {
}
