package in.swiggy.android.feature.landing.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BaseCollectionViewModel$init$4$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.feature.header.location.e eVar = (in.swiggy.android.feature.header.location.e) this.receiver;
        in.swiggy.android.commonapp_kit.feature.header.location.a.a(eVar.v, false, null, 7);
        eVar.b4().d(eVar.b4().t(eVar.x, "click-change-location", "-", 9999));
        return Unit.f87273a;
    }
}
