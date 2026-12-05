package in.swiggy.android.feature.print.viewmodels;

import androidx.compose.ui.graphics.i0;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.commonsui.ui.binding.d {
    public final Lazy A;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.feature.print.model.a f49785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.constraintlayout.core.motion.utils.f f49786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f49787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f49788g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.feature.print.c f49789h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.feature.print.b f49790i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f49791j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f49792k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f49793l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f49794m;
    public boolean n;
    public boolean o;
    public final ObservableField p;
    public final ObservableInt q;
    public final ObservableInt r;
    public final ObservableArrayList s;
    public final ObservableField t;
    public final ObservableBoolean u;
    public final ObservableField v;
    public final ObservableBoolean w;
    public q x;
    public final Lazy y;
    public final Lazy z;

    public d(in.swiggy.android.feature.print.model.a aVar, androidx.constraintlayout.core.motion.utils.f fVar, in.swiggy.android.mvvm.services.k kVar, int i2) {
        aVar.getClass();
        kVar.getClass();
        this.f49785d = aVar;
        this.f49786e = fVar;
        this.f49787f = kVar;
        this.f49788g = i2;
        this.f49792k = aVar.b;
        this.f49793l = aVar.f49729a;
        this.f49794m = aVar.f49731d;
        this.n = true;
        this.p = new ObservableField();
        this.q = new ObservableInt(0);
        this.r = new ObservableInt(0);
        this.s = new ObservableArrayList();
        this.t = new ObservableField(0);
        this.u = new ObservableBoolean();
        this.v = new ObservableField(0);
        this.w = new ObservableBoolean();
        this.y = LazyKt.lazy(new a(this, 0));
        this.z = LazyKt.lazy(new in.swiggy.android.feature.collection.compose.a(28));
        this.A = LazyKt.lazy(new a(this, 1));
    }

    public final void R3(boolean z) {
        this.o = z;
        kotlinx.coroutines.flow.c0 c0Var = (kotlinx.coroutines.flow.c0) this.z.getF87262a();
        in.swiggy.android.feature.print.model.l lVar = new in.swiggy.android.feature.print.model.l(this.o, new a(this, 2), i0.b(this.f49787f.t(in.swiggy.android.dls.f.colorPrimary, in.swiggy.android.apputils.c.e(6, null, BusinessLine.Instamart))), 44);
        q0 q0Var = (q0) c0Var;
        q0Var.getClass();
        q0Var.l(null, lVar);
        in.swiggy.android.feature.print.model.a aVar = this.f49785d;
        if ((aVar.f49730c instanceof l) && !this.n) {
            in.swiggy.android.feature.print.model.f fVar = new in.swiggy.android.feature.print.model.f(z);
            q qVar = this.x;
            if (qVar != null) {
                qVar.x1(aVar.f49732e.a(), fVar);
            }
            S3(fVar);
        }
        this.n = false;
    }

    public final void S3(in.swiggy.android.feature.print.model.i iVar) {
        String strE;
        String strC;
        String strValueOf;
        in.swiggy.android.feature.print.b bVar = this.f49790i;
        if (bVar == null) {
            Intrinsics.l("printActionsImpl");
            throw null;
        }
        EventType eventType = EventType.CLICK;
        int i2 = this.f49788g + 1;
        in.swiggy.android.feature.print.c cVar = this.f49789h;
        if (cVar == null) {
            Intrinsics.l("previewAndControllerDataManager");
            throw null;
        }
        in.swiggy.android.tejas.print.data.o oVar = this.f49785d.f49732e;
        cVar.d(oVar.a(), iVar);
        in.swiggy.android.feature.print.c cVar2 = this.f49789h;
        if (cVar2 == null) {
            Intrinsics.l("previewAndControllerDataManager");
            throw null;
        }
        in.swiggy.android.tejas.feature.print.a aVar = (in.swiggy.android.tejas.feature.print.a) cVar2.f49719f.get(oVar.a());
        in.swiggy.android.tejas.feature.print.c cVarA = aVar != null ? aVar.a() : null;
        Pair pair = new Pair("docID", oVar.a());
        String str = "";
        if (cVarA == null || (strE = cVarA.e()) == null) {
            strE = "";
        }
        Pair pair2 = new Pair("printType", strE);
        if (cVarA == null || (strC = cVarA.c()) == null) {
            strC = "";
        }
        Pair pair3 = new Pair("orientation", strC);
        if (cVarA != null && (strValueOf = String.valueOf(cVarA.b())) != null) {
            str = strValueOf;
        }
        bVar.c(eventType, "store-menu-print-customize-instamart", "click-configuration", i2, p0.g(pair, pair2, pair3, new Pair("totalCopies", str), new Pair("printBothSides", String.valueOf(cVarA != null ? cVarA.d() : false))));
    }
}
