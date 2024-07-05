package pt.inesctec.idsappstorebackend.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ComposeProcessorServiceImpl {

    @Value("${file.upload-dir}")
    private String fileServerDirPath;

    public String generateFullComposeFilePath(String appId, String appVersion){
        return fileServerDirPath+generateRelativeComposeFilePath(appId,appVersion);
    }

    public String generateRelativeComposeFilePath(String appId, String appVersion){
        return "/"+appId+"-"+appVersion+"-compose";
    }


}
