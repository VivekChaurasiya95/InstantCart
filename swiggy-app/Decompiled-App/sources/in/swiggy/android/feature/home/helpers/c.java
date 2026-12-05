package in.swiggy.android.feature.home.helpers;

import android.content.SharedPreferences;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.feature.collection.compose.d;
import in.swiggy.android.tejas.feature.locationbased.f;
import in.swiggy.koordinates.compass.core.dataModels.l;
import in.swiggy.koordinates.compass.core.dataModels.q;
import io.reactivex.j;
import io.reactivex.s;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f49043a;
    public io.reactivex.processors.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f49044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.koordinates.compass.core.b f49045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.analytics.firebase.b f49046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.analytics.impl.a f49047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.feature.splash.a f49048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.analytics.newrelic.b f49049h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c0 f49050i;

    public final void a() {
        j jVarTimer = j.timer(UIConstant.DOUBLE_CLICK_TIME_INTERVAL, TimeUnit.MILLISECONDS);
        s sVar = io.reactivex.schedulers.f.f86927c;
        jVarTimer.subscribeOn(sVar).flatMap(new d(new a(this, 0), 9)).subscribeOn(sVar).subscribe(new in.swiggy.android.docamerapaybill.fragments.a(new in.swiggy.android.dosplitbill.presentation.ui.b(21), 8), new in.swiggy.android.docamerapaybill.fragments.a(new in.swiggy.android.dosplitbill.presentation.ui.b(22), 9));
    }

    public final void b() {
        boolean z = g0.f30329a;
        boolean z2 = g0.f30335h;
        boolean z3 = z || g0.f30331d;
        if (g0.b) {
            in.swiggy.android.analytics.impl.a aVar = this.f49047f;
            if (aVar == null) {
                Intrinsics.l("mSwiggyEventLogger");
                throw null;
            }
            String str = g0.f30336i;
            String str2 = g0.f30337j;
            try {
                ((in.swiggy.android.analytics.thirdparty.a) aVar.b()).getClass();
                ((in.swiggy.android.analytics.thirdparty.a) aVar.b()).h(str, str2);
            } catch (Throwable th) {
                in.swiggy.android.analytics.impl.a.i(th);
            }
            g0.b = false;
        }
        if (z3) {
            in.swiggy.android.analytics.impl.a aVar2 = this.f49047f;
            if (aVar2 == null) {
                Intrinsics.l("mSwiggyEventLogger");
                throw null;
            }
            in.swiggy.koordinates.compass.core.b bVar = this.f49045d;
            if (bVar == null) {
                Intrinsics.l("locationContext");
                throw null;
            }
            q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).b;
            aVar2.q(qVar instanceof l ? ((l) qVar).f84868a : null, g0.f30336i, g0.f30337j);
        }
        if (z2) {
            in.swiggy.android.analytics.impl.a aVar3 = this.f49047f;
            if (aVar3 == null) {
                Intrinsics.l("mSwiggyEventLogger");
                throw null;
            }
            aVar3.p();
        }
        g0.f30329a = false;
        g0.f30331d = false;
        g0.f30335h = false;
    }
}
