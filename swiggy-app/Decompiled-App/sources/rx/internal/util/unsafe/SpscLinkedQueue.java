package rx.internal.util.unsafe;

import com.google.gson.internal.c;
import rx.internal.util.atomic.LinkedQueueNode;

/* JADX INFO: loaded from: classes8.dex */
public final class SpscLinkedQueue<E> extends BaseLinkedQueue<E> {
    public SpscLinkedQueue() {
        spProducerNode(new LinkedQueueNode<>());
        spConsumerNode(this.producerNode);
        this.consumerNode.lazySet(null);
    }

    @Override // java.util.Queue
    public boolean offer(E e2) {
        if (e2 == null) {
            c.s("null elements not allowed");
            return false;
        }
        LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>(e2);
        this.producerNode.lazySet(linkedQueueNode);
        this.producerNode = linkedQueueNode;
        return true;
    }

    @Override // java.util.Queue
    public E peek() {
        LinkedQueueNode<E> linkedQueueNode = this.consumerNode.get();
        if (linkedQueueNode != null) {
            return (E) linkedQueueNode.f91053a;
        }
        return null;
    }

    @Override // java.util.Queue
    public E poll() {
        LinkedQueueNode<E> linkedQueueNode = this.consumerNode.get();
        if (linkedQueueNode == null) {
            return null;
        }
        E e2 = (E) linkedQueueNode.f91053a;
        linkedQueueNode.f91053a = null;
        this.consumerNode = linkedQueueNode;
        return e2;
    }
}
