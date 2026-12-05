package androidx.room;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class RoomDatabase$closeBarrier$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Exception {
        u uVar = (u) this.receiver;
        androidx.concurrent.futures.q qVar = uVar.f11857a;
        if (qVar == null) {
            Intrinsics.l("coroutineScope");
            throw null;
        }
        kotlinx.coroutines.n.h(qVar, null);
        uVar.j();
        s sVar = uVar.f11860e;
        if (sVar != null) {
            sVar.f11843f.close();
            return Unit.f87273a;
        }
        Intrinsics.l("connectionManager");
        throw null;
    }
}
