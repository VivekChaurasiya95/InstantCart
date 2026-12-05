package in.swiggy.android.feature.landing.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BaseCollectionViewModel$paginationDelegate$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.koordinates.core.e eVar;
        f fVar = (f) this.receiver;
        if (!fVar.V && (eVar = fVar.U) != null) {
            fVar.C0 = false;
            f.w4(fVar, eVar, null, 6);
        }
        return Unit.f87273a;
    }
}
