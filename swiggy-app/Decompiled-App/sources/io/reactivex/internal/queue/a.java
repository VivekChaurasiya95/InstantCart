package io.reactivex.internal.queue;

import com.google.gson.internal.c;
import io.reactivex.internal.fuseable.f;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f86776a;
    public final AtomicReference b;

    public a() {
        AtomicReference atomicReference = new AtomicReference();
        this.f86776a = atomicReference;
        AtomicReference atomicReference2 = new AtomicReference();
        this.b = atomicReference2;
        MpscLinkedQueue$LinkedQueueNode mpscLinkedQueue$LinkedQueueNode = new MpscLinkedQueue$LinkedQueueNode();
        atomicReference2.lazySet(mpscLinkedQueue$LinkedQueueNode);
    }

    @Override // io.reactivex.internal.fuseable.g
    public final void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    @Override // io.reactivex.internal.fuseable.g
    public final boolean isEmpty() {
        return ((MpscLinkedQueue$LinkedQueueNode) this.b.get()) == ((MpscLinkedQueue$LinkedQueueNode) this.f86776a.get());
    }

    @Override // io.reactivex.internal.fuseable.g
    public final boolean offer(Object obj) {
        if (obj == null) {
            c.s("Null is not a valid element");
            return false;
        }
        MpscLinkedQueue$LinkedQueueNode mpscLinkedQueue$LinkedQueueNode = new MpscLinkedQueue$LinkedQueueNode();
        mpscLinkedQueue$LinkedQueueNode.f86770a = obj;
        ((MpscLinkedQueue$LinkedQueueNode) this.f86776a.getAndSet(mpscLinkedQueue$LinkedQueueNode)).lazySet(mpscLinkedQueue$LinkedQueueNode);
        return true;
    }

    @Override // io.reactivex.internal.fuseable.g
    public final Object poll() {
        MpscLinkedQueue$LinkedQueueNode mpscLinkedQueue$LinkedQueueNode;
        AtomicReference atomicReference = this.b;
        MpscLinkedQueue$LinkedQueueNode mpscLinkedQueue$LinkedQueueNode2 = (MpscLinkedQueue$LinkedQueueNode) atomicReference.get();
        MpscLinkedQueue$LinkedQueueNode mpscLinkedQueue$LinkedQueueNode3 = mpscLinkedQueue$LinkedQueueNode2.get();
        if (mpscLinkedQueue$LinkedQueueNode3 != null) {
            Object obj = mpscLinkedQueue$LinkedQueueNode3.f86770a;
            mpscLinkedQueue$LinkedQueueNode3.f86770a = null;
            atomicReference.lazySet(mpscLinkedQueue$LinkedQueueNode3);
            return obj;
        }
        if (mpscLinkedQueue$LinkedQueueNode2 == ((MpscLinkedQueue$LinkedQueueNode) this.f86776a.get())) {
            return null;
        }
        do {
            mpscLinkedQueue$LinkedQueueNode = mpscLinkedQueue$LinkedQueueNode2.get();
        } while (mpscLinkedQueue$LinkedQueueNode == null);
        Object obj2 = mpscLinkedQueue$LinkedQueueNode.f86770a;
        mpscLinkedQueue$LinkedQueueNode.f86770a = null;
        atomicReference.lazySet(mpscLinkedQueue$LinkedQueueNode);
        return obj2;
    }
}
