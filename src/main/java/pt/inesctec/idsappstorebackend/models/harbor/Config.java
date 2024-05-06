package pt.inesctec.idsappstorebackend.models.harbor;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.util.ArrayList;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({ "Entrypoint", "Env" })
public class Config {

    @JsonProperty("Entrypoint")
    public ArrayList<String> entrypoint;
    @JsonProperty("Env")
    public ArrayList<String> env;

    public Config() {
    }

    public ArrayList<String> getEntrypoint() {
        return entrypoint;
    }

    public void setEntrypoint(ArrayList<String> entrypoint) {
        this.entrypoint = entrypoint;
    }

    public ArrayList<String> getEnv() {
        return env;
    }

    public void setEnv(ArrayList<String> env) {
        this.env = env;
    }
}
