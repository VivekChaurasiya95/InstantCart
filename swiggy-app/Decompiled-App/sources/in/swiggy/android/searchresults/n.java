package in.swiggy.android.searchresults;

import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f64071a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f64072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.home.model.b f64073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f64074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f64075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f64076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f64077h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f64078i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f64079j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f64080k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f64081l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f64082m;
    public int n;
    public boolean o;

    public n(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar) {
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        this.f64071a = cVar;
        this.b = kVar;
        this.f64072c = aVar;
        this.f64074e = new ObservableField("back_to_top/ChevronUpStroke.png");
        this.f64075f = new ObservableField("Back to top");
        this.f64076g = new ObservableBoolean(false);
        this.f64077h = kVar.f(in.swiggy.android.dls.i.dls_generic_chevron_up_12dp);
        this.f64078i = kVar.n(in.swiggy.android.mxn.i.dimen_16dp);
        this.f64082m = "";
    }

    public final int a() {
        return this.f64078i;
    }

    public final ObservableBoolean b() {
        return this.f64076g;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    /* JADX WARN: Code duplicated, block: B:36:0x0081  */
    /* JADX WARN: Code duplicated, block: B:38:0x0084  */
    public final void c(int i2) {
        int i3;
        int i4;
        in.swiggy.android.tejas.feature.home.model.b bVar = this.f64073d;
        if (bVar != null) {
            int iC = bVar.c();
            ObservableBoolean observableBoolean = this.f64076g;
            if (iC != -1) {
                int iC2 = bVar.c();
                String str = this.f64082m;
                int iHashCode = str.hashCode();
                if (iHashCode != -1910162254) {
                    if (iHashCode != -1287375043) {
                        if (iHashCode == 2098586 && str.equals(in.swiggy.android.tejas.feature.search.api.e.DISH_TAB_ID)) {
                            i4 = this.f64080k;
                        } else {
                            i4 = 0;
                        }
                    } else if (str.equals(in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID)) {
                        i4 = this.f64079j;
                    } else {
                        i4 = 0;
                    }
                } else if (str.equals(VoucherItemKt.DINEOUT)) {
                    i4 = this.f64081l;
                } else {
                    i4 = 0;
                }
                if (i2 > iC2 + i4) {
                    observableBoolean.f(true);
                    if (this.o) {
                        i3 = i2;
                    } else {
                        String str2 = Intrinsics.e(this.f64082m, VoucherItemKt.DINEOUT) ? "DO-srp" : "explore";
                        Map mapQ = androidx.compose.ui.unit.a.q("tab", this.f64082m);
                        in.swiggy.android.analytics.interfaces.a aVar = this.f64072c;
                        i3 = i2;
                        aVar.a(aVar.v(i2, str2, "impression-back-to-top-crouton", "", mapQ));
                    }
                    this.o = true;
                } else {
                    i3 = i2;
                    if (i3 != -1) {
                        observableBoolean.f(false);
                    }
                }
            } else {
                i3 = i2;
                if (i3 != -1) {
                    observableBoolean.f(false);
                }
            }
        } else {
            i3 = i2;
        }
        this.n = i3;
    }

    public final void d() {
        this.f64073d = null;
        this.f64076g.f(false);
        this.o = false;
    }

    public final void e(in.swiggy.android.tejas.feature.home.model.b bVar) {
        bVar.getClass();
        this.f64073d = bVar;
        int i2 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
        in.swiggy.android.mvvm.services.k kVar = this.b;
        this.f64074e.f(in.swiggy.android.commons.utils.contextservice.c.l(this.f64071a, kVar.n(i2), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), bVar.b(), null, 56));
        this.f64075f.f(bVar.d());
    }
}
