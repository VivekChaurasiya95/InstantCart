package kotlinx.coroutines.channels;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BufferedChannel$onReceiveCatching$2 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
    public static final BufferedChannel$onReceiveCatching$2 b = new BufferedChannel$onReceiveCatching$2(3, b.class, "processResultSelectReceiveCatching", "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        b bVar = (b) obj;
        AtomicLongFieldUpdater atomicLongFieldUpdater = b.f87737d;
        bVar.getClass();
        if (obj3 == c.f87758l) {
            obj3 = new f(bVar.r());
        }
        return new h(obj3);
    }
}
