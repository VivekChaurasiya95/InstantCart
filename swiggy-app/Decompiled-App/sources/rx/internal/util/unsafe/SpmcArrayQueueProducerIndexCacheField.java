package rx.internal.util.unsafe;

/* JADX INFO: loaded from: classes8.dex */
abstract class SpmcArrayQueueProducerIndexCacheField<E> extends SpmcArrayQueueMidPad<E> {
    private volatile long producerIndexCache;

    public SpmcArrayQueueProducerIndexCacheField(int i2) {
        super(i2);
    }

    public final long lvProducerIndexCache() {
        return this.producerIndexCache;
    }

    public final void svProducerIndexCache(long j2) {
        this.producerIndexCache = j2;
    }
}
