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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import pt.inesctec.idsappstorebackend.entities.AppStore;
import pt.inesctec.idsappstorebackend.models.AppStoreDTO;
import pt.inesctec.idsappstorebackend.repositories.AppStoreRepository;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AppStoreServiceImpl implements AppStoreService{

    private final AppStoreRepository appStoreRepository;

    private static final Logger LOG = LoggerFactory.getLogger(UserServiceJPA.class);

    public AppStore createAppStoreInstance(AppStoreDTO appStoreDTO){
        AppStore appStore = new AppStore();
        appStore.setDescription(appStoreDTO.getDescription());
        appStore.setRegistrationDate(LocalDateTime.now());
        this.appStoreRepository.save(appStore);

        return appStore;
    }

    public void deleteAppStoreInstance(String storeId){
        this.appStoreRepository.deleteById(storeId);
    }



}
