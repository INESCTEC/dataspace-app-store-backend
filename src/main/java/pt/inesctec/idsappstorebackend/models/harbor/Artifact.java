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

package pt.inesctec.idsappstorebackend.models.harbor;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.ArrayList;
import java.util.Date;

public class Artifact {

    /*public Object accessories;
    public AdditionLinks addition_links;
    public String digest;
    public ExtraAttrs extra_attrs;
    public String icon;
    public int id;
    public Object labels;
    public String manifest_media_type;
    public String media_type;
    public int project_id;
    public Date pull_time;
    public Date push_time;
    public Object references;
    public int repository_id;
    public int size;
    */
    public ArrayList<Tag> tags;
    //public String type;

    public Artifact() {
    }

    public ArrayList<Tag> getTags() {
        return tags;
    }

    public void setTags(ArrayList<Tag> tags) {
        this.tags = tags;
    }


    public boolean contains(String tag){
        boolean contains = false;
        for(Tag tagEntry : this.getTags()){
            if(tagEntry.getName().equals(tag)){
                contains=true;
            }
        }
        return contains;
    }
}
