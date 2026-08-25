package com.orgnizacao.contruindo.service;


import com.orgnizacao.contruindo.entity.Item;
import com.orgnizacao.contruindo.repository.ItemRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemService {


    private final ItemRepository itemRepository;



    public Item salvar(Item item){
        return itemRepository.save(item);
    }

    public List<Item> listarItem(){
        return itemRepository.findAll();

    }
}
