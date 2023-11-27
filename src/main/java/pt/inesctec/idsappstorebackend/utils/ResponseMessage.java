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

package pt.inesctec.idsappstorebackend.utils;

import lombok.Data;

@Data
public class ResponseMessage {

    public static ResponseMessage ok() {
        return new ResponseMessage("OK");
    }

    public static ResponseMessage created() {
        return new ResponseMessage("Created");
    }

    public static ResponseMessage forbidden() {
        return new ResponseMessage("You do not have permission to perform this action.");
    }

    public static ResponseMessage notFound() {
        return new ResponseMessage("Not Found");
    }

    public static ResponseMessage internalServerError() {
        return new ResponseMessage("Internal server error");
    }

    public ResponseMessage(String message) {
        this.message = message;
    }

    private String message;
}
