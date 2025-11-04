package com.example.conncet_my_doctor.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "hospital")
public class Hospital {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "hospital_id")
    private Integer hospitalId;

    @Column(name = "hospital_name", nullable = false, length = 100)
    @NotBlank(message = "Hospital name is mandatory")
    private String hospitalName;

    @Column(name = "registration_no", nullable = false, unique = true, length = 45)
    private String registrationNo;

    @Column(name = "year_established", length = 4)
    private String yearEstablished;

    @Column(name = "hospital_type", length = 45)
    private String hospitalType;

    @Column(name = "total_departments")
    private Integer totalDepartments;

    @Column(name = "location", length = 100)
    private String location;

    @Column(name = "full_address", length = 150)
    private String fullAddress;

    @Column(name = "contact_no", length = 45)
    @Pattern(regexp = "^[0-9]{10}$", message = "Contact number must be 10 digits")
    private String contactNo;

    @Email(message = "Invalid email format")
    @Column(name = "email", length = 45)
    private String email;

    @Column(name = "website", length = 45)
    private String website;

    @Column(name = "emergency_services", columnDefinition = "TINYINT(1)")
    private Boolean emergencyServices;

    @Column(name = "bed_capacity")
    private Integer bedCapacity;

    @Column(name = "rating", precision = 3, scale = 1)
    private BigDecimal rating;

    public Hospital() {}

    public Hospital(String hospitalName, String registrationNo, String location, Integer bedCapacity) {
        this.hospitalName = hospitalName;
        this.registrationNo = registrationNo;
        this.location = location;
        this.bedCapacity = bedCapacity;
    }

    // Getters and Setters
    public Integer getHospitalId() { return hospitalId; }
    public void setHospitalId(Integer hospitalId) { this.hospitalId = hospitalId; }

    public String getHospitalName() { return hospitalName; }
    public void setHospitalName(String hospitalName) { this.hospitalName = hospitalName; }

    public String getRegistrationNo() { return registrationNo; }
    public void setRegistrationNo(String registrationNo) { this.registrationNo = registrationNo; }

    public String getYearEstablished() { return yearEstablished; }
    public void setYearEstablished(String yearEstablished) { this.yearEstablished = yearEstablished; }

    public String getHospitalType() { return hospitalType; }
    public void setHospitalType(String hospitalType) { this.hospitalType = hospitalType; }

    public Integer getTotalDepartments() { return totalDepartments; }
    public void setTotalDepartments(Integer totalDepartments) { this.totalDepartments = totalDepartments; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getFullAddress() { return fullAddress; }
    public void setFullAddress(String fullAddress) { this.fullAddress = fullAddress; }

    public String getContactNo() { return contactNo; }
    public void setContactNo(String contactNo) { this.contactNo = contactNo; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getWebsite() { return website; }
    public void setWebsite(String website) { this.website = website; }

    public Boolean getEmergencyServices() { return emergencyServices; }
    public void setEmergencyServices(Boolean emergencyServices) { this.emergencyServices = emergencyServices; }

    public Integer getBedCapacity() { return bedCapacity; }
    public void setBedCapacity(Integer bedCapacity) { this.bedCapacity = bedCapacity; }

    public BigDecimal getRating() { return rating; }
    public void setRating(BigDecimal rating) { this.rating = rating; }
}
