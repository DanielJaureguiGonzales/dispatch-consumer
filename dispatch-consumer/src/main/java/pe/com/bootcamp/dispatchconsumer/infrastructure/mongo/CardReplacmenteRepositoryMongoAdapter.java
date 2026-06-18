package pe.com.bootcamp.dispatchconsumer.infrastructure.mongo;

import io.reactivex.rxjava3.core.Maybe;
import io.reactivex.rxjava3.core.Single;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pe.com.bootcamp.dispatchconsumer.domain.entity.CardReplacementEntity;
import pe.com.bootcamp.dispatchconsumer.domain.repo.CardReplacementRepository;
import reactor.adapter.rxjava.RxJava3Adapter;

@Component
@RequiredArgsConstructor
public class CardReplacmenteRepositoryMongoAdapter implements CardReplacementRepository {

    private final SpringCardReplacementReactiveRepo reactiveRepo;

    @Override
    public Maybe<CardReplacementEntity> findByRequestId(String requestId) {
        return RxJava3Adapter.monoToMaybe(reactiveRepo.findByRequestId(requestId));
    }

    @Override
    public Single<Boolean> existsByRequestId(String requestId) {
        return RxJava3Adapter.monoToSingle(reactiveRepo.existsByRequestId(requestId));
    }

    @Override
    public Single<CardReplacementEntity> save(CardReplacementEntity entity) {
        return RxJava3Adapter.monoToSingle(reactiveRepo.save(entity));
    }
}
