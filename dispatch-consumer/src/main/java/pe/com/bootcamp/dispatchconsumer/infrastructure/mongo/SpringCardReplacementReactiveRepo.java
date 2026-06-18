package pe.com.bootcamp.dispatchconsumer.infrastructure.mongo;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import pe.com.bootcamp.dispatchconsumer.domain.entity.CardReplacementEntity;
import reactor.core.publisher.Mono;

public interface SpringCardReplacementReactiveRepo
        extends ReactiveMongoRepository<CardReplacementEntity, String> {

    Mono<Boolean> existsByRequestId(String requestId);

    Mono<CardReplacementEntity> findByRequestId(String requestId);

}
