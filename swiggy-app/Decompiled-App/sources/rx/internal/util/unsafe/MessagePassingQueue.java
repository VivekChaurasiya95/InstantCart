package rx.internal.util.unsafe;

/* JADX INFO: loaded from: classes8.dex */
interface MessagePassingQueue<M> {
    boolean isEmpty();

    boolean offer(M m2);

    M peek();

    M poll();

    int size();
}
