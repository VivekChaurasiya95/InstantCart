package in.swiggy.android.menupage.widgetviewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuFilterBadgeViewModelV5$createVegToggleViewModel$3 extends FunctionReferenceImpl implements Function1<Float, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        k kVar = (k) this.receiver;
        in.swiggy.android.listingkit.handlers.c cVar = kVar.r;
        if (cVar != null) {
            cVar.I2(new in.swiggy.android.listingkit.rvactions.c(fFloatValue), kVar);
        }
        return Unit.f87273a;
    }
}
