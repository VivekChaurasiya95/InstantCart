package in.swiggy.android.rating.compose.screen;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62390a;
    public final /* synthetic */ p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f62391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.navigation.e f62392d;

    public /* synthetic */ f(g gVar, in.swiggy.android.compose.navigation.e eVar, p pVar) {
        this.f62390a = 2;
        this.f62391c = gVar;
        this.f62392d = eVar;
        this.b = pVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f62390a;
        p pVar = this.b;
        in.swiggy.android.compose.navigation.e eVar = this.f62392d;
        g gVar = this.f62391c;
        switch (i2) {
            case 0:
                in.swiggy.android.overlays.imRatingCrouton.util.a.c(pVar.f62416e, "store-rating-instamart");
                gVar.b(eVar, pVar.O3(false));
                break;
            case 1:
                in.swiggy.android.overlays.imRatingCrouton.util.a.c(pVar.f62416e, "store-rating-instamart");
                gVar.b(eVar, pVar.O3(false));
                break;
            default:
                gVar.b(eVar, pVar.O3(true));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ f(p pVar, g gVar, in.swiggy.android.compose.navigation.e eVar, int i2) {
        this.f62390a = i2;
        this.b = pVar;
        this.f62391c = gVar;
        this.f62392d = eVar;
    }
}
