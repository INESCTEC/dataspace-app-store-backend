/*
 *
 *  * Copyright (C) [2025], INESC TEC
 *  *
 *  * This software is authored by:
 *  * Fábio André Castanheira Luís Coelho
 *  *
 *  * This program is free software: you can redistribute it and/or modify it under the terms of the GNU Affero General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.
 *  * This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU Affero General Public License for more details.
 *  * You should have received a copy of the GNU Affero General Public License along with this program.  If not, see <https://www.gnu.org/licenses/>.
 *  *
 *
 */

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
