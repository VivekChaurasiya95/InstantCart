package androidx.room;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class InvalidationTracker$implementation$1 extends FunctionReferenceImpl implements Function1<Set<? extends Integer>, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Set set = (Set) obj;
        set.getClass();
        i iVar = (i) this.receiver;
        ReentrantLock reentrantLock = iVar.f11819d;
        reentrantLock.lock();
        try {
            List listE0 = CollectionsKt.E0(iVar.f11818c.values());
            reentrantLock.unlock();
            Iterator it = listE0.iterator();
            while (it.hasNext()) {
                ((m) it.next()).b(set);
            }
            return Unit.f87273a;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
