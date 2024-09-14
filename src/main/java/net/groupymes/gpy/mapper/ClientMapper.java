package net.groupymes.gpy.mapper;

import net.groupymes.gpy.model.Client;
import net.groupymes.gpy.dto.ClientDto;

public class ClientMapper {

    public static ClientDto mapToClientDto(Client client){
        return new ClientDto(
                client.getId(),
                client.getCompany(),
                client.getEmail(),
                client.getUser()
        );
    }

    public static Client mapToClient(ClientDto clientDto){
        return new Client(
                clientDto.getId(),
                clientDto.getCompany(),
                clientDto.getEmail(),
                clientDto.getUser()
        );
    }

}
