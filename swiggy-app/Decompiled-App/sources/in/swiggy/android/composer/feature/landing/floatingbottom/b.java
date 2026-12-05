package in.swiggy.android.composer.feature.landing.floatingbottom;

import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import in.swiggy.android.discovery.services.b0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37908a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f37909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f37910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f37911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f37912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f37913g;

    public /* synthetic */ b(String str, String str2, String str3, String str4, String str5, Function0 function0, int i2) {
        this.f37908a = 1;
        this.b = str;
        this.f37909c = str2;
        this.f37910d = str3;
        this.f37911e = str4;
        this.f37912f = str5;
        this.f37913g = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f37908a;
        n nVar = n.b;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    long jC = a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0.b, 14);
                    q qVarE = n2.e(nVar, 1.0f);
                    long j2 = a0.f7009e;
                    u.b(p.c(qVarE, com.moengage.pushbase.a.W(kotlin.collections.a0.j(new a0(a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j2, 14)), new a0(a0.c(0.1f, j2, 14)), new a0(a0.c(0.3f, j2, 14)), new a0(a0.c(0.7f, j2, 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), null, jC, 0L, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, g.d(213020755, new b(this.f37913g, this.b, this.f37909c, this.f37910d, this.f37911e, this.f37912f, 2), i0Var), i0Var, 1573254, 58);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                b0.c(this.b, this.f37909c, this.f37910d, this.f37911e, this.f37912f, this.f37913g, (m) obj, j.t(1));
                break;
            default:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    long jC2 = a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0.b, 14);
                    q qVarN = k.n(n2.e(nVar, 1.0f), 16.0f, 20.0f, 16.0f, 16.0f);
                    Function0 function0 = this.f37913g;
                    boolean zG = i0Var2.g(function0);
                    Object objU = i0Var2.U();
                    if (zG || objU == l.f6605a) {
                        objU = new in.swiggy.android.accounts.components.ui.screen.d(29, function0);
                        i0Var2.t0(objU);
                    }
                    u.b(p.k(qVarN, false, null, null, null, (Function0) objU, 15), null, jC2, 0L, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, g.d(1022431639, new a(this.b, this.f37909c, this.f37910d, this.f37911e, this.f37912f), i0Var2), i0Var2, 1573248, 58);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(Function0 function0, String str, String str2, String str3, String str4, String str5, int i2) {
        this.f37908a = i2;
        this.f37913g = function0;
        this.b = str;
        this.f37909c = str2;
        this.f37910d = str3;
        this.f37911e = str4;
        this.f37912f = str5;
    }
}
