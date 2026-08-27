package com.orgnizacao.contruindo.controller;


import com.orgnizacao.contruindo.dto.ItemDto;
import com.orgnizacao.contruindo.entity.Item;
import com.orgnizacao.contruindo.service.ItemService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/itens")
public class ItemController {


    ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @PostMapping
    public ResponseEntity<Item> save(@RequestBody ItemDto dto){
        var item = new Item();
        BeanUtils.copyProperties(dto, item);
        return ResponseEntity.status(HttpStatus.CREATED).body(itemService.salvar(item));
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<List<Item>> findAllItens(){
        List<Item> itens = itemService.listarItem();
        return ResponseEntity.accepted().body(itens);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Item> findID(@PathVariable Long id){
        var item = itemService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id){
        itemService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body("Item successfully deleted");
    }

    @PutMapping("/{id}")
    public ResponseEntity<Item> update(@PathVariable Long id, @RequestBody ItemDto dto){
         Item itemUpdate = itemService.update(id, dto);
         return ResponseEntity.status(HttpStatus.OK).body(itemUpdate);
    }

}
