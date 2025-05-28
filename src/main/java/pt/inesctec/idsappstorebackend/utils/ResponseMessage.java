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
