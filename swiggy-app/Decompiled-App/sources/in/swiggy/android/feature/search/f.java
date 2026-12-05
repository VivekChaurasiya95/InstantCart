package in.swiggy.android.feature.search;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.discovery.usecases.u1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f50247a;
    public final y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f50248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f50249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f50250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f50251f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function1 f50252g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f50253h;
    public int p;
    public int q;
    public d r;
    public Boolean t;
    public Boolean u;
    public boolean v;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f50254i = new ObservableField();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f50255j = new ObservableBoolean(false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f50256k = new ObservableBoolean(false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f50257l = new ObservableBoolean(false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f50258m = new ObservableBoolean(false);
    public final ObservableBoolean n = new ObservableBoolean(false);
    public final ObservableBoolean o = new ObservableBoolean(false);
    public com.payu.crashlogger.request.h s = new com.payu.crashlogger.request.h();
    public boolean w = true;
    public final Lazy x = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new c(this, 0));
    public final e y = new e(this);

    public f(in.swiggy.android.mvvm.services.k kVar, y yVar, y yVar2, y yVar3, k kVar2, Function0 function0, Function1 function1, int i2) {
        this.f50247a = kVar;
        this.b = yVar;
        this.f50248c = yVar2;
        this.f50249d = yVar3;
        this.f50250e = kVar2;
        this.f50251f = function0;
        this.f50252g = function1;
        this.f50253h = i2;
    }

    public final boolean a() {
        List list;
        in.swiggy.android.widget.primaryfilters.b bVar = (in.swiggy.android.widget.primaryfilters.b) this.f50254i.b;
        if (bVar == null || (list = bVar.F) == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof in.swiggy.android.widget.primaryfilters.internal.e) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((in.swiggy.android.widget.primaryfilters.internal.e) it.next()).f76427a.p()) {
                return true;
            }
        }
        return false;
    }

    public final void b() {
        ObservableField observableField = this.f50254i;
        in.swiggy.android.widget.primaryfilters.b bVar = (in.swiggy.android.widget.primaryfilters.b) observableField.b;
        if (bVar != null) {
            bVar.M0(1.0f);
        }
        this.s = new com.payu.crashlogger.request.h();
        this.o.f(false);
        this.v = false;
        this.w = true;
        this.f50255j.f(false);
        this.f50256k.f(false);
        this.f50257l.f(false);
        this.f50258m.f(false);
        this.n.f(false);
        this.t = null;
        this.u = null;
        observableField.f(null);
        this.p = 0;
        ((u1) this.x.getF87262a()).a();
        this.q = 0;
        this.r = null;
    }

    public final void c(boolean z, boolean z2, boolean z3) {
        in.swiggy.android.feature.search.facets.f fVarK = this.b.b.k();
        in.swiggy.android.feature.search.facets.f fVarL = this.f50248c.b.l();
        int i2 = in.swiggy.android.commonsui.ui.g.dimen_8dp;
        in.swiggy.android.mvvm.services.k kVar = this.f50247a;
        int iN = kVar.n(i2);
        int iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp);
        int iN3 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        if (z3) {
            fVarK.p1().f(iN2);
            fVarK.P0().f(iN);
            fVarL.p1().f(0);
            fVarL.P0().f(0);
            return;
        }
        if (!z && !z2) {
            fVarK.p1().f(iN3);
            fVarK.P0().f(iN3);
            fVarL.P0().f(0);
            return;
        }
        fVarK.p1().f(iN);
        ObservableInt observableIntP0 = fVarK.P0();
        if (!z2) {
            iN = iN2;
        }
        observableIntP0.f(iN);
        if (z2) {
            fVarL.p1().f(0);
        }
        ObservableInt observableIntP1 = fVarL.P0();
        if (!z2) {
            iN2 = 0;
        }
        observableIntP1.f(iN2);
    }

    public final void d(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = this.o.b;
        boolean z6 = !z5 && z && this.b.b.k().x.b;
        boolean z7 = !z5 && z2 && this.f50248c.b.l().x.b;
        if (Intrinsics.e(this.t, Boolean.valueOf(z6)) && Intrinsics.e(this.u, Boolean.valueOf(z7))) {
            if (z4) {
                c(z6, z7, z3);
            }
        } else {
            this.t = Boolean.valueOf(z6);
            this.u = Boolean.valueOf(z7);
            this.f50257l.f(z6);
            this.f50258m.f(z7);
            this.n.f(z6 || z7);
            c(z6, z7, z3);
        }
    }
}
