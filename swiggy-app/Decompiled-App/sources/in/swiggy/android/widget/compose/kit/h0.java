package in.swiggy.android.widget.compose.kit;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.flow.p0 f69889a;
    public final v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c1 f69890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f69891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f69892e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set f69893f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v0 f69894g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f69895h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f69896i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f69897j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function1 f69898k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function1 f69899l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f69900m;
    public final Object n;
    public final AtomicBoolean o;
    public final Function1 p;
    public final Function0 q;
    public final Function0 r;
    public final Function1 s;
    public final f0 t;
    public final g0 u;
    public final g0 v;
    public final g0 w;

    public h0(kotlinx.coroutines.flow.p0 p0Var, Function1 function1, Function0 function0, v vVar, c1 c1Var, String str, boolean z, Set set, v0 v0Var, String str2, String str3, List list, Function0 function2, Function1 function3, Function1 function4, Function1 function5, int i2) {
        int i3 = 23;
        Function1 gVar = (i2 & 2) != 0 ? new in.swiggy.android.viewmodels.g(i3) : function1;
        Function0 a0Var = (i2 & 4) != 0 ? new in.swiggy.android.track.v4.service.a0(i3) : function0;
        v vVar2 = (i2 & 8) != 0 ? new v(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7) : vVar;
        c1 c1Var2 = (i2 & 16) != 0 ? null : c1Var;
        String str4 = (i2 & 32) != 0 ? null : str;
        boolean z2 = (i2 & 64) != 0 ? false : z;
        Set set2 = (i2 & 128) != 0 ? EmptySet.f87282a : set;
        v0 v0Var2 = (i2 & 256) != 0 ? null : v0Var;
        String strL = (i2 & 512) != 0 ? ((c2) p0Var.getValue()).l() : str2;
        String strK = (i2 & 1024) != 0 ? ((c2) p0Var.getValue()).k() : str3;
        List listC = (i2 & Barcode.FORMAT_PDF417) != 0 ? kotlin.collections.z.c(new b0(strK, 6, (Set) null)) : list;
        int i4 = 24;
        Function0 a0Var2 = (i2 & 4096) != 0 ? new in.swiggy.android.track.v4.service.a0(i4) : function2;
        Function1 gVar2 = (i2 & 8192) != 0 ? new in.swiggy.android.viewmodels.g(i4) : function3;
        Function1 gVar3 = (i2 & 16384) != 0 ? new in.swiggy.android.viewmodels.g(25) : function4;
        Function1 function6 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : function5;
        p0Var.getClass();
        gVar.getClass();
        a0Var.getClass();
        vVar2.getClass();
        set2.getClass();
        strL.getClass();
        strK.getClass();
        listC.getClass();
        a0Var2.getClass();
        gVar2.getClass();
        gVar3.getClass();
        this.f69889a = p0Var;
        this.b = vVar2;
        this.f69890c = c1Var2;
        this.f69891d = str4;
        this.f69892e = z2;
        this.f69893f = set2;
        this.f69894g = v0Var2;
        this.f69895h = strL;
        this.f69896i = strK;
        this.f69897j = listC;
        this.f69898k = gVar2;
        this.f69899l = gVar3;
        this.f69900m = ((c2) p0Var.getValue()).k();
        this.n = ((c2) p0Var.getValue()).i();
        this.o = new AtomicBoolean(false);
        this.p = gVar;
        this.q = a0Var;
        this.r = a0Var2;
        this.s = function6;
        this.t = new f0(this, 0);
        this.u = new g0(this, 0);
        g0 g0Var = new g0(this, 1);
        this.v = g0Var;
        this.w = g0Var;
    }

    public final kotlinx.coroutines.flow.p0 a() {
        return this.f69889a;
    }

    public final g0 b() {
        return this.v;
    }

    public final String c() {
        return this.f69895h;
    }

    public final c1 d() {
        return this.f69890c;
    }

    public final boolean e() {
        return this.f69892e;
    }

    public final void f(c2 c2Var) {
        Function1 function1;
        c2Var.getClass();
        if (this.o.get() || !Intrinsics.e(c2Var.k(), this.f69896i) || (function1 = this.s) == null) {
            return;
        }
        function1.invoke(c2Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h0(kotlinx.coroutines.flow.p0 p0Var, Function1 function1, Function0 function0, Function0 function2) {
        this(p0Var, function1, function0, null, null, null, false, null, null, null, null, null, function2, null, null, null, 61432);
        p0Var.getClass();
    }
}
