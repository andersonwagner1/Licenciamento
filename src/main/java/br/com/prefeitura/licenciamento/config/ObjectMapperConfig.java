package br.com.prefeitura.licenciamento.config;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.cfg.CoercionInputShape;
import com.fasterxml.jackson.databind.type.LogicalType;

public class ObjectMapperConfig extends ObjectMapper {
    

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    public   ObjectMapperConfig() {
        //ObjectMapper mapper = new ObjectMapper();
         // 1. Configuração de Coerção (A solução para o erro atual)
        // Isso diz: "Sempre que encontrar uma String VAZIA para qualquer tipo de POJO, transforme em NULL"
        coercionConfigFor(LogicalType.POJO)
              .setCoercion(CoercionInputShape.EmptyString, CoercionAction.AsNull);
        
        // 2. Aceita objeto único onde deveria ser lista (Redesim style)
        enable(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        
        // 3. Ignora campos que você não mapeou
        configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        
        // 4. Suporte para as datas do Java 8+
        registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule());
    }
}