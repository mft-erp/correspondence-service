package com.mftplus.correspondence.service;



import com.mftplus.correspondence.model.LetterCategory;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


public interface LetterCategoryService {
    LetterCategory create(LetterCategory request);

    Optional<LetterCategory> update(UUID uuid, LetterCategory request);

    List<LetterCategory> findAll();

    Optional<LetterCategory> findById(UUID uuid);

    void deleteById(UUID uuid);
}
