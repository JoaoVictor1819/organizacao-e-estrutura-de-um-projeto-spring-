package com.orgnizacao.contruindo.service;


import com.orgnizacao.contruindo.dto.ItemDto;
import com.orgnizacao.contruindo.entity.Item;
import com.orgnizacao.contruindo.repository.ItemRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;


@Slf4j
@Service
public class ItemService {


    private final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public Item salvar(Item item){
        return itemRepository.save(item);
    }

    public List<Item> listarItem(){
        return itemRepository.findAll();
    }

    public void delete(Long id)  {
        if (!itemRepository.existsById(id)){
            throw new RuntimeException("Item not found!");
        }
        itemRepository.deleteById(id);

    }

    @Transactional
    public Item update(Long id, ItemDto dto){
        Item item = itemRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Item not found!"));
        item.setName(dto.name());
        item.setDescription(dto.description());
        return itemRepository.save(item);
    }

    public Item findById(Long id){
       return itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found!"));
    }

}
