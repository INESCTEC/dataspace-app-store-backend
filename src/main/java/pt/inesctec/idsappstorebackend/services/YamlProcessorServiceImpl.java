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

package pt.inesctec.idsappstorebackend.services;

import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.fasterxml.jackson.dataformat.yaml.YAMLGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import pt.inesctec.idsappstorebackend.models.tsgConnector.*;

import java.io.File;
import java.io.IOException;

@Service
@RequiredArgsConstructor
public class YamlProcessorServiceImpl {

    @Value("${file.upload-dir}")
    private String yamlFileServerDirPath;

    @Value("${app.deployURLFilesFolder}")
    private String deployURLFilesFolder;

    @Value("${ids.broker-id}")
    private String brokerId;

    private ObjectMapper mapper;

    private final AppServiceImpl appService;
    private final HarborServiceImpl harborService;

    public TSGCoreContainerYAMLFilePOJO_3_2_8 processInputFile(String appId, String appVersion){
        this.mapper = new ObjectMapper(new YAMLFactory());
        this.mapper.configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES,true);
        this.mapper.findAndRegisterModules();
        TSGCoreContainerYAMLFilePOJO_3_2_8 pojo = null;
        File file = new File(yamlFileServerDirPath+"/"+appId+"-"+appVersion+".yaml");
        try {
            pojo = mapper.readValue(file, TSGCoreContainerYAMLFilePOJO_3_2_8.class);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return pojo;
    }

    public String processOutputFile(TSGCoreContainerYAMLFilePOJO_3_2_8 pojo, String appId, String appVersion){
        String filePath = "";
        this.mapper = new ObjectMapper(new YAMLFactory());
        this.mapper.findAndRegisterModules();
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        mapper = new ObjectMapper(new YAMLFactory()
                .disable(YAMLGenerator.Feature.WRITE_DOC_START_MARKER)
                .enable(YAMLGenerator.Feature.MINIMIZE_QUOTES)
        );

        try {
            filePath = generateFullTSGConfValuesPath(appId,appVersion);
            mapper.writeValue(new File(filePath), pojo);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return filePath;
    }

    public String generateFullOpenAPIFilePath(String appId, String appVersion){
        return yamlFileServerDirPath+generateRelativeOpenAPIFilePath(appId,appVersion);
    }

    public String generateFullTSGConfValuesPath(String appId, String appVersion){
        return yamlFileServerDirPath+generateRelativeTSGConfValuesPath(appId,appVersion);
    }

    public String generateRelativeOpenAPIFilePath(String appId, String appVersion){
        return "/"+appId+"-"+appVersion+"-openAPI.yaml";
    }

    public String generateDeployOpenAPIFilePath(String appId, String appVersion){
        return deployURLFilesFolder+"/"+appId+"-"+appVersion+"-openAPI.yaml";
    }

    public String generateRelativeTSGConfValuesPath(String appId, String appVersion){
        return "/"+appId+"-"+appVersion+"-public-values.yaml";
    }

    public String generateDeployTSGConfValuesPath(String appId, String appVersion){
        return deployURLFilesFolder+"/"+appId+"-"+appVersion+"-public-values.yaml";
    }

}
