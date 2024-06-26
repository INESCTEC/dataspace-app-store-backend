package pt.inesctec.idsappstorebackend.mappers;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pt.inesctec.idsappstorebackend.models.ids.IdsHasEndpoint;
import pt.inesctec.idsappstorebackend.models.ids.MetaDataBrokerFullDTO;
import pt.inesctec.idsappstorebackend.models.ids.MetaDataBrokerListConnectorCardDTO;
import java.util.List;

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
                .ids_hasEndpoint(routerURL(metaDataBrokerFullDTO.getIds_hasEndpoint()))
                .build();
    }

    private String routerURL(List<IdsHasEndpoint> urls) {
        String url="";
        if(urls !=null){
            for (IdsHasEndpoint endpoint : urls) {
                if (urls.get(0).getIds_accessURL().getid().contains("/router")) {
                    url= urls.get(0).getIds_accessURL().getid();
                }
            }
        }

        return url;
    }
}
