/*
 * H2020 InterConnect - Wattchr
 * Copyright (C) 2023  INESC TEC
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 *
 * A commercial license is also available for use in industrial projects and collaborations that do not wish to use the AGPL v3 license.
 * To obtain the commercial license please contact the INESC TEC Technology Licensing Office (TLO) at info.sal@inesctec.pt
 *
 *
 */

package pt.inesctec.idsappstorebackend.services;

import pt.inesctec.idsappstorebackend.mappers.EcoTipMapper;
import pt.inesctec.idsappstorebackend.models.EcoTipDTO;
import pt.inesctec.idsappstorebackend.repositories.EcoTipRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EcoTipServiceJPA implements EcoTipService {

    private final EcoTipRepository ecoTipRepository;
    private final EcoTipMapper ecoTipMapper;
    private final IDPService keycloak;

    @Override
    public EcoTipDTO getRandomEcoTip(UUID lastEcoTip) {
        if (lastEcoTip != null) {
            return ecoTipMapper.ecoTipToEcoTipDto(ecoTipRepository.findRandomEcoTip(lastEcoTip.toString()));
        }

        return ecoTipMapper.ecoTipToEcoTipDto(ecoTipRepository.findRandomEcoTip());
    }

    @Override
    public EcoTipDTO createEcoTip(String token, EcoTipDTO ecoTip) throws Exception {
        keycloak.validateClient(token, true);
        return ecoTipMapper.ecoTipToEcoTipDto(ecoTipRepository.save(ecoTipMapper.ecoTipDtoToEcoTip(ecoTip)));
    }
}
