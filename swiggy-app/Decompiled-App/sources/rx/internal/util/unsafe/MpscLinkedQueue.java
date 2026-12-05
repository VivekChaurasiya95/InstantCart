package rx.internal.util.unsafe;

import com.google.gson.internal.c;
import rx.internal.util.atomic.LinkedQueueNode;

/* JADX INFO: loaded from: classes8.dex */
public final class MpscLinkedQueue<E> extends BaseLinkedQueue<E> {
    public MpscLinkedQueue() {
        LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>();
        this.consumerNode = linkedQueueNode;
        xchgProducerNode(linkedQueueNode);
    }

    @Override // java.util.Queue
    public final boolean offer(E e2) {
        if (e2 == null) {
            c.s("null elements not allowed");
            return false;
        }
        LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>(e2);
        xchgProducerNode(linkedQueueNode).lazySet(linkedQueueNode);
        return true;
    }

    @Override // java.util.Queue
    public final E peek() {
        LinkedQueueNode<E> linkedQueueNode;
        LinkedQueueNode<E> linkedQueueNode2 = this.consumerNode;
        LinkedQueueNode<E> linkedQueueNode3 = linkedQueueNode2.get();
        if (linkedQueueNode3 != null) {
            return (E) linkedQueueNode3.f91053a;
        }
        if (linkedQueueNode2 == lvProducerNode()) {
            return null;
        }
        do {
            linkedQueueNode = linkedQueueNode2.get();
        } while (linkedQueueNode == null);
        return (E) linkedQueueNode.f91053a;
    }

    @Override // java.util.Queue
    public final E poll() {
        LinkedQueueNode<E> linkedQueueNode;
        LinkedQueueNode<E> linkedQueueNodeLpConsumerNode = lpConsumerNode();
        LinkedQueueNode<E> linkedQueueNode2 = linkedQueueNodeLpConsumerNode.get();
        if (linkedQueueNode2 != null) {
            E e2 = (E) linkedQueueNode2.f91053a;
            linkedQueueNode2.f91053a = null;
            spConsumerNode(linkedQueueNode2);
            return e2;
        }
        if (linkedQueueNodeLpConsumerNode == lvProducerNode()) {
            return null;
        }
        do {
            linkedQueueNode = linkedQueueNodeLpConsumerNode.get();
        } while (linkedQueueNode == null);
        E e3 = (E) linkedQueueNode.f91053a;
        linkedQueueNode.f91053a = null;
        this.consumerNode = linkedQueueNode;
        return e3;
    }

    public final LinkedQueueNode<E> xchgProducerNode(LinkedQueueNode<E> linkedQueueNode) {
        while (true) {
            LinkedQueueNode<E> linkedQueueNode2 = this.producerNode;
            MpscLinkedQueue<E> mpscLinkedQueue = this;
            LinkedQueueNode<E> linkedQueueNode3 = linkedQueueNode;
            if (a.a(UnsafeAccess.UNSAFE, mpscLinkedQueue, BaseLinkedQueueProducerNodeRef.P_NODE_OFFSET, linkedQueueNode2, linkedQueueNode3)) {
                return linkedQueueNode2;
            }
            this = mpscLinkedQueue;
            linkedQueueNode = linkedQueueNode3;
        }
    }
}
