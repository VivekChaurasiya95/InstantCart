package kotlinx.coroutines.channels;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.e2;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BufferedChannel$onReceiveCatching$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
    public static final BufferedChannel$onReceiveCatching$1 b = new BufferedChannel$onReceiveCatching$1(3, b.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        i iVar;
        b bVar = (b) obj;
        kotlinx.coroutines.selects.e eVar = (kotlinx.coroutines.selects.e) obj2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = b.f87737d;
        bVar.getClass();
        i iVar2 = (i) b.f87742i.get(bVar);
        while (!bVar.x()) {
            long andIncrement = b.f87738e.getAndIncrement(bVar);
            long j2 = c.b;
            long j3 = andIncrement / j2;
            int i2 = (int) (andIncrement % j2);
            if (iVar2.f88133c != j3) {
                i iVarQ = bVar.q(j3, iVar2);
                if (iVarQ == null) {
                    continue;
                } else {
                    iVar = iVarQ;
                }
            } else {
                iVar = iVar2;
            }
            Object objI = bVar.I(iVar, i2, andIncrement, eVar);
            i iVar3 = iVar;
            if (objI == c.f87759m) {
                e2 e2Var = eVar instanceof e2 ? (e2) eVar : null;
                if (e2Var != null) {
                    e2Var.a(iVar3, i2);
                }
            } else if (objI == c.o) {
                if (andIncrement < bVar.u()) {
                    iVar3.a();
                }
                iVar2 = iVar3;
            } else {
                if (objI == c.n) {
                    defpackage.e.f("unexpected");
                    return null;
                }
                iVar3.a();
                ((kotlinx.coroutines.selects.d) eVar).f88255e = objI;
            }
            return Unit.f87273a;
        }
        ((kotlinx.coroutines.selects.d) eVar).f88255e = c.f87758l;
        return Unit.f87273a;
    }
}
