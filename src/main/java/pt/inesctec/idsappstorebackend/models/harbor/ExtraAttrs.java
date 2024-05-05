package pt.inesctec.idsappstorebackend.models.harbor;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExtraAttrs {

    public String architecture;
    public String author;
    public Config config;
    public String created;
    public String os;
}
