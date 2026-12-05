package in.swiggy.android.dls.compose.filterchip.dropdown;

import androidx.compose.animation.c0;
import androidx.compose.animation.core.n0;
import androidx.compose.animation.f0;
import androidx.compose.animation.g0;
import androidx.compose.runtime.i0;
import in.swiggy.android.dls.compose.filterchip.FilterChipShape;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n0 f44241a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f44242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f44243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a f44244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FilterChipShape f44245f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f44246g;

    public m(n0 n0Var, boolean z, Function1 function1, h hVar, in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar, FilterChipShape filterChipShape, Function0 function0) {
        this.f44241a = n0Var;
        this.b = z;
        this.f44242c = function1;
        this.f44243d = hVar;
        this.f44244e = aVar;
        this.f44245f = filterChipShape;
        this.f44246g = function0;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    /* JADX WARN: Code duplicated, block: B:11:0x0049  */
    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:15:0x006f  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        f0 f0VarE;
        g0 g0VarF;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            i0 i0Var = (i0) mVar;
            if (i0Var.I()) {
                i0Var.c0();
            } else {
                z = this.b;
                if (z) {
                    long jE = com.facebook.appevents.cloudbridge.c.e(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    in.swiggy.android.compose.search.result.overlays.i iVar = n.f44247a;
                    f0VarE = c0.g(androidx.compose.animation.core.c.i(200, 0, iVar, 2), 0.5f, jE).a(c0.e(androidx.compose.animation.core.c.i(200, 0, iVar, 2), 2));
                } else {
                    f0VarE = c0.e(androidx.compose.animation.core.c.i(0, 0, null, 6), 2);
                }
                if (z) {
                    long jE2 = com.facebook.appevents.cloudbridge.c.e(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    in.swiggy.android.compose.search.result.overlays.j jVar = n.b;
                    g0VarF = c0.i(0.5f, jE2, androidx.compose.animation.core.c.i(200, 0, jVar, 2)).a(c0.f(androidx.compose.animation.core.c.i(200, 0, jVar, 2), 2));
                } else {
                    g0VarF = c0.f(androidx.compose.animation.core.c.i(0, 0, null, 6), 2);
                }
                g0 g0Var = g0VarF;
                androidx.compose.animation.o.b(this.f44241a, null, f0VarE, g0Var, null, androidx.compose.runtime.internal.g.d(499196663, new l(this.f44242c, this.f44243d, this.f44244e, this.b, this.f44245f, this.f44246g), mVar), mVar, 196608, 18);
            }
        } else {
            z = this.b;
            if (z) {
                long jE3 = com.facebook.appevents.cloudbridge.c.e(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                in.swiggy.android.compose.search.result.overlays.i iVar2 = n.f44247a;
                f0VarE = c0.g(androidx.compose.animation.core.c.i(200, 0, iVar2, 2), 0.5f, jE3).a(c0.e(androidx.compose.animation.core.c.i(200, 0, iVar2, 2), 2));
            } else {
                f0VarE = c0.e(androidx.compose.animation.core.c.i(0, 0, null, 6), 2);
            }
            if (z) {
                long jE4 = com.facebook.appevents.cloudbridge.c.e(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                in.swiggy.android.compose.search.result.overlays.j jVar2 = n.b;
                g0VarF = c0.i(0.5f, jE4, androidx.compose.animation.core.c.i(200, 0, jVar2, 2)).a(c0.f(androidx.compose.animation.core.c.i(200, 0, jVar2, 2), 2));
            } else {
                g0VarF = c0.f(androidx.compose.animation.core.c.i(0, 0, null, 6), 2);
            }
            g0 g0Var2 = g0VarF;
            androidx.compose.animation.o.b(this.f44241a, null, f0VarE, g0Var2, null, androidx.compose.runtime.internal.g.d(499196663, new l(this.f44242c, this.f44243d, this.f44244e, this.b, this.f44245f, this.f44246g), mVar), mVar, 196608, 18);
        }
        return Unit.f87273a;
    }
}
