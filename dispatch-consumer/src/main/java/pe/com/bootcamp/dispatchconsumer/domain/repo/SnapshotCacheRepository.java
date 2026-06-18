package pe.com.bootcamp.dispatchconsumer.domain.repo;

import io.reactivex.rxjava3.core.Maybe;

public interface SnapshotCacheRepository {
    Maybe<String> getSnapshotJson(String requestId);
}
