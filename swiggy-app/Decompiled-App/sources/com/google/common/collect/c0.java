package com.google.common.collect;

import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
public final class c0 implements Spliterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Spliterator f23023a;
    public final Spliterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function f23024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f23026e;

    public c0(Spliterator spliterator, Spliterator spliterator2, Function function, int i2, long j2) {
        this.f23023a = spliterator;
        this.b = spliterator2;
        this.f23024c = function;
        this.f23025d = i2;
        this.f23026e = j2;
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f23025d;
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        Spliterator spliterator = this.f23023a;
        if (spliterator != null) {
            this.f23026e = Math.max(this.f23026e, spliterator.estimateSize());
        }
        return Math.max(this.f23026e, 0L);
    }

    @Override // java.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        Spliterator spliterator = this.f23023a;
        if (spliterator != null) {
            spliterator.forEachRemaining(consumer);
            this.f23023a = null;
        }
        this.b.forEachRemaining(new a0(0, this, consumer));
        this.f23026e = 0L;
    }

    @Override // java.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        do {
            Spliterator spliterator = this.f23023a;
            if (spliterator != null && spliterator.tryAdvance(consumer)) {
                long j2 = this.f23026e;
                if (j2 == Long.MAX_VALUE) {
                    return true;
                }
                this.f23026e = j2 - 1;
                return true;
            }
            this.f23023a = null;
        } while (this.b.tryAdvance(new b0(this, 0)));
        return false;
    }

    @Override // java.util.Spliterator
    public final Spliterator trySplit() {
        Spliterator spliteratorTrySplit = this.b.trySplit();
        if (spliteratorTrySplit == null) {
            Spliterator spliterator = this.f23023a;
            if (spliterator == null) {
                return null;
            }
            this.f23023a = null;
            return spliterator;
        }
        int i2 = this.f23025d & (-65);
        long jEstimateSize = estimateSize();
        if (jEstimateSize < Long.MAX_VALUE) {
            jEstimateSize /= 2;
            this.f23026e -= jEstimateSize;
            this.f23025d = i2;
        }
        c0 c0Var = new c0(this.f23023a, spliteratorTrySplit, this.f23024c, i2, jEstimateSize);
        this.f23023a = null;
        return c0Var;
    }
}
