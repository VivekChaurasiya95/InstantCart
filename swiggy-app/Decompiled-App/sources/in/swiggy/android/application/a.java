package in.swiggy.android.application;

import android.app.Application;
import com.facebook.internal.x;
import com.newrelic.agent.android.NewRelic;
import in.swiggy.android.analytics.newrelic.m;
import in.swiggy.android.apputils.g0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30171a;
    public final /* synthetic */ b b;

    public /* synthetic */ a(b bVar, int i2) {
        this.f30171a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f30171a;
        b bVar = this.b;
        switch (i2) {
            case 0:
                bVar.getClass();
                x.F(new androidx.work.impl.utils.g(bVar, 5));
                in.swiggy.android.repositories.interfaces.a aVar = (in.swiggy.android.repositories.interfaces.a) bVar.h().get();
                if (aVar != null) {
                    in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) aVar;
                    if (fVar.T()) {
                        NewRelic.setUserId(fVar.t());
                    } else {
                        NewRelic.setUserId("0");
                        m.b("user_sid", "");
                    }
                }
                Application application = bVar.f30172a;
                in.swiggy.android.repositories.interfaces.a aVar2 = (in.swiggy.android.repositories.interfaces.a) bVar.h().get();
                if (aVar2 != null) {
                    if (((in.swiggy.android.repositories.saveablecontexts.f) aVar2).T()) {
                        in.swiggy.android.analytics.mixpanel.b.e(application, aVar2);
                    } else {
                        in.swiggy.android.analytics.mixpanel.b.f(application);
                    }
                }
                return Unit.f87273a;
            default:
                if (((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) bVar.h().get())).T()) {
                    dagger.a aVar3 = bVar.f30177g;
                    if (aVar3 == null) {
                        Intrinsics.l("mSwiggyEventLogger");
                        throw null;
                    }
                    ((in.swiggy.android.analytics.impl.a) aVar3.get()).w(g0.f30336i);
                }
                return Unit.f87273a;
        }
    }
}
