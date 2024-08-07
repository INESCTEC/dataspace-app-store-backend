package pt.inesctec.idsappstorebackend.services;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ExecutableImageProcessorServiceImpl {

    @Value("${file.upload-dir}")
    private String fileServerDirPath;

    public String generateFullExecutableFilePath(String appId, String appVersion,String imageName){
        return fileServerDirPath+generateRelativeExecutableFilePath(appId,appVersion,imageName);
    }

    public String generateRelativeExecutableFilePath(String appId, String appVersion,String imageName){
        return "/"+appId+"-"+appVersion+"-"+imageName+"-executable";
    }


}
