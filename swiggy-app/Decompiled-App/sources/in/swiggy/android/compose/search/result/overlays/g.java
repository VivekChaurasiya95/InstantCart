package in.swiggy.android.compose.search.result.overlays;

import androidx.compose.ui.graphics.w0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37037a;
    public final /* synthetic */ androidx.compose.animation.core.b b;

    public /* synthetic */ g(androidx.compose.animation.core.b bVar, int i2) {
        this.f37037a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f37037a;
        androidx.compose.animation.core.b bVar = this.b;
        switch (i2) {
            case 0:
                w0 w0Var = (w0) obj;
                w0Var.getClass();
                w0Var.b(((Number) bVar.d()).floatValue());
                return Unit.f87273a;
            case 1:
                w0 w0Var2 = (w0) obj;
                w0Var2.getClass();
                w0Var2.b(((Number) bVar.d()).floatValue());
                float fFloatValue = (((Number) bVar.d()).floatValue() * 0.100000024f) + 0.9f;
                w0Var2.o(fFloatValue);
                w0Var2.t(fFloatValue);
                return Unit.f87273a;
            case 2:
                w0 w0Var3 = (w0) obj;
                w0Var3.getClass();
                w0Var3.b(((Number) bVar.d()).floatValue());
                return Unit.f87273a;
            case 3:
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar.getClass();
                long jC = androidx.compose.ui.graphics.a0.c((((int) (((Number) bVar.d()).floatValue() * 128.0f)) / 255.0f) * 0.5019608f, in.swiggy.android.dls.compose.theme.a.e3, 14);
                androidx.compose.ui.graphics.drawscope.d.A(dVar, new androidx.compose.ui.graphics.t0(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(jC), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jC, 14))), null, dVar.E0(), 80.0f, 0), 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 126);
                return Unit.f87273a;
            case 4:
                w0 w0Var4 = (w0) obj;
                w0Var4.getClass();
                w0Var4.G(((Number) bVar.d()).floatValue());
                return Unit.f87273a;
            case 5:
                androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) obj;
                dVar2.getClass();
                return new androidx.compose.ui.unit.k(((long) dVar2.S(((Number) bVar.d()).floatValue())) & 4294967295L);
            case 6:
                androidx.compose.ui.unit.d dVar3 = (androidx.compose.ui.unit.d) obj;
                dVar3.getClass();
                return new androidx.compose.ui.unit.k(((long) dVar3.S(((Number) bVar.d()).floatValue())) & 4294967295L);
            case 7:
                ((androidx.compose.ui.unit.d) obj).getClass();
                return new androidx.compose.ui.unit.k(((long) kotlin.math.c.b(((Number) bVar.d()).floatValue())) & 4294967295L);
            case 8:
                w0 w0Var5 = (w0) obj;
                w0Var5.getClass();
                w0Var5.G(((Number) bVar.d()).floatValue());
                return Unit.f87273a;
            case 9:
                w0 w0Var6 = (w0) obj;
                w0Var6.getClass();
                w0Var6.G(((Number) bVar.d()).floatValue());
                return Unit.f87273a;
            case 10:
                w0 w0Var7 = (w0) obj;
                w0Var7.getClass();
                w0Var7.o(((Number) bVar.d()).floatValue());
                w0Var7.t(((Number) bVar.d()).floatValue());
                return Unit.f87273a;
            case 11:
                w0 w0Var8 = (w0) obj;
                w0Var8.getClass();
                w0Var8.m(((Number) bVar.d()).floatValue());
                w0Var8.D(com.facebook.appevents.cloudbridge.c.e(0.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                return Unit.f87273a;
            case 12:
                w0 w0Var9 = (w0) obj;
                w0Var9.getClass();
                w0Var9.F(((Number) bVar.d()).floatValue());
                return Unit.f87273a;
            case 13:
                w0 w0Var10 = (w0) obj;
                w0Var10.getClass();
                w0Var10.G(((Number) bVar.d()).floatValue());
                return Unit.f87273a;
            default:
                w0 w0Var11 = (w0) obj;
                w0Var11.getClass();
                w0Var11.m(((Number) bVar.d()).floatValue());
                return Unit.f87273a;
        }
    }
}
