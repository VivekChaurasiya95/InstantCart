package in.swiggy.android.track.v4.viewmodels.immersiveads;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class TrackDynamicWidgetAdsViewModel$dynamicWidgetViewModel$2$vm$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        c cVar = (c) this.receiver;
        cVar.getClass();
        if (!cVar.H.a()) {
            in.swiggy.android.track.v4.navigation.a.b(cVar.q, str, null, 6);
        }
        return Unit.f87273a;
    }
}
