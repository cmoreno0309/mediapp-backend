package com.mitocode.config;

import com.mitocode.dto.ConsultDTO;
import com.mitocode.dto.MedicDTO;
import com.mitocode.model.Consult;
import com.mitocode.model.Medic;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {

    @Bean
    public ModelMapper defaultMapper() {
        return new ModelMapper();
    }

    @Bean
    public ModelMapper medicMapper() {
        ModelMapper mapper = new ModelMapper();

        //Escritura POST PUT
        mapper.createTypeMap(MedicDTO.class, Medic.class)
                .addMapping(MedicDTO::getPrimaryName, Medic::setFirstName)
                .addMapping(MedicDTO::getSurname, Medic::setLastName)
                .addMapping(MedicDTO::getPhoto, Medic::setPhotoUrl);

        //LECTURA GET
        mapper.createTypeMap(Medic.class, MedicDTO.class)
                .addMapping(Medic::getFirstName, MedicDTO::setPrimaryName)
                .addMapping(Medic::getLastName, MedicDTO::setSurname);

        return mapper;
    }

    @Bean
    public ModelMapper consultMapper() {
        ModelMapper mapper = new ModelMapper();

        mapper.createTypeMap(Consult.class, ConsultDTO.class)
                .addMapping(e -> e.getMedic().getFirstName(), (dest, v) -> dest.getMedic().setPrimaryName((String) v))
                .addMapping(e -> e.getMedic().getLastName(), (dest, v) -> dest.getMedic().setSurname((String) v));

        return mapper;
    }
}
