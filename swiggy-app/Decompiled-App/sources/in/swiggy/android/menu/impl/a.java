package in.swiggy.android.menu.impl;

import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.menucommons.datamodel.i0;
import in.swiggy.android.menucommons.datamodel.n0;
import in.swiggy.android.menucommons.datamodel.o0;
import in.swiggy.android.menucommons.datamodel.p;
import in.swiggy.android.menucommons.datamodel.p0;
import in.swiggy.android.menucommons.datamodel.r;
import in.swiggy.android.menucommons.datamodel.r0;
import in.swiggy.android.menucommons.datamodel.s;
import in.swiggy.android.menucommons.datamodel.t;
import in.swiggy.android.menucommons.datamodel.t0;
import in.swiggy.android.menucommons.datamodel.u0;
import in.swiggy.android.menucommons.datamodel.x;
import in.swiggy.android.menucommons.datamodel.x0;
import in.swiggy.android.menucommons.datamodel.z0;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.egregiouscart.model.EgregiousCartComms;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData f56022a;
    public final MutableLiveData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableBoolean f56023c;

    public a() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f56022a = mutableLiveData;
        this.b = mutableLiveData;
        this.f56023c = new ObservableBoolean(false);
    }

    public final void a(int i2) {
        this.f56022a.setValue(new l(new in.swiggy.android.menucommons.datamodel.a(i2)));
    }

    public final void b(String str, Function0 function0) {
        str.getClass();
        this.f56022a.setValue(new l(new r(str, function0)));
    }

    public final void c(String str) {
        this.f56022a.setValue(new l(new s(str)));
    }

    public final void d(EgregiousCartComms egregiousCartComms) {
        this.f56022a.setValue(new l(new t(egregiousCartComms)));
    }

    public final void e(String str, MenuItem menuItem, Restaurant restaurant, AnalyticsData analyticsData, Function0 function0, boolean z) {
        restaurant.getClass();
        this.f56022a.setValue(new l(new x(str, menuItem, restaurant, analyticsData, function0, z)));
    }

    public final void f() {
        this.f56022a.setValue(new l(new p()));
    }

    public final void g() {
        this.f56022a.setValue(new l(i0.f56070a));
    }

    public final void h(int i2, int i3, boolean z) {
        this.f56022a.setValue(new l(new n0(z, i2, i3)));
    }

    public final void i() {
        this.f56022a.setValue(new l(o0.f56086a));
    }

    public final void j() {
        this.f56022a.setValue(new l(p0.f56087a));
    }

    public final void k(boolean z) {
        this.f56022a.setValue(new l(new r0(z)));
    }

    public final void l(String str, String str2, boolean z) {
        this.f56022a.setValue(new l(new t0(str, str2, z)));
    }

    public final void m() {
        this.f56022a.setValue(new l(u0.f56102a));
    }

    public final void n(String str, float f2, Integer num, long j2, boolean z) {
        this.f56022a.setValue(new l(new x0(str, f2, num, j2, z)));
    }

    public final void o(boolean z) {
        this.f56022a.setValue(new l(new z0(z)));
    }
}
