package com.staff_service.api.dto.Staff;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class StaffReq {

    @NotBlank(message = "{StaffProfile.fullName.notBlank}")
    @Size(min = 2, max = 64, message = "{StaffProfile.fullName.size}")
    private String fullName;

    @NotBlank(message = "{StaffProfile.englishName.notBlank}")
    @Size(min = 2, max = 32, message = "{StaffProfile.englishName.size}")
    private String englishName;

    @Email(message = "{StaffProfile.email.invalid}")
    @Size(min = 10, max = 128, message = "{StaffProfile.email.size}")
    private String email;

    @Past(message = "{StaffProfile.birthday.past}")
    private LocalDate birthday;

    @NotBlank(message = "{StaffProfile.phone.notBlank}")
    @Size(min = 10, max = 10, message = "{StaffProfile.phone.size}")
    private String phone;

    private Boolean gender;

    @Size(max = 255, message = "{StaffProfile.address.size}")
    private String address;

    @Size(max = 32, message = "{Staff.staffStatusId.size}")
    private String status;

    @Size(max = 1024, message = "{Staff.note.size}")
    private String note;

}
