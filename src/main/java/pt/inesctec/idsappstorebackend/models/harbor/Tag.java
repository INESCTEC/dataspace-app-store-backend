package pt.inesctec.idsappstorebackend.models.harbor;

import java.util.Date;

public class Tag {

    public int artifact_id;
    public int id;
    public boolean immutable;
    public String name;
    public Date pull_time;
    public Date push_time;
    public int repository_id;

    public Tag() {
    }

    public int getArtifact_id() {
        return artifact_id;
    }

    public void setArtifact_id(int artifact_id) {
        this.artifact_id = artifact_id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isImmutable() {
        return immutable;
    }

    public void setImmutable(boolean immutable) {
        this.immutable = immutable;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public int getRepository_id() {
        return repository_id;
    }

    public void setRepository_id(int repository_id) {
        this.repository_id = repository_id;
    }

    public boolean containsName(String name){
        if(this.name.equals(name))
            return true;
        else
            return false;
    }
}
