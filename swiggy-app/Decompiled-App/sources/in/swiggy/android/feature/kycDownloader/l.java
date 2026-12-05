package in.swiggy.android.feature.kycDownloader;

import androidx.lifecycle.ViewModel;
import in.swiggy.android.w;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f49230a;
    public in.swiggy.android.analytics.newrelic.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f49231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q0 f49232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e0 f49233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q0 f49234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e0 f49235g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k f49236h;

    public l() {
        q0 q0VarA = kotlinx.coroutines.flow.i.a(d.f49220a);
        this.f49232d = q0VarA;
        this.f49233e = kotlinx.coroutines.flow.i.d(q0VarA);
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(a.f49216c);
        this.f49234f = q0VarA2;
        this.f49235g = kotlinx.coroutines.flow.i.d(q0VarA2);
        this.f49236h = new k(this);
    }

    public final k J3() {
        return this.f49236h;
    }

    public final void K3(String str) {
        HashMap mapP = androidx.compose.ui.unit.a.p("download_status", str);
        in.swiggy.android.analytics.newrelic.b bVar = this.b;
        if (bVar != null) {
            bVar.a("kyc_dfm", mapP);
        } else {
            Intrinsics.l("newrelicPerformanceUtils");
            throw null;
        }
    }

    public final void L3() {
        in.swiggy.android.mvvm.services.k kVar = this.f49230a;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        String string = kVar.getString(w.kyc_bottom_sheet_downloading_title);
        in.swiggy.android.mvvm.services.k kVar2 = this.f49230a;
        if (kVar2 == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        f fVar = new f(string, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kVar2.getString(w.kyc_bottom_sheet_downloading_subtitle));
        q0 q0Var = this.f49232d;
        q0Var.getClass();
        q0Var.l(null, fVar);
    }

    public final void M3() {
        in.swiggy.android.mvvm.services.k kVar = this.f49230a;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        String string = kVar.getString(w.kyc_bottom_sheet_error_title);
        in.swiggy.android.mvvm.services.k kVar2 = this.f49230a;
        if (kVar2 == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        e eVar = new e(string, kVar2.getString(w.kyc_bottom_sheet_error_subtitle));
        q0 q0Var = this.f49232d;
        q0Var.getClass();
        q0Var.l(null, eVar);
    }
}
