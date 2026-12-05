package in.swiggy.android;

import android.content.Context;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dagger.a f79590a;

    public /* synthetic */ y(dagger.a aVar) {
        this.f79590a = aVar;
    }

    public final void a(Context context, in.swiggy.android.notificationkit.pushnotification.o oVar) throws JSONException {
        int i2 = SwiggyApplication.e1;
        context.getClass();
        Object obj = this.f79590a.get();
        obj.getClass();
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) obj;
        if (oVar instanceof in.swiggy.android.notificationkit.pushnotification.j) {
            in.swiggy.android.notificationkit.pushnotification.j jVar = (in.swiggy.android.notificationkit.pushnotification.j) oVar;
            org.slf4j.helpers.g.N(context, aVar, jVar.c(), jVar.d(), jVar.a());
        } else if (oVar instanceof in.swiggy.android.notificationkit.pushnotification.n) {
            in.swiggy.android.notificationkit.pushnotification.n nVar = (in.swiggy.android.notificationkit.pushnotification.n) oVar;
            org.slf4j.helpers.g.R(context, aVar, nVar.e(), nVar.c(), nVar.d(), nVar.f(), nVar.g(), nVar.a());
        } else if (oVar instanceof in.swiggy.android.notificationkit.pushnotification.g) {
            in.swiggy.android.notificationkit.pushnotification.g gVar = (in.swiggy.android.notificationkit.pushnotification.g) oVar;
            org.slf4j.helpers.g.L(context, aVar, gVar.c(), gVar.d(), gVar.e(), gVar.a());
        } else if (oVar instanceof in.swiggy.android.notificationkit.pushnotification.l) {
            in.swiggy.android.notificationkit.pushnotification.l lVar = (in.swiggy.android.notificationkit.pushnotification.l) oVar;
            org.slf4j.helpers.g.P(context, aVar, lVar.a(), lVar.c(), lVar.d());
        } else if (oVar instanceof in.swiggy.android.notificationkit.pushnotification.m) {
            in.swiggy.android.notificationkit.pushnotification.m mVar = (in.swiggy.android.notificationkit.pushnotification.m) oVar;
            org.slf4j.helpers.g.Q(context, aVar, mVar.a(), mVar.e(), mVar.c(), mVar.d(), mVar.f());
        } else if (oVar instanceof in.swiggy.android.notificationkit.pushnotification.k) {
            in.swiggy.android.notificationkit.pushnotification.k kVar = (in.swiggy.android.notificationkit.pushnotification.k) oVar;
            org.slf4j.helpers.g.O(context, aVar, "digital-menu-live", kVar.c(), kVar.d());
        } else if (oVar instanceof in.swiggy.android.notificationkit.pushnotification.i) {
            in.swiggy.android.notificationkit.pushnotification.i iVar = (in.swiggy.android.notificationkit.pushnotification.i) oVar;
            org.slf4j.helpers.g.M(context, aVar, iVar.a(), iVar.d(), iVar.e(), iVar.g(), iVar.f(), iVar.c());
        } else if (!(oVar instanceof in.swiggy.android.notificationkit.pushnotification.h)) {
            androidx.work.impl.model.p.j();
            return;
        }
        com.bumptech.glide.f.H(oVar);
    }
}
