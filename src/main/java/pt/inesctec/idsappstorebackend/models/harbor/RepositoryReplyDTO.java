package pt.inesctec.idsappstorebackend.models.harbor;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.util.Date;


@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({ "artifact_count", "creation_time","id","project_id","pull_count","update_time" })
public class RepositoryReplyDTO {
        @JsonProperty("artifact_count")
        public int artifact_count;

    public Date getCreation_time() {
        return creation_time;
    }

    public void setCreation_time(Date creation_time) {
        this.creation_time = creation_time;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getProject_id() {
        return project_id;
    }

    public void setProject_id(int project_id) {
        this.project_id = project_id;
    }

    public int getPull_count() {
        return pull_count;
    }

    public void setPull_count(int pull_count) {
        this.pull_count = pull_count;
    }

    public Date getUpdate_time() {
        return update_time;
    }

    public void setUpdate_time(Date update_time) {
        this.update_time = update_time;
    }

    @JsonProperty("creation_time")
        public Date creation_time;
    @JsonProperty("id")
        public int id;

    @JsonProperty("name")
        public String name;
    @JsonProperty("project_id")
        public int project_id;
    @JsonProperty("pull_count")
        public int pull_count;
    @JsonProperty("update_time")
        public Date update_time;

}
