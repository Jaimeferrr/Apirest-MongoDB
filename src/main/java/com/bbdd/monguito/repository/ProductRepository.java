package com.bbdd.monguito.repository;

import com.bbdd.monguito.entity.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<Product,String> {
}
