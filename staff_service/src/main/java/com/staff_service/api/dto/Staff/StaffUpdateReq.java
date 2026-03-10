package com.staff_service.api.dto.Staff;

import com.staff_service.domain.entity.enums.StaffStatus;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StaffUpdateReq {

    @NotBlank(message = "{StaffProfile.fullName.notBlank}")
    @Size(max = 128, message = "{StaffProfile.fullName.size}")
    private String fullName;

    @Size(max = 32, message = "{StaffProfile.englishName.size}")
    private String englishName;

    @Email(message = "{StaffProfile.email.invalid}")
    @Size(max = 128, message = "{StaffProfile.email.size}")
    private String email;

    @Past(message = "{StaffProfile.birthday.past}")
    private LocalDate birthday;

    @Size(max = 10, message = "{StaffProfile.phone.size}")
    private String phone;

    private Boolean gender;

    @Size(max = 255, message = "{StaffProfile.address.size}")
    private String address;

    @Size(max = 32, message = "{Staff.staffStatusId.size}")
    private StaffStatus status;

    @Size(max = 1024, message = "{Staff.note.size}")
    private String note;
}

