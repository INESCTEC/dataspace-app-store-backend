package pt.inesctec.idsappstorebackend.models.harbor;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AdditionLinks {

    public BuildHistory build_history;

    public AdditionLinks() {
    }

    public BuildHistory getBuild_history() {
        return build_history;
    }

    public void setBuild_history(BuildHistory build_history) {
        this.build_history = build_history;
    }
}
