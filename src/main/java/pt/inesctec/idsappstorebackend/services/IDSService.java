package pt.inesctec.idsappstorebackend.services;

import pt.inesctec.idsappstorebackend.models.ids.ConnectorResourcesDTO;
import pt.inesctec.idsappstorebackend.models.ids.MetaDataBrokerFullDTO;
import pt.inesctec.idsappstorebackend.models.ids.SelfDescriptionDTO;

import java.util.List;

public interface IDSService {

    List<MetaDataBrokerFullDTO> getMetadataBrokerFullContext();

    SelfDescriptionDTO getConnectorSelfDescription();

    List<ConnectorResourcesDTO> testConnectorConnection();
}
