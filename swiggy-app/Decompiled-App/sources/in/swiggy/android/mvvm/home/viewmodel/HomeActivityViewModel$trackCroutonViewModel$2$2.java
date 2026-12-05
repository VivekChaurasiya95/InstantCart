package in.swiggy.android.mvvm.home.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class HomeActivityViewModel$trackCroutonViewModel$2$2 extends FunctionReferenceImpl implements Function1<in.swiggy.android.overlays.trackCrouton.dataSource.a, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.overlays.trackCrouton.dataSource.a aVar = (in.swiggy.android.overlays.trackCrouton.dataSource.a) obj;
        aVar.getClass();
        ((w) this.receiver).R4().a(new in.swiggy.android.mvvm.home.n(aVar.f61458a, aVar.f61463g.getId(), aVar.n));
        return Unit.f87273a;
    }
}
