package in.swiggy.android.overlays.imRatingCrouton.ui;

import androidx.databinding.ObservableFloat;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.mvvm.viewmodels.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f61396a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f61397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableFloat f61398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.nux.loginsignup.ui.otp.a f61399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f61400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f61401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f61402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f61403i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f61404j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Function2 f61405k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Function1 f61406l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public j f61407m;

    public b(String str, String str2, in.swiggy.android.analytics.interfaces.a aVar, String str3, Function2 function2, Function1 function1, in.swiggy.android.commonsui.utils.dls.a aVar2, in.swiggy.android.nux.loginsignup.ui.otp.a aVar3) {
        ObservableFloat observableFloat = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        str2.getClass();
        aVar.getClass();
        str3.getClass();
        aVar2.getClass();
        this.f61396a = aVar;
        this.b = str3;
        this.f61397c = aVar2;
        this.f61398d = observableFloat;
        this.f61399e = aVar3;
        this.f61400f = str;
        this.f61401g = str2;
        this.f61402h = "";
        this.f61403i = "";
        this.f61404j = "";
        this.f61405k = function2;
        this.f61406l = function1;
    }

    public static void d(b bVar, Function2 function2, Function1 function1, int i2) {
        if ((i2 & 1) != 0) {
            function2 = null;
        }
        if ((i2 & 2) != 0) {
            function1 = null;
        }
        if (function2 != null) {
            bVar.f61405k = function2;
        }
        if (function1 != null) {
            bVar.f61406l = function1;
        } else {
            bVar.getClass();
        }
    }

    public static void f(b bVar, String str, String str2, int i2) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        if (str != null) {
            bVar.f61403i = str;
        }
        if (str2 != null) {
            bVar.f61404j = str2;
        } else {
            bVar.getClass();
        }
    }

    public final String a() {
        return this.f61402h;
    }

    public final void b() {
        j jVar = this.f61407m;
        if (jVar != null) {
            this.f61398d.y3(jVar);
        }
        this.f61407m = null;
    }

    public final void c() {
        b();
        j jVar = new j(this, 8);
        this.f61398d.z(jVar);
        this.f61407m = jVar;
    }

    public final void e(String str) {
        this.b = str;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
