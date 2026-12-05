package in.swiggy.android.feature.home.bookinghud;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.mxn.grid.nativemxn.u;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f49014a;
    public final in.swiggy.android.deeplink.interfaces.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f49015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f49016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f49017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableInt f49018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.feature.bottombar.a f49019g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.mvvm.home.viewmodel.b f49020h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.mvvm.home.viewmodel.b f49021i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ObservableBoolean f49022j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableBoolean f49023k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f49024l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f49025m;
    public boolean n;
    public boolean o;
    public boolean p;
    public in.swiggy.android.feature.bottombar.a q;
    public Integer r;
    public Boolean s;
    public in.swiggy.android.feature.bottombar.a t;
    public Boolean u;
    public final Lazy v;
    public final i w;
    public final i x;
    public final i y;
    public final i z;

    public j(dagger.a aVar, in.swiggy.android.deeplink.interfaces.b bVar, in.swiggy.android.analytics.interfaces.a aVar2) {
        aVar.getClass();
        bVar.getClass();
        aVar2.getClass();
        this.f49014a = aVar;
        this.b = bVar;
        this.f49015c = aVar2;
        this.f49016d = new ObservableField();
        this.f49017e = new ObservableBoolean(false);
        this.v = LazyKt.lazy(new in.swiggy.android.feature.bottombar.c(this, 3));
        this.w = new i(this, 3);
        this.x = new i(this, 2);
        this.y = new i(this, 1);
        this.z = new i(this, 0);
    }

    public final void a() {
        if (this.n) {
            in.swiggy.android.feature.bottombar.a aVar = this.f49019g;
            if (aVar != null) {
                aVar.b.y3(this.x);
            }
            this.n = false;
        }
        if (this.o) {
            ObservableInt observableInt = this.f49018f;
            if (observableInt != null) {
                observableInt.y3(this.y);
            }
            this.o = false;
        }
        if (this.p) {
            in.swiggy.android.feature.bottombar.a aVar2 = this.q;
            if (aVar2 != null) {
                aVar2.b.y3(this.z);
            }
            this.q = null;
            this.p = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    public final void b() {
        boolean z;
        in.swiggy.android.feature.bottombar.a aVar;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        if (this.f49025m) {
            String str = ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) this.f49014a.get())).b;
            if (str == null) {
                str = "";
            }
            in.swiggy.android.mvvm.home.viewmodel.b bVar = this.f49021i;
            String strH4 = bVar != null ? bVar.b.h4() : null;
            String str2 = strH4 != null ? strH4 : "";
            in.swiggy.android.deeplinks.a aVar2 = (in.swiggy.android.deeplinks.a) this.b;
            String strE = aVar2.e(str);
            String strE2 = aVar2.e(str2);
            if (!com.bumptech.glide.e.A(strE) || (!(StringsKt.T(strE2) || com.bumptech.glide.e.A(strE2)) || ((observableBoolean = this.f49022j) != null && observableBoolean.b && (observableBoolean2 = this.f49023k) != null && observableBoolean2.b))) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        ObservableBoolean observableBoolean3 = this.f49017e;
        boolean z2 = observableBoolean3.b;
        if (z && !z2) {
            ObservableInt observableInt = this.f49018f;
            this.r = observableInt != null ? Integer.valueOf(observableInt.b) : null;
            in.swiggy.android.feature.bottombar.a aVar3 = this.f49019g;
            this.s = aVar3 != null ? Boolean.valueOf(aVar3.b.b) : null;
            in.swiggy.android.mvvm.home.viewmodel.b bVar2 = this.f49020h;
            in.swiggy.android.feature.bottombar.a aVar4 = bVar2 != null ? (in.swiggy.android.feature.bottombar.a) bVar2.invoke() : null;
            this.t = aVar4;
            this.u = aVar4 != null ? Boolean.valueOf(aVar4.b.b) : null;
            in.swiggy.android.overlays.trackCrouton.analytics.a aVar5 = (in.swiggy.android.overlays.trackCrouton.analytics.a) this.v.getF87262a();
            u uVar = (u) this.f49016d.b;
            aVar5.c(uVar != null ? uVar.f3 : null);
        }
        observableBoolean3.f(z);
        if (!z) {
            if (z2) {
                c();
                a();
                return;
            }
            return;
        }
        ObservableInt observableInt2 = this.f49018f;
        if (observableInt2 != null) {
            observableInt2.f(8);
        }
        in.swiggy.android.feature.bottombar.a aVar6 = this.f49019g;
        if (aVar6 != null) {
            aVar6.b.f(false);
        }
        in.swiggy.android.mvvm.home.viewmodel.b bVar3 = this.f49020h;
        if (bVar3 != null && (aVar = (in.swiggy.android.feature.bottombar.a) bVar3.invoke()) != null) {
            ObservableBoolean observableBoolean4 = aVar.b;
            observableBoolean4.f(false);
            boolean z3 = this.p;
            if (!z3 || this.q != aVar) {
                i iVar = this.z;
                if (z3) {
                    in.swiggy.android.feature.bottombar.a aVar7 = this.q;
                    if (aVar7 != null) {
                        aVar7.b.y3(iVar);
                    }
                    this.q = null;
                    this.p = false;
                }
                this.q = aVar;
                this.p = true;
                observableBoolean4.z(iVar);
            }
        }
        if (!this.n) {
            this.n = true;
            in.swiggy.android.feature.bottombar.a aVar8 = this.f49019g;
            if (aVar8 != null) {
                aVar8.b.z(this.x);
            }
        }
        if (this.o) {
            return;
        }
        this.o = true;
        ObservableInt observableInt3 = this.f49018f;
        if (observableInt3 != null) {
            observableInt3.z(this.y);
        }
    }

    public final void c() {
        Integer num = this.r;
        if (num != null) {
            int iIntValue = num.intValue();
            ObservableInt observableInt = this.f49018f;
            if (observableInt != null) {
                observableInt.f(iIntValue);
            }
        }
        Boolean bool = this.s;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            in.swiggy.android.feature.bottombar.a aVar = this.f49019g;
            if (aVar != null) {
                aVar.b.f(zBooleanValue);
            }
        }
        Boolean bool2 = this.u;
        if (bool2 != null) {
            boolean zBooleanValue2 = bool2.booleanValue();
            in.swiggy.android.feature.bottombar.a aVar2 = this.t;
            if (aVar2 != null) {
                aVar2.b.f(zBooleanValue2);
            }
        }
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = null;
    }
}
