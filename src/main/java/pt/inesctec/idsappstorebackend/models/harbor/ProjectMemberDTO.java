package pt.inesctec.idsappstorebackend.models.harbor;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({ "role_id", "member_user" })
public class ProjectMemberDTO {

    @JsonProperty("role_id")
    private int role_id;

    @JsonProperty("member_user")
    private MemberDTO member_user;

    public ProjectMemberDTO() {
    }

    public ProjectMemberDTO(int role_id, MemberDTO member_user) {
        this.role_id = role_id;
        this.member_user = member_user;
    }

    public int getRole_id() {
        return role_id;
    }

    public void setRole_id(int role_id) {
        this.role_id = role_id;
    }

    public MemberDTO getMember_user() {
        return member_user;
    }

    public void setMember_user(MemberDTO member_user) {
        this.member_user = member_user;
    }
}
