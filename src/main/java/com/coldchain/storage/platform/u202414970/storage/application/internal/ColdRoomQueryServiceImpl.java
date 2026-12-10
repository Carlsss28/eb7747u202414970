package com.coldchain.storage.platform.u202414970.storage.application.internal;

import com.coldchain.storage.platform.u202414970.storage.application.queries.GetAllColdRoomsQuery;
import com.coldchain.storage.platform.u202414970.storage.application.queryservices.ColdRoomQueryService;
import com.coldchain.storage.platform.u202414970.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202414970.storage.domain.repository.ColdRoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ColdRoomQueryServiceImpl  implements ColdRoomQueryService {
    private final ColdRoomRepository coldRoomRepository;
    public ColdRoomQueryServiceImpl(ColdRoomRepository coldRoomRepository) {
        this.coldRoomRepository = coldRoomRepository;
    }
    @Override
    public List<ColdRoom> handle(GetAllColdRoomsQuery query) {
        return coldRoomRepository.findAll();
    }

}
