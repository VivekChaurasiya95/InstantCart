package in.swiggy.android.feature.home;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class HomeConfigViewModel$showMultiCTAPopupDialog$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public final /* synthetic */ c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeConfigViewModel$showMultiCTAPopupDialog$2$1(c cVar) {
        super(0, m.class, "clearMultiCTAPopUp", "showMultiCTAPopupDialog$clearMultiCTAPopUp(Lin/swiggy/android/feature/home/HomeConfigViewModel;)V", 0);
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.b.r = null;
        return Unit.f87273a;
    }
}
