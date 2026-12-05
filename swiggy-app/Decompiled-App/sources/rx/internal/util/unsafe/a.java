package rx.internal.util.unsafe;

import rx.internal.util.atomic.LinkedQueueNode;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ boolean a(Unsafe unsafe, MpscLinkedQueue mpscLinkedQueue, long j2, Object obj, LinkedQueueNode linkedQueueNode) {
        while (!unsafe.compareAndSwapObject(mpscLinkedQueue, j2, obj, linkedQueueNode)) {
            if (unsafe.getObject(mpscLinkedQueue, j2) != obj) {
                return false;
            }
        }
        return true;
    }
}
