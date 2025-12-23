package com.common.error;

import java.util.List;
import java.util.Map;

public class RelationInUseException extends DomainException {

    public RelationInUseException(
            String entityName,          // entity bị xoá (vd: "Trạng thái nhân viên")
            Object id,                  // id bị xoá (vd: "ACTIVE")
            long totalHolderCount,      // tổng số bản ghi tham chiếu
            List<Map<String, Object>> relations // list từng quan hệ
    ) {
        super(
                ErrorCode.RELATION_IN_USE,
                String.format(
                        "%s với id %s đang được sử dụng bởi %d bản ghi liên quan",
                        entityName, id, totalHolderCount
                ),
                Map.of(
                        "id", id,
                        "totalHolderCount", totalHolderCount,
                        "relations", relations
                )
        );
    }
}
