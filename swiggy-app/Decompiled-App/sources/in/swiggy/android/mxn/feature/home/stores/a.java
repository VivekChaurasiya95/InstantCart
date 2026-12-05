package in.swiggy.android.mxn.feature.home.stores;

import androidx.databinding.ObservableBoolean;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.mvvm.e;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.grid.basevm.c;
import in.swiggy.android.tejas.feature.home.grid.model.stores.f;
import in.swiggy.android.tejas.feature.home.grid.model.stores.g;
import in.swiggy.android.tejas.feature.home.grid.model.stores.h;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b {
    public final int A;
    public final String B;
    public final String C;
    public final String D;
    public final String E;
    public final String F;
    public final ObservableBoolean G;
    public final ObservableBoolean H;
    public final String I;
    public final String J;
    public final ObservableBoolean K;
    public final int L;
    public final int M;
    public final boolean N;
    public final String O;
    public final Lazy P;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h f59010k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f59011l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f59012m;
    public final in.swiggy.android.analytics.interfaces.a n;
    public final c o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final Integer t;
    public final String u;
    public in.swiggy.android.commons.utils.contextservice.c v;
    public k w;
    public final int x;
    public final int y;
    public final int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:100:0x027f  */
    /* JADX WARN: Code duplicated, block: B:102:0x0298  */
    /* JADX WARN: Code duplicated, block: B:104:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:105:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:108:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:111:0x02db  */
    /* JADX WARN: Code duplicated, block: B:114:0x0328  */
    /* JADX WARN: Code duplicated, block: B:116:0x032c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0178  */
    /* JADX WARN: Code duplicated, block: B:73:0x017d  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:94:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:97:0x020c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r15v2 */
    public a(h hVar, String str, int i2, in.swiggy.android.analytics.interfaces.a aVar, int i3, int i4, c cVar, e eVar, String str2, String str3) throws Throwable {
        String strB;
        Throwable th;
        ObservableBoolean observableBoolean;
        in.swiggy.android.tejas.feature.home.grid.model.stores.b bVarB;
        ?? A;
        ObservableBoolean observableBoolean2;
        HashMap mapE;
        in.swiggy.android.commons.utils.contextservice.c cVar2;
        in.swiggy.android.commons.utils.contextservice.c cVar3;
        int iN;
        int iN2;
        in.swiggy.android.tejas.feature.home.grid.model.stores.a aVar2;
        String strB2;
        in.swiggy.android.tejas.feature.home.grid.model.stores.a aVar3;
        String strB3;
        f fVarA;
        f fVarA2;
        String strB4;
        super(aVar, "impression-image-card-item", hVar.a().c(), str, "click-image-card-item", hVar.a().c(), str, i2);
        hVar.getClass();
        str.getClass();
        aVar.getClass();
        eVar.getClass();
        str2.getClass();
        this.f59010k = hVar;
        this.f59011l = str;
        this.f59012m = i2;
        this.n = aVar;
        this.o = cVar;
        this.p = str2;
        this.q = str3;
        this.r = "image_card";
        this.s = hVar.a().c();
        this.t = Integer.valueOf(i2);
        this.u = "collection";
        g gVarA = hVar.a();
        float f2 = (i4 == 1 || (i2 >= (i4 + (-1)) * i3)) ? 100.0f : 90.0f;
        in.swiggy.android.tejas.feature.home.grid.model.stores.b bVarB2 = gVarA.b();
        String str4 = "";
        String strK = (bVarB2 == null || (strB4 = bVarB2.b()) == null) ? "" : x0.k(strB4);
        this.C = strK;
        this.D = gVarA.f();
        String strA = gVarA.a();
        this.E = strA;
        this.F = gVarA.e();
        in.swiggy.android.tejas.feature.home.grid.model.stores.e eVarG = gVarA.g();
        String strB5 = (eVarG == null || (fVarA2 = eVarG.a()) == null || (strB5 = fVarA2.b()) == null) ? "" : strB5;
        in.swiggy.android.tejas.feature.home.grid.model.stores.e eVarG2 = gVarA.g();
        String strA2 = (eVarG2 == null || (fVarA = eVarG2.a()) == null || (strA2 = fVarA.a()) == null) ? "" : strA2;
        ObservableBoolean observableBoolean3 = new ObservableBoolean(false);
        this.G = observableBoolean3;
        ObservableBoolean observableBoolean4 = new ObservableBoolean(false);
        this.H = observableBoolean4;
        in.swiggy.android.tejas.feature.home.grid.model.stores.b bVarB3 = gVarA.b();
        List listA = bVarB3 != null ? bVarB3.a() : null;
        if (listA == null || listA.isEmpty() || StringsKt.T(((in.swiggy.android.tejas.feature.home.grid.model.stores.a) listA.get(0)).b())) {
            observableBoolean3.f(false);
            strB = "";
        } else {
            observableBoolean3.f(true);
            strB = ((in.swiggy.android.tejas.feature.home.grid.model.stores.a) listA.get(0)).b();
        }
        this.I = strB;
        in.swiggy.android.tejas.feature.home.grid.model.stores.b bVarB4 = gVarA.b();
        List listA2 = bVarB4 != null ? bVarB4.a() : null;
        if ((listA2 != null ? listA2.size() : 0) > 1) {
            th = null;
            if (Intrinsics.e((listA2 == null || (aVar3 = (in.swiggy.android.tejas.feature.home.grid.model.stores.a) listA2.get(1)) == null || (strB3 = aVar3.b()) == null) ? null : Boolean.valueOf(!StringsKt.T(strB3)), Boolean.TRUE)) {
                observableBoolean4.f(true);
                if (listA2 != null && (aVar2 = (in.swiggy.android.tejas.feature.home.grid.model.stores.a) listA2.get(1)) != null && (strB2 = aVar2.b()) != null) {
                    str4 = strB2;
                }
            }
            this.J = str4;
            observableBoolean = new ObservableBoolean(false);
            this.K = observableBoolean;
            bVarB = gVarA.b();
            if (bVarB != null) {
                A = bVarB.a();
            } else {
                A = th;
            }
            int i5 = 81;
            if (A != 0 || ((Collection) A).isEmpty()) {
                observableBoolean.f(false);
            } else {
                String strA3 = ((in.swiggy.android.tejas.feature.home.grid.model.stores.a) A.get(0)).a();
                observableBoolean.f(true);
                if (x.q(strA3, in.swiggy.android.tejas.commons.oldapi.utils.a.FREEBIE_TAG, true)) {
                    i5 = 80;
                }
            }
            this.L = i5;
            int i6 = in.swiggy.android.mxn.h.offer_icon_color;
            this.N = !StringsKt.T(strK);
            observableBoolean2 = new ObservableBoolean(false);
            StringBuilder sb = new StringBuilder();
            if (StringsKt.T(strB5) && !StringsKt.T(strA2)) {
                sb.append(strA2 + "  •  " + strB5);
            } else if (!StringsKt.T(strB5) && !StringsKt.T(strA2)) {
                sb.append("--  •  ".concat(strA2));
            } else if (StringsKt.T(strB5) && StringsKt.T(strA2)) {
                sb.append(strB5.concat("  •  --"));
            } else {
                observableBoolean2.f(false);
            }
            observableBoolean2.f(true);
            this.O = sb.toString();
            mapE = p0.e(new Pair("id", gVarA.c()), new Pair("widgetId", str));
            w1 w1Var = (w1) eVar.f57536a;
            this.v = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
            this.w = (k) w1Var.r.get();
            this.M = M0().a(i6);
            this.z = M0().n(in.swiggy.android.commonsui.ui.g.dimen_92dp);
            this.A = M0().n(in.swiggy.android.commonsui.ui.g.dimen_92dp);
            M0().n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
            cVar2 = this.v;
            if (cVar2 != null) {
                Intrinsics.l("contextService");
                throw th;
            }
            this.x = new androidx.dynamicanimation.animation.g(f2, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).b.d()).a().intValue();
            cVar3 = this.v;
            if (cVar3 != null) {
                Intrinsics.l("contextService");
                throw th;
            }
            this.B = in.swiggy.android.commons.utils.contextservice.c.f(cVar3, this.A, this.z, gVarA.d(), null, mapE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            if (observableBoolean4.b) {
                iN = M0().n(in.swiggy.android.commonsui.ui.g.dimen_30dp);
            } else {
                iN = 0;
            }
            iN2 = observableBoolean3.b ? M0().n(in.swiggy.android.commonsui.ui.g.dimen_20dp) : 0;
            if (StringsKt.T(strA)) {
                iN2 -= M0().n(in.swiggy.android.commonsui.ui.g.dimen_10dp);
                iN -= M0().n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
            }
            this.y = M0().n(in.swiggy.android.commonsui.ui.g.dimen_128dp) + iN2 + iN;
            M0().n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
            M0().n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
            M0().n(in.swiggy.android.commonsui.ui.g.dimen_12dp);
            this.P = LazyKt.lazy(new in.swiggy.android.mxn.bindingadapters.x(this, 12));
        }
        th = null;
        observableBoolean4.f(false);
        this.J = str4;
        observableBoolean = new ObservableBoolean(false);
        this.K = observableBoolean;
        bVarB = gVarA.b();
        if (bVarB != null) {
            A = bVarB.a();
        } else {
            A = th;
        }
        int i7 = 81;
        if (A != 0) {
            observableBoolean.f(false);
        } else {
            observableBoolean.f(false);
        }
        this.L = i7;
        int i8 = in.swiggy.android.mxn.h.offer_icon_color;
        this.N = !StringsKt.T(strK);
        observableBoolean2 = new ObservableBoolean(false);
        StringBuilder sb2 = new StringBuilder();
        if (StringsKt.T(strB5)) {
            if (!StringsKt.T(strB5)) {
                if (StringsKt.T(strB5)) {
                    observableBoolean2.f(false);
                } else {
                    observableBoolean2.f(false);
                }
            } else if (StringsKt.T(strB5)) {
                observableBoolean2.f(false);
            } else {
                observableBoolean2.f(false);
            }
        } else if (!StringsKt.T(strB5)) {
            if (StringsKt.T(strB5)) {
                observableBoolean2.f(false);
            } else {
                observableBoolean2.f(false);
            }
        } else if (StringsKt.T(strB5)) {
            observableBoolean2.f(false);
        } else {
            observableBoolean2.f(false);
        }
        observableBoolean2.f(true);
        this.O = sb2.toString();
        mapE = p0.e(new Pair("id", gVarA.c()), new Pair("widgetId", str));
        w1 w1Var2 = (w1) eVar.f57536a;
        this.v = (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get();
        this.w = (k) w1Var2.r.get();
        this.M = M0().a(i8);
        this.z = M0().n(in.swiggy.android.commonsui.ui.g.dimen_92dp);
        this.A = M0().n(in.swiggy.android.commonsui.ui.g.dimen_92dp);
        M0().n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        cVar2 = this.v;
        if (cVar2 != null) {
            Intrinsics.l("contextService");
            throw th;
        }
        this.x = new androidx.dynamicanimation.animation.g(f2, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).b.d()).a().intValue();
        cVar3 = this.v;
        if (cVar3 != null) {
            Intrinsics.l("contextService");
            throw th;
        }
        this.B = in.swiggy.android.commons.utils.contextservice.c.f(cVar3, this.A, this.z, gVarA.d(), null, mapE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
        if (observableBoolean4.b) {
            iN = M0().n(in.swiggy.android.commonsui.ui.g.dimen_30dp);
        } else {
            iN = 0;
        }
        if (observableBoolean3.b) {
        }
        if (StringsKt.T(strA)) {
            iN2 -= M0().n(in.swiggy.android.commonsui.ui.g.dimen_10dp);
            iN -= M0().n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        }
        this.y = M0().n(in.swiggy.android.commonsui.ui.g.dimen_128dp) + iN2 + iN;
        M0().n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        M0().n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        M0().n(in.swiggy.android.commonsui.ui.g.dimen_12dp);
        this.P = LazyKt.lazy(new in.swiggy.android.mxn.bindingadapters.x(this, 12));
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.r;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    public final k M0() {
        k kVar = this.w;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.u;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return this.t;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return Integer.valueOf(this.f59012m);
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.p;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.n;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.s;
    }
}
