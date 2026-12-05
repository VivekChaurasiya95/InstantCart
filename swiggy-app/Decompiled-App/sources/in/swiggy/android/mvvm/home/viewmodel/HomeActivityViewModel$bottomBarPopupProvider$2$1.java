package in.swiggy.android.mvvm.home.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class HomeActivityViewModel$bottomBarPopupProvider$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public HomeActivityViewModel$bottomBarPopupProvider$2$1(Object obj) {
        super(0, obj, w.class, "onFYIClose", "onFYIClose()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        w wVar = (w) this.receiver;
        in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar = wVar.b4;
        if (fVar != null) {
            fVar.a().f(false);
        }
        in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar2 = wVar.b4;
        if (fVar2 != null) {
            fVar2.b();
        }
        wVar.C5(true);
        return Unit.f87273a;
    }
}
