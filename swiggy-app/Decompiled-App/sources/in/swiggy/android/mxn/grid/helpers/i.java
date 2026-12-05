package in.swiggy.android.mxn.grid.helpers;

import androidx.compose.runtime.o;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.x;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.mxn.grid.viewmodels.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements androidx.compose.runtime.b, com.google.android.exoplayer2.extractor.mp4.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f59418a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f59419c;

    public i(com.google.android.exoplayer2.extractor.mp4.b bVar, o0 o0Var) {
        com.bumptech.glide.util.a aVar = bVar.f17379c;
        this.f59419c = aVar;
        aVar.A(12);
        int iT = aVar.t();
        if ("audio/raw".equals(o0Var.f18089l)) {
            int iU = x.u(o0Var.A, o0Var.y);
            if (iT == 0 || iT % iU != 0) {
                StringBuilder sb = new StringBuilder(88);
                sb.append("Audio sample size mismatch. stsd sample size: ");
                sb.append(iU);
                sb.append(", stsz sample size: ");
                sb.append(iT);
                LogInstrumentation.w("AtomParsers", sb.toString());
                iT = iU;
            }
        }
        this.f59418a = iT == 0 ? -1 : iT;
        this.b = aVar.t();
    }

    public static in.swiggy.android.listingkit.interfaces.g p(in.swiggy.android.mvvm.base.a aVar) {
        in.swiggy.android.mvvm.base.a aVar2;
        ArrayList arrayList;
        Object next;
        if (in.swiggy.android.mxn.utils.g.a(aVar)) {
            aVar.getClass();
            Object objFirstOrNull = CollectionsKt.firstOrNull(((u) aVar).I);
            if (objFirstOrNull instanceof in.swiggy.android.listingkit.interfaces.g) {
                return (in.swiggy.android.listingkit.interfaces.g) objFirstOrNull;
            }
        } else if (aVar instanceof g) {
            u uVarX0 = ((in.swiggy.android.clusterwidget.k) ((g) aVar)).X0();
            if (uVarX0 == null || (arrayList = uVarX0.I) == null) {
                aVar2 = null;
            } else {
                Iterator it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof w));
                aVar2 = (in.swiggy.android.mvvm.base.a) next;
            }
            if (aVar2 instanceof in.swiggy.android.listingkit.interfaces.g) {
                return (in.swiggy.android.listingkit.interfaces.g) aVar2;
            }
        } else if (aVar instanceof in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.b) {
            return (in.swiggy.android.listingkit.interfaces.g) aVar;
        }
        return null;
    }

    @Override // androidx.compose.runtime.b
    public void a(int i2, int i3, int i4) {
        int i5 = this.b == 0 ? this.f59418a : 0;
        ((androidx.compose.runtime.b) this.f59419c).a(i2 + i5, i3 + i5, i4);
    }

    @Override // androidx.compose.runtime.b
    public void b(int i2, int i3) {
        ((androidx.compose.runtime.b) this.f59419c).b(i2 + (this.b == 0 ? this.f59418a : 0), i3);
    }

    @Override // androidx.compose.runtime.b
    public void c(Object obj, Function2 function2) {
        ((androidx.compose.runtime.b) this.f59419c).c(obj, function2);
    }

    @Override // androidx.compose.runtime.b
    public void d(int i2, Object obj) {
        ((androidx.compose.runtime.b) this.f59419c).d(i2 + (this.b == 0 ? this.f59418a : 0), obj);
    }

    @Override // androidx.compose.runtime.b
    public Object f() {
        return ((androidx.compose.runtime.b) this.f59419c).f();
    }

    @Override // com.google.android.exoplayer2.extractor.mp4.d
    public int g() {
        int i2 = this.f59418a;
        return i2 == -1 ? ((com.bumptech.glide.util.a) this.f59419c).t() : i2;
    }

    @Override // androidx.compose.runtime.b
    public void h(int i2, Object obj) {
        ((androidx.compose.runtime.b) this.f59419c).h(i2 + (this.b == 0 ? this.f59418a : 0), obj);
    }

    @Override // androidx.compose.runtime.b
    public void i(Object obj) {
        this.b++;
        ((androidx.compose.runtime.b) this.f59419c).i(obj);
    }

    @Override // androidx.compose.runtime.b
    public void j() {
        ((androidx.compose.runtime.b) this.f59419c).j();
    }

    @Override // com.google.android.exoplayer2.extractor.mp4.d
    public int k() {
        return this.f59418a;
    }

    @Override // androidx.compose.runtime.b
    public void l() {
        if (this.b <= 0) {
            o.a("OffsetApplier up called with no corresponding down");
        }
        this.b--;
        ((androidx.compose.runtime.b) this.f59419c).l();
    }

    @Override // com.google.android.exoplayer2.extractor.mp4.d
    public int m() {
        return this.b;
    }

    public int n() {
        return this.b;
    }

    public Function0 o() {
        return (Function0) this.f59419c;
    }

    public int q() {
        return this.f59418a;
    }

    public void r() {
        in.swiggy.android.listingkit.interfaces.g gVarP;
        List list = (List) this.f59419c;
        int i2 = this.f59418a;
        if (i2 == -1 || i2 >= list.size() || (gVarP = p((in.swiggy.android.mvvm.base.a) list.get(this.f59418a))) == null) {
            return;
        }
        gVarP.e(0);
    }

    public i(List list) {
        list.getClass();
        this.f59419c = list;
        this.f59418a = -1;
        this.b = -1;
    }

    public i(androidx.compose.runtime.b bVar, int i2) {
        this.f59419c = bVar;
        this.f59418a = i2;
    }

    public /* synthetic */ i(int i2, int i3, Object obj) {
        this.f59418a = i2;
        this.b = i3;
        this.f59419c = obj;
    }
}
