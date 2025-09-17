package stock_rest.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "STOCK_HOLDER_MASTER")
public class StockHolder {

    @Id
    @Column(name = "DMAT_ACC_NO")
    private Long dmatAccNo;

    @Column(name = "HOLDER_FNAME")
    private String holderFname;

    @Column(name = "HOLDER_LNAME")
    private String holderLname;

    @Column(name = "HOLDER_EMAIL")
    private String holderEmail;

    @Column(name = "HOLDER_MOBILE")
    private String holderMobile;

    @Column(name = "HOLDER_DOB")
    private String holderDob;

    @Column(name = "HOLDER_UID")
    private String holderUid;

    @Column(name = "HOLDER_PWD")
    private String holderPwd;

    // Default constructor
    public StockHolder() {}

    // Parameterized constructor
    public StockHolder(Long dmatAccNo, String holderFname, String holderLname,
                       String holderEmail, String holderMobile, String holderDob,
                       String holderUid, String holderPwd) {
        this.dmatAccNo = dmatAccNo;
        this.holderFname = holderFname;
        this.holderLname = holderLname;
        this.holderEmail = holderEmail;
        this.holderMobile = holderMobile;
        this.holderDob = holderDob;
        this.holderUid = holderUid;
        this.holderPwd = holderPwd;
    }

    // Getters and Setters
    public Long getDmatAccNo() {
        return dmatAccNo;
    }

    public void setDmatAccNo(Long dmatAccNo) {
        this.dmatAccNo = dmatAccNo;
    }

    public String getHolderFname() {
        return holderFname;
    }

    public void setHolderFname(String holderFname) {
        this.holderFname = holderFname;
    }

    public String getHolderLname() {
        return holderLname;
    }

    public void setHolderLname(String holderLname) {
        this.holderLname = holderLname;
    }

    public String getHolderEmail() {
        return holderEmail;
    }

    public void setHolderEmail(String holderEmail) {
        this.holderEmail = holderEmail;
    }

    public String getHolderMobile() {
        return holderMobile;
    }

    public void setHolderMobile(String holderMobile) {
        this.holderMobile = holderMobile;
    }

    public String getHolderDob() {
        return holderDob;
    }

    public void setHolderDob(String holderDob) {
        this.holderDob = holderDob;
    }

    public String getHolderUid() {
        return holderUid;
    }

    public void setHolderUid(String holderUid) {
        this.holderUid = holderUid;
    }

    public String getHolderPwd() {
        return holderPwd;
    }

    public void setHolderPwd(String holderPwd) {
        this.holderPwd = holderPwd;
    }

    // Optional: toString() method for debugging
    @Override
    public String toString() {
        return "StockHolder{" +
                "dmatAccNo=" + dmatAccNo +
                ", holderFname='" + holderFname + '\'' +
                ", holderLname='" + holderLname + '\'' +
                ", holderEmail='" + holderEmail + '\'' +
                ", holderMobile='" + holderMobile + '\'' +
                ", holderDob='" + holderDob + '\'' +
                ", holderUid='" + holderUid + '\'' +
                ", holderPwd='" + holderPwd + '\'' +
                '}';
    }
}

