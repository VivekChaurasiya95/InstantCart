package rx.internal.util.atomic;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class LinkedQueueNode<E> extends AtomicReference<LinkedQueueNode<E>> {
    private static final long serialVersionUID = 2404266111789071508L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f91053a;

    public LinkedQueueNode(Object obj) {
        this.f91053a = obj;
    }
}
