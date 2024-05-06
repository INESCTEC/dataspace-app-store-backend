package pt.inesctec.idsappstorebackend.mappers;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pt.inesctec.idsappstorebackend.models.ids.MetaDataBrokerFullDTO;
import pt.inesctec.idsappstorebackend.models.ids.MetaDataBrokerListConnectorCardDTO;

@Component
@RequiredArgsConstructor
public class ConnectorCardMapper {

    public MetaDataBrokerListConnectorCardDTO convertToSmallConnectorCardList(MetaDataBrokerFullDTO metaDataBrokerFullDTO){
        return MetaDataBrokerListConnectorCardDTO.builder()
                .type(metaDataBrokerFullDTO.gettype())
                .ids_maintainer(metaDataBrokerFullDTO.getIds_maintainer())
                .ids_outboundModelVersion(metaDataBrokerFullDTO.getIds_outboundModelVersion())
                .id(metaDataBrokerFullDTO.getid())
                .ids_curator(metaDataBrokerFullDTO.getIds_curator())
                .build();
    }
}
