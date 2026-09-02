package com.orgnizacao.contruindo.service;


import com.orgnizacao.contruindo.dto.ItemDto;
import com.orgnizacao.contruindo.entity.Item;
import com.orgnizacao.contruindo.exception.ItemNotFoundException;
import com.orgnizacao.contruindo.repository.ItemRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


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
            throw new ItemNotFoundException("Item Id: " +id+ " not found!");
        }
        itemRepository.deleteById(id);

    }

    @Transactional
    public Item update(Long id, ItemDto dto){
        Item item = itemRepository.findById(id)
                .orElseThrow(()-> new ItemNotFoundException("Item Id: " +id+ " not found!"));

        item.setName(dto.name());
        item.setPrice(dto.price());
        item.setDescription(dto.description());

        return itemRepository.save(item);
    }

    public Item findById(Long id){
       return itemRepository.findById(id)
                .orElseThrow(() -> new ItemNotFoundException("Item Id: "+id+" Not found!"));
    }

}
