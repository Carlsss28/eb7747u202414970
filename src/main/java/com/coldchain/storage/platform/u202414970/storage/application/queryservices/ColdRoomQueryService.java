package com.coldchain.storage.platform.u202414970.storage.application.queryservices;

import com.coldchain.storage.platform.u202414970.storage.application.queries.GetAllColdRoomsQuery;
import com.coldchain.storage.platform.u202414970.storage.domain.model.aggregates.ColdRoom;

import java.util.List;

public interface ColdRoomQueryService {
    List<ColdRoom> handle(GetAllColdRoomsQuery query);
}
