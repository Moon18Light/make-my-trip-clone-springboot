package com.makemytrip.makemytrip.repositories;

import com.makemytrip.makemytrip.models.Flight;

public interface MongoRepository<T, T1> {
    Flight save(Flight flight);
}
