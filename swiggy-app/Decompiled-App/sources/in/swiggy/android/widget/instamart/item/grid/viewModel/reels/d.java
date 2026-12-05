package in.swiggy.android.widget.instamart.item.grid.viewModel.reels;

import android.content.Context;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.facebook.appevents.internal.e;
import com.google.android.exoplayer2.r;
import in.swiggy.android.commonsui.exoplayer.f;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.listingkit.interfaces.p;
import in.swiggy.android.listingkit.interfaces.u;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.widget.instamart.item.component.reels.g;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends in.swiggy.android.widget.commons.d implements p, u {
    public final ObservableBoolean A;
    public final ObservableField B;
    public final ObservableField C;
    public final ObservableField D;
    public final c E;
    public boolean F;
    public r G;
    public Long H;
    public boolean I;
    public boolean J;
    public Boolean K;
    public Boolean L;
    public String M;
    public boolean N;
    public boolean O;
    public final Lazy P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.tejas.im.analytics.a f74298a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f74299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f74300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f74301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f74302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlin.jvm.functions.d f74303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f74304h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function1 f74305i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function1 f74306j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function1 f74307k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function0 f74308l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function2 f74309m;
    public final Function2 n;
    public final in.swiggy.android.widget.instamart.item.kit.b o;
    public final String p;
    public final Map q;
    public final Function0 r;
    public final in.swiggy.android.widget.instamart.item.dependencies.a s;
    public final Lazy t;
    public final Lazy u;
    public final b v;
    public final b w;
    public final a x;
    public final ObservableBoolean y;
    public final ObservableBoolean z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [in.swiggy.android.widget.instamart.item.grid.viewModel.reels.b] */
    public d(in.swiggy.android.tejas.im.analytics.a aVar, int i2, int i3, int i4, Function1 function1, Function1 function2, kotlin.jvm.functions.d dVar, Function1 function3, Function1 function4, Function1 function5, Function1 function6, Function0 function0, final Function2 function7, final Function2 function8, in.swiggy.android.widget.instamart.item.kit.b bVar, String str, Map map, Function0 function9, in.swiggy.android.widget.instamart.item.dependencies.a aVar2) {
        aVar.getClass();
        str.getClass();
        this.f74298a = aVar;
        this.b = i2;
        this.f74299c = i3;
        this.f74300d = i4;
        this.f74301e = function1;
        this.f74302f = function2;
        this.f74303g = dVar;
        this.f74304h = function3;
        this.f74305i = function4;
        this.f74306j = function5;
        this.f74307k = function6;
        this.f74308l = function0;
        this.f74309m = function7;
        this.n = function8;
        this.o = bVar;
        this.p = str;
        this.q = map;
        this.r = function9;
        this.s = aVar2;
        final int i5 = 0;
        this.t = LazyKt.lazy(new a(this, i5));
        final int i6 = 1;
        this.u = LazyKt.lazy(new a(this, i6));
        this.v = new Function1() { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.reels.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = i5;
                d dVar2 = this;
                Function2 function10 = function7;
                Context context = (Context) obj;
                switch (i7) {
                    case 0:
                        context.getClass();
                        function10.invoke(Integer.valueOf(dVar2.b), context);
                        break;
                    default:
                        context.getClass();
                        function10.invoke(Integer.valueOf(dVar2.b), context);
                        break;
                }
                return Unit.f87273a;
            }
        };
        this.w = function8 != null ? new Function1() { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.reels.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = i6;
                d dVar2 = this;
                Function2 function10 = function8;
                Context context = (Context) obj;
                switch (i7) {
                    case 0:
                        context.getClass();
                        function10.invoke(Integer.valueOf(dVar2.b), context);
                        break;
                    default:
                        context.getClass();
                        function10.invoke(Integer.valueOf(dVar2.b), context);
                        break;
                }
                return Unit.f87273a;
            }
        } : 0;
        this.x = new a(this, 2);
        this.y = new ObservableBoolean(true);
        this.z = new ObservableBoolean(false);
        String strB = this.f74298a.d().b();
        this.A = new ObservableBoolean(((strB == null || StringsKt.T(strB)) ? 1 : 0) ^ 1);
        this.B = new ObservableField(Integer.valueOf(Q0(this.f74298a.d())));
        this.C = new ObservableField();
        this.D = new ObservableField();
        this.E = new c(this);
        this.M = "";
        this.P = LazyKt.lazy(new a(this, 3));
    }

    public static int Q0(in.swiggy.android.tejas.im.reels.models.c cVar) {
        String strB = null;
        if (Intrinsics.e(cVar.f(), Boolean.TRUE)) {
            in.swiggy.android.tejas.im.reels.models.a aVarC = cVar.c();
            if (aVarC != null) {
                strB = aVarC.a();
            }
        } else {
            in.swiggy.android.tejas.im.reels.models.a aVarC2 = cVar.c();
            if (aVarC2 != null) {
                strB = aVarC2.b();
            }
        }
        return e.Q(strB, 0);
    }

    @Override // in.swiggy.android.listingkit.interfaces.u
    public final void C1(boolean z) {
        if (Intrinsics.e(this.L, Boolean.valueOf(z))) {
            return;
        }
        this.L = Boolean.valueOf(z);
        int i2 = this.b;
        if (!z) {
            this.f74307k.invoke(Integer.valueOf(i2));
            return;
        }
        in.swiggy.android.widget.instamart.item.grid.viewModel.reels.analytics.b bVar = (in.swiggy.android.widget.instamart.item.grid.viewModel.reels.analytics.b) this.P.getF87262a();
        if (!bVar.f74292g) {
            bVar.f74292g = true;
            bVar.b(EventType.IMPRESSION);
        }
        this.f74306j.invoke(Integer.valueOf(i2));
    }

    public final void F0(r rVar) {
        rVar.getClass();
        String str = this.M;
        R0();
        this.N = true;
        this.O = false;
        rVar.W(this.E);
        this.G = rVar;
        in.swiggy.android.widget.instamart.item.component.reels.a aVar = new in.swiggy.android.widget.instamart.item.component.reels.a(rVar);
        str.getClass();
        aVar.b = str;
        in.swiggy.android.discovery.b.y(this.D, aVar);
    }

    public final g I0() {
        in.swiggy.android.dls.imageloading.e eVar = (in.swiggy.android.dls.imageloading.e) this.C.b;
        boolean z = this.y.b;
        boolean z2 = this.A.b;
        Integer num = (Integer) this.B.b;
        int iIntValue = num != null ? num.intValue() : 0;
        String strD = this.f74298a.d().d();
        if (strD == null) {
            strD = "";
        }
        return new g(eVar, z, z2, iIntValue, strD, this.f74298a.d().b(), this.f74299c, this.f74300d, new VideoReelItemViewModel$asDataModel$1(0, this, d.class, "onClick", "onClick()V", 0), this.v, this.w, this.x);
    }

    public final in.swiggy.android.dls.imageloading.e K0(String str) {
        if (str == null || StringsKt.T(str)) {
            return null;
        }
        return new in.swiggy.android.dls.imageloading.e(str, (h) this.u.getF87262a(), (in.swiggy.android.dls.imageloading.g) this.t.getF87262a());
    }

    public final String M0() {
        String strD = this.f74298a.d().d();
        if (strD != null) {
            if (StringsKt.T(strD)) {
                strD = null;
            }
            if (strD != null) {
                return strD;
            }
        }
        String strB = this.f74298a.d().b();
        if (strB == null || StringsKt.T(strB)) {
            return null;
        }
        return strB;
    }

    public final boolean P0() {
        in.swiggy.android.tejas.im.reels.models.c cVarD = this.f74298a.d();
        String strB = cVarD.b();
        return (strB == null || StringsKt.T(strB) || Intrinsics.e(cVarD.f(), Boolean.TRUE)) ? false : true;
    }

    public final void R0() {
        ObservableField observableField = this.D;
        in.swiggy.android.widget.instamart.item.component.reels.a aVar = (in.swiggy.android.widget.instamart.item.component.reels.a) observableField.b;
        String str = aVar != null ? aVar.b : null;
        if (str == null) {
            str = "";
        }
        this.M = str;
        this.H = null;
        this.I = false;
        this.J = false;
        this.O = false;
        this.z.f(false);
        r rVar = this.G;
        if (rVar != null) {
            rVar.l(this.E);
        }
        this.G = null;
        in.swiggy.android.widget.instamart.item.component.reels.a aVar2 = (in.swiggy.android.widget.instamart.item.component.reels.a) observableField.b;
        if (aVar2 != null) {
            aVar2.f74027a.v(false);
        }
        in.swiggy.android.widget.instamart.item.component.reels.a aVar3 = (in.swiggy.android.widget.instamart.item.component.reels.a) observableField.b;
        if (aVar3 != null) {
            f fVar = aVar3.f74028c;
            if (fVar != null) {
                fVar.a();
            }
            aVar3.f74028c = null;
        }
        in.swiggy.android.discovery.b.y(observableField, null);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.p
    public final void f3(int i2) {
        boolean z = i2 > 0;
        if (Intrinsics.e(this.K, Boolean.valueOf(z))) {
            return;
        }
        this.K = Boolean.valueOf(z);
        int i3 = this.b;
        if (z) {
            this.f74304h.invoke(Integer.valueOf(i3));
        } else {
            this.f74305i.invoke(Integer.valueOf(i3));
        }
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        this.C.f(K0(this.f74298a.d().e()));
        if (this.F) {
            return;
        }
        String strE = this.f74298a.d().e();
        if (strE == null || StringsKt.T(strE)) {
            this.F = true;
            in.swiggy.android.analytics.newrelic.d.c(this.s.z, "im_reels_carousel_video", this.f74298a.d().b(), null, this.p, "Instamart", this.f74298a.d().d());
        }
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        R0();
        this.z.f(false);
        in.swiggy.android.discovery.b.x(this.y, true);
    }

    @Override // in.swiggy.android.listingkit.interfaces.p
    public final boolean w() {
        return true;
    }
}
