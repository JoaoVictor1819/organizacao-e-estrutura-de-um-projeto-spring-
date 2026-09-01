package com.orgnizacao.contruindo.controller;


import com.orgnizacao.contruindo.dto.ItemDto;
import com.orgnizacao.contruindo.entity.Item;
import com.orgnizacao.contruindo.service.ItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/itens")
@Tag(name = "Itens", description = "Gerenciador Dos ITens da API")
public class ItemController {


    ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @PostMapping
    @Operation(summary = "Cadastrar Itens", description = "Cadastra um novo Iten que ainda nao existe para Tests da API!")
    public ResponseEntity<Item> save(@RequestBody @Valid ItemDto dto){
        var item = new Item();
        BeanUtils.copyProperties(dto, item);
        return ResponseEntity.status(HttpStatus.CREATED).body(itemService.salvar(item));
    }

    @GetMapping
    @Operation(summary = "Procurar Itens na API", description = "Puxa todos os Itens cadastrados na API")
    public ResponseEntity<List<Item>> findAllItens(){
        List<Item> itens = itemService.listarItem();
        return ResponseEntity.ok(itens);
    }


    @GetMapping("/{id}")
    @Operation(summary = "Procurar Itens por Id", description = "Pelo Id o item especifico e puxado")
    public ResponseEntity<Item> findID(@PathVariable Long id){
        var item = itemService.findById(id);
        return ResponseEntity.ok(item);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deleta um Item na API", description = "Um item pode ser deletado ao ser colocado o ID do item especifico")
    public ResponseEntity delete(@PathVariable Long id){
        itemService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body("Item successfully deleted");
    }

    @PutMapping("/{id}")
    @Operation(summary = "Pode modificar o Item da API", description = "Modificar um item da API ao ser colocado o ID do item especifico")
    public ResponseEntity<Item> update(@PathVariable @Valid Long id, @RequestBody ItemDto dto){
         Item itemUpdate = itemService.update(id, dto);
         return ResponseEntity.status(HttpStatus.OK).body(itemUpdate);
    }

}
