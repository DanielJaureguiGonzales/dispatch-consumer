package pe.com.bootcamp.dispatchconsumer.domain.repo;

import io.reactivex.rxjava3.core.Maybe;
import io.reactivex.rxjava3.core.Single;
import pe.com.bootcamp.dispatchconsumer.domain.entity.CardReplacementEntity;

public interface CardReplacementRepository {
    Maybe<CardReplacementEntity> findByRequestId(String requestId);
    Single<Boolean> existsByRequestId(String requestId);
    Single<CardReplacementEntity> save(CardReplacementEntity entity);
}
