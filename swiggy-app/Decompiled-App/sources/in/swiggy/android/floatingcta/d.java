package in.swiggy.android.floatingcta;

import androidx.databinding.m;
import androidx.databinding.n;
import in.swiggy.android.mvvm.services.k;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q0 f50716a;
    public final q0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f50717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q0 f50718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q0 f50719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q0 f50720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f50721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q0 f50722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q0 f50723i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f50724j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f50725k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f50726l;

    public d(k kVar) {
        kVar.getClass();
        Boolean bool = Boolean.FALSE;
        this.f50716a = kotlinx.coroutines.flow.i.a(bool);
        this.b = kotlinx.coroutines.flow.i.a(bool);
        this.f50717c = kotlinx.coroutines.flow.i.a(bool);
        this.f50718d = kotlinx.coroutines.flow.i.a(0);
        this.f50719e = kotlinx.coroutines.flow.i.a(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        this.f50720f = kotlinx.coroutines.flow.i.a(0);
        this.f50721g = kotlinx.coroutines.flow.i.a(bool);
        this.f50722h = kotlinx.coroutines.flow.i.a(0);
        this.f50723i = kotlinx.coroutines.flow.i.a(Boolean.TRUE);
        this.f50724j = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_88dp);
        this.f50725k = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_98dp);
        this.f50726l = new ArrayList();
    }

    public final void a() {
        ArrayList<Pair> arrayList = this.f50726l;
        for (Pair pair : arrayList) {
            ((n) pair.f87263a).y3((m) pair.b);
        }
        arrayList.clear();
    }

    public final void b(in.swiggy.android.floatingcta.kit.c cVar) {
        int i2;
        cVar.getClass();
        boolean z = cVar.c().b;
        boolean z2 = cVar.g().b;
        int i3 = cVar.h().b;
        if (i3 < 0) {
            i3 = 0;
        }
        float f2 = cVar.e().b;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f2 = 0.0f;
        }
        int i4 = cVar.d().b;
        if (i4 < 0) {
            i4 = 0;
        }
        com.airbnb.lottie.compose.a.B(z, this.b, null);
        com.airbnb.lottie.compose.a.B(z2, this.f50717c, null);
        Integer numValueOf = Integer.valueOf(i3);
        q0 q0Var = this.f50718d;
        q0Var.getClass();
        q0Var.l(null, numValueOf);
        Float fValueOf = Float.valueOf(f2);
        q0 q0Var2 = this.f50719e;
        q0Var2.getClass();
        q0Var2.l(null, fValueOf);
        Integer numValueOf2 = Integer.valueOf(i4);
        q0 q0Var3 = this.f50720f;
        q0Var3.getClass();
        q0Var3.l(null, numValueOf2);
        com.airbnb.lottie.compose.a.B(cVar.f().b, this.f50721g, null);
        if (z && z2) {
            i2 = this.f50725k;
        } else {
            i2 = z ? this.f50724j : 0;
        }
        float f4 = i3 - f2;
        if (f4 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f3 = f4;
        }
        int iB = kotlin.math.c.b(f3) + i2;
        Integer numValueOf3 = Integer.valueOf(iB);
        q0 q0Var4 = this.f50722h;
        q0Var4.getClass();
        q0Var4.l(null, numValueOf3);
        com.airbnb.lottie.compose.a.B(iB > 0 || i4 > 0, this.f50716a, null);
    }

    public final void c(androidx.databinding.c cVar, Function0 function0) {
        c cVar2 = new c(0, function0);
        cVar.z(cVar2);
        this.f50726l.add(new Pair(cVar, cVar2));
    }
}
