package in.swiggy.android.overlays.trackCrouton;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61455a;
    public final /* synthetic */ e b;

    public /* synthetic */ b(e eVar, int i2) {
        this.f61455a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = 1;
        switch (this.f61455a) {
            case 0:
                e eVar = this.b;
                return new in.swiggy.android.overlays.trackCrouton.ui.a(eVar.b, n.a(eVar.f61474f), new TrackCroutonViewModel$trackCroutonUIData$2$1(2, eVar, e.class, "onCroutonSwiped", "onCroutonSwiped(ILjava/lang/String;)V", 0), new b(eVar, i2), eVar.f61475g, eVar.f61476h);
            default:
                this.b.e("LAST_CROUTON_REMOVED", true);
                return Unit.f87273a;
        }
    }
}
