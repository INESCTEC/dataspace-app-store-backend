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

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Artifact {

    public Object accessories;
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
    public ArrayList<Tag> tags;
    public String type;

    public Artifact() {
    }

    public Object getAccessories() {
        return accessories;
    }

    public void setAccessories(Object accessories) {
        this.accessories = accessories;
    }

    public AdditionLinks getAddition_links() {
        return addition_links;
    }

    public void setAddition_links(AdditionLinks addition_links) {
        this.addition_links = addition_links;
    }

    public String getDigest() {
        return digest;
    }

    public void setDigest(String digest) {
        this.digest = digest;
    }

    public ExtraAttrs getExtra_attrs() {
        return extra_attrs;
    }

    public void setExtra_attrs(ExtraAttrs extra_attrs) {
        this.extra_attrs = extra_attrs;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Object getLabels() {
        return labels;
    }

    public void setLabels(Object labels) {
        this.labels = labels;
    }

    public String getManifest_media_type() {
        return manifest_media_type;
    }

    public void setManifest_media_type(String manifest_media_type) {
        this.manifest_media_type = manifest_media_type;
    }

    public String getMedia_type() {
        return media_type;
    }

    public void setMedia_type(String media_type) {
        this.media_type = media_type;
    }

    public int getProject_id() {
        return project_id;
    }

    public void setProject_id(int project_id) {
        this.project_id = project_id;
    }

    public Date getPull_time() {
        return pull_time;
    }

    public void setPull_time(Date pull_time) {
        this.pull_time = pull_time;
    }

    public Date getPush_time() {
        return push_time;
    }

    public void setPush_time(Date push_time) {
        this.push_time = push_time;
    }

    public Object getReferences() {
        return references;
    }

    public void setReferences(Object references) {
        this.references = references;
    }

    public int getRepository_id() {
        return repository_id;
    }

    public void setRepository_id(int repository_id) {
        this.repository_id = repository_id;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public ArrayList<Tag> getTags() {
        return tags;
    }

    public void setTags(ArrayList<Tag> tags) {
        this.tags = tags;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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
