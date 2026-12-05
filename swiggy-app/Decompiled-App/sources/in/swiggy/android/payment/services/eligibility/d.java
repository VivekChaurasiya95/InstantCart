package in.swiggy.android.payment.services.eligibility;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import in.juspay.hyper.constants.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.services.HyperServices;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mvvm.home.viewmodel.n;
import in.swiggy.android.tejas.payment.model.juspay.request.k;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.payment.utility.juspay.b f61760a;
    public final in.swiggy.android.analytics.newrelic.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.feature.logout.a f61761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public n f61762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f61763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f61764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f61765g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f61766h;

    public d(in.swiggy.android.payment.utility.juspay.b bVar, com.moengage.core.internal.repository.e eVar, in.swiggy.android.analytics.newrelic.b bVar2, in.swiggy.android.feature.logout.a aVar) {
        bVar.getClass();
        bVar2.getClass();
        this.f61760a = bVar;
        this.b = bVar2;
        this.f61761c = aVar;
        this.f61766h = LazyKt.lazy(new in.swiggy.android.nux.feature.fraudDetection.a(6));
    }

    public static void e(d dVar, String str, Throwable th) {
        dVar.getClass();
        in.swiggy.android.analytics.newrelic.b bVar = dVar.b;
        dVar.b();
        if (th != null) {
            String localizedMessage = th.getLocalizedMessage();
            bVar.a("eligibility_event", p0.e(new Pair("error_class", str), new Pair("eligibility_error", localizedMessage != null ? localizedMessage : "")));
            w.l(str, th);
        } else if (com.google.android.play.core.appupdate.b.z0("")) {
            bVar.a("eligibility_event", p0.e(new Pair("error_class", str), new Pair("eligibility_error", "")));
            w.e(str, "Skipping eligibility check,because ".concat(""));
        }
    }

    public abstract void a(boolean z);

    public final n b() {
        n nVar = this.f61762d;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.l("updateListener");
        throw null;
    }

    public abstract void c(WeakReference weakReference, in.swiggy.android.payment.utility.eligibility.a aVar, n nVar);

    public final void d(Function0 function0) {
        if (this.f61765g) {
            return;
        }
        in.swiggy.android.payment.utility.juspay.b bVar = this.f61760a;
        HyperServices hyperServices = bVar.f61784g;
        if (hyperServices != null && hyperServices.isInitialised()) {
            function0.invoke();
            return;
        }
        if (!this.f61763e) {
            this.f61763e = true;
            int i2 = 5;
            ((io.reactivex.disposables.a) this.f61766h.getF87262a()).b(bVar.p.l(new a(new in.swiggy.android.orderdetails.viewmodel.account.c(2, function0, this), i2), new a(new in.swiggy.android.nux.login.b(this, i2), 6)));
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) bVar.f61779a.get();
        if (appCompatActivity == null || appCompatActivity.isDestroyed()) {
            return;
        }
        bVar.z = Labels.HyperSdk.INITIATE;
        String strF = p.f("SW-FOOD");
        if (strF != null) {
            bVar.f61788k = strF;
        }
        HyperServices hyperServices2 = bVar.f61784g;
        if ((hyperServices2 == null || !hyperServices2.isInitialised()) && !bVar.f61790m) {
            bVar.f61784g = new HyperServices((FragmentActivity) appCompatActivity);
            bVar.f61790m = true;
            if (!com.google.android.play.core.appupdate.b.t0("SW-FOOD")) {
                ((in.swiggy.android.payment.utility.placeorder.f) bVar.b.get()).c(new in.swiggy.android.dls.titleBar.delegate.f(bVar, 14));
                return;
            }
            String strConcat = "com.swiggy".concat("_android");
            String strT = ((in.swiggy.android.repositories.saveablecontexts.f) bVar.f61780c).t();
            strT.getClass();
            JSONObject jSONObject = new JSONObject(m.t().c(new k(new k.a("com.swiggy", strConcat, strT, PaymentConstants.ENVIRONMENT.PRODUCTION))));
            HyperServices hyperServices3 = bVar.f61784g;
            int i3 = 0;
            if (hyperServices3 != null) {
                hyperServices3.initiate(jSONObject, new in.swiggy.android.payment.utility.juspay.a(bVar, i3));
            }
            bVar.j(jSONObject);
            bVar.f61790m = false;
        }
    }
}
