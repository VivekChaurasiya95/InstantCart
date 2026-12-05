package in.swiggy.android.mvvm.viewmodels;

import in.swiggy.android.mvvm.home.d1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58064a;
    public final /* synthetic */ c b;

    public /* synthetic */ b(c cVar, int i2) {
        this.f58064a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f58064a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                cVar.c();
                return Unit.f87273a;
            default:
                in.swiggy.android.notificationkit.models.a aVar = cVar.f58083k;
                if (aVar != null) {
                    d1 d1Var = cVar.b;
                    String str = aVar.f60372f;
                    if (str == null) {
                        str = "";
                    }
                    d1Var.a(new in.swiggy.android.mvvm.home.m(str));
                    dagger.a aVar2 = cVar.f58079g;
                    if (aVar2 == null) {
                        Intrinsics.l("swiggyEventHandler");
                        throw null;
                    }
                    in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) aVar2.get();
                    dagger.a aVar4 = cVar.f58079g;
                    if (aVar4 == null) {
                        Intrinsics.l("swiggyEventHandler");
                        throw null;
                    }
                    in.swiggy.android.analytics.interfaces.a aVar5 = (in.swiggy.android.analytics.interfaces.a) aVar4.get();
                    String str2 = aVar.f60370d;
                    String str3 = str2 == null ? "" : str2;
                    String str4 = aVar.f60376j;
                    if (str4 == null) {
                        str4 = "-";
                    }
                    aVar3.d(aVar5.f(9999, "ux4-home-page", "restaurant_rating_note", str3, str4));
                    cVar.e();
                    cVar.a();
                }
                return Unit.f87273a;
        }
    }
}
