package in.swiggy.android.feature.landing.viewmodel;

import in.swiggy.android.discovery.models.ApiSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AdaptedFunctionReference;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BaseCollectionViewModel$paginationDelegate$2 extends AdaptedFunctionReference implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        f fVar = (f) this.f87417a;
        ApiSource apiSource = ApiSource.Others;
        in.swiggy.koordinates.core.e eVar = fVar.U;
        if (eVar != null) {
            fVar.v4(eVar, apiSource, null);
        }
        return Unit.f87273a;
    }
}
