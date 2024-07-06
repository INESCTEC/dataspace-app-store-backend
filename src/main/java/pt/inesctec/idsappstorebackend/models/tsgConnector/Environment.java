package pt.inesctec.idsappstorebackend.models.tsgConnector;

public class Environment {

    private String name;
    private String value;

    public String getName() { return name; }
    public void setName(String value) { this.name = value; }

    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }

    public Environment() {
    }

    public Environment(String name, String value) {
        this.name = name;
        this.value = value;
    }

    public Environment(Environment environment){
        this.name= environment.getName();
        this.value = environment.getValue();
    }
    public Environment clone(){
        return new Environment(this);
    }


}
