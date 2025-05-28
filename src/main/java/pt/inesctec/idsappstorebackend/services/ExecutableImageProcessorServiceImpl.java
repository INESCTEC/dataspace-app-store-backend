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
