package in.swiggy.android.suggesterpage.fragment;

import in.swiggy.android.mvvm.services.k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SuggesterFragment$setupAipOverlays$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        in.swiggy.android.suggesterpage.viewmodel.d dVar = (in.swiggy.android.suggesterpage.viewmodel.d) this.receiver;
        k kVar = dVar.u;
        if (kVar != null) {
            dVar.a4(kVar.d(in.swiggy.android.suggesterpage.d.aip_max_restaurant_limit_message, Integer.valueOf(iIntValue)));
            return Unit.f87273a;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }
}
