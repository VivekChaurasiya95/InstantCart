package com.google.common.collect;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;

/* JADX INFO: loaded from: classes4.dex */
public final class z implements Spliterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Spliterator.OfInt f23105a;
    public final /* synthetic */ IntFunction b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f23106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Comparator f23107d;

    public z(Spliterator.OfInt ofInt, IntFunction intFunction, int i2, Comparator comparator) {
        this.b = intFunction;
        this.f23106c = i2;
        this.f23107d = comparator;
        this.f23105a = ofInt;
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f23106c | 16464;
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return this.f23105a.estimateSize();
    }

    @Override // java.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        this.f23105a.forEachRemaining((IntConsumer) new y(consumer, this.b, 0));
    }

    @Override // java.util.Spliterator
    public final Comparator getComparator() {
        if (hasCharacteristics(4)) {
            return this.f23107d;
        }
        kotlinx.io.a.z();
        return null;
    }

    @Override // java.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        return this.f23105a.tryAdvance((IntConsumer) new y(consumer, this.b, 1));
    }

    @Override // java.util.Spliterator
    public final Spliterator trySplit() {
        Spliterator.OfInt ofIntTrySplit = this.f23105a.trySplit();
        if (ofIntTrySplit == null) {
            return null;
        }
        return new z(ofIntTrySplit, this.b, this.f23106c, this.f23107d);
    }
}
