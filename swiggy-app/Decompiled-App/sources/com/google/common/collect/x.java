package com.google.common.collect;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
public final class x implements Spliterator, Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f23097a = null;
    public final /* synthetic */ Spliterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Predicate f23098c;

    public x(Spliterator spliterator, Predicate predicate) {
        this.b = spliterator;
        this.f23098c = predicate;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f23097a = obj;
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.b.characteristics() & 277;
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return this.b.estimateSize() / 2;
    }

    @Override // java.util.Spliterator
    public final Comparator getComparator() {
        return this.b.getComparator();
    }

    @Override // java.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        while (this.b.tryAdvance(this)) {
            try {
                Object obj = this.f23097a;
                if (this.f23098c.test(obj)) {
                    consumer.accept(obj);
                    this.f23097a = null;
                    return true;
                }
                this.f23097a = null;
            } catch (Throwable th) {
                this.f23097a = null;
                throw th;
            }
        }
        return false;
    }

    @Override // java.util.Spliterator
    public final Spliterator trySplit() {
        Spliterator spliteratorTrySplit = this.b.trySplit();
        if (spliteratorTrySplit == null) {
            return null;
        }
        Predicate predicate = this.f23098c;
        predicate.getClass();
        return new x(spliteratorTrySplit, predicate);
    }
}
