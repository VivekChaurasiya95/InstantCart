package in.swiggy.android.rating.compose.screen;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class n implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62411a;
    public final /* synthetic */ p b;

    public /* synthetic */ n(p pVar, int i2) {
        this.f62411a = i2;
        this.b = pVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f62411a;
        int i3 = 2;
        p pVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.viewmodelfactoryutils.error.j jVar = new in.swiggy.android.viewmodelfactoryutils.error.j(in.swiggy.android.commonsui.ui.h.connection_error, "", null, new n(pVar, i3), new n(pVar, 3));
                pVar.f62424m.injectMembers(jVar);
                return jVar;
            case 1:
                in.swiggy.android.analytics.interfaces.a aVar = pVar.f62416e;
                aVar.getClass();
                aVar.a(in.swiggy.android.overlays.imRatingCrouton.util.a.b("impression-delivery-rating", aVar, "store-rating-instamart", null, null, null, 56));
                return Unit.f87273a;
            case 2:
                if (((in.swiggy.android.commons.utils.contextservice.b) pVar.f62418g).J()) {
                    pVar.L3();
                }
                return Unit.f87273a;
            default:
                Object obj = pVar.f62419h.get();
                obj.getClass();
                ((in.swiggy.android.mndutils.interfaces.p) obj).q("store-rating-instamart", false);
                io.reactivex.disposables.a aVar2 = pVar.A;
                if (aVar2 != null) {
                    aVar2.dispose();
                }
                io.reactivex.disposables.a aVar3 = new io.reactivex.disposables.a();
                aVar3.b(((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) pVar.f62423l.get())).O.i(io.reactivex.schedulers.f.f86927c).p(io.reactivex.android.schedulers.b.a()).k(new in.swiggy.android.payment.services.eligibility.a(new o(pVar, i3), 12)));
                pVar.A = aVar3;
                return Unit.f87273a;
        }
    }
}
