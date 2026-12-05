package in.swiggy.android.instamart.crosssell.core;

import androidx.camera.core.imagecapture.k;
import in.swiggy.android.imCart.y;
import in.swiggy.android.widget.im.cross.sell.compose.factory.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f53510a;
    public final y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f53511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f53512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.im.cross.sell.compose.factory.b f53513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.im.cross.sell.compose.factory.g f53514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m f53515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e0 f53516h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d0 f53517i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public kotlinx.coroutines.d0 f53518j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f53519k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public u1 f53520l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public u1 f53521m;
    public u1 n;
    public String o;
    public in.swiggy.android.widget.instamart.item.kit.interfaces.c p;

    public g(k kVar, y yVar, in.swiggy.android.instamart.repository.k kVar2, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.widget.im.cross.sell.compose.factory.b bVar2, in.swiggy.android.widget.im.cross.sell.compose.factory.g gVar, m mVar) {
        yVar.getClass();
        kVar2.getClass();
        bVar.getClass();
        bVar2.getClass();
        gVar.getClass();
        mVar.getClass();
        this.f53510a = kVar;
        this.b = yVar;
        this.f53511c = kVar2;
        this.f53512d = bVar;
        this.f53513e = bVar2;
        this.f53514f = gVar;
        this.f53515g = mVar;
        this.f53516h = gVar.f73488c;
        this.f53517i = gVar.f73492g;
    }

    public final void a() {
        in.swiggy.android.widget.im.cross.sell.compose.factory.f fVar;
        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar = this.p;
        if (cVar != null) {
            cVar.a();
        }
        this.p = null;
        String str = this.o;
        if (str == null) {
            return;
        }
        this.o = null;
        in.swiggy.android.widget.im.cross.sell.compose.factory.g gVar = this.f53514f;
        gVar.getClass();
        if (Intrinsics.e(gVar.f73487a != null ? "im_cross_sell_transient" : null, str) && (fVar = gVar.f73487a) != null && "im_cross_sell_transient".equals(str)) {
            fVar.b.v.invoke();
            gVar.f73487a = null;
            gVar.f73491f.a(Unit.f87273a);
        }
    }

    public final void b() {
        e eVar = this.f53519k;
        if (eVar != null) {
            u1 u1Var = eVar.f53506k;
            if (u1Var != null) {
                u1Var.e(null);
            }
            eVar.f53506k = null;
            eVar.f53504i = null;
            in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar = eVar.f53505j;
            if (cVar != null) {
                cVar.a();
            }
            eVar.f53505j = null;
        }
        a();
        in.swiggy.android.widget.im.cross.sell.compose.factory.b bVar = this.f53513e;
        bVar.f73463a.clear();
        bVar.b.clear();
        bVar.f73464c.clear();
    }

    public final void c(Function0 function0) {
        e eVar;
        kotlinx.coroutines.d0 d0Var = this.f53518j;
        if (d0Var == null || (eVar = this.f53519k) == null) {
            return;
        }
        in.swiggy.android.instamart_widgets.di.b.f54525d = this.f53513e.f73466e;
        u1 u1Var = this.f53520l;
        if (u1Var != null) {
            u1Var.e(null);
        }
        u1 u1Var2 = this.f53521m;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        this.f53520l = n.w(d0Var, null, null, new IMCrossSellUseCase$start$2(this, eVar, function0, null), 3);
        this.f53521m = n.w(d0Var, null, null, new IMCrossSellUseCase$start$3(this, eVar, function0, null), 3);
        u1 u1Var3 = this.n;
        if (u1Var3 != null) {
            u1Var3.e(null);
        }
        this.n = n.w(d0Var, null, null, new IMCrossSellUseCase$start$4(eVar, this, null), 3);
    }
}
