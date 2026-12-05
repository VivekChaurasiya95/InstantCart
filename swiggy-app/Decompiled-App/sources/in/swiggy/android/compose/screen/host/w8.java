package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class w8 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35836a;
    public final /* synthetic */ androidx.compose.animation.core.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f35837c;

    public /* synthetic */ w8(androidx.compose.animation.core.b bVar, androidx.compose.animation.core.b bVar2, int i2) {
        this.f35836a = i2;
        this.b = bVar;
        this.f35837c = bVar2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f35836a;
        androidx.compose.animation.core.b bVar = this.f35837c;
        androidx.compose.animation.core.b bVar2 = this.b;
        switch (i2) {
            case 0:
                ((androidx.compose.ui.unit.d) obj).getClass();
                return new androidx.compose.ui.unit.k((((long) kotlin.math.c.b(((Number) bVar.d()).floatValue())) & 4294967295L) | (((long) kotlin.math.c.b(((Number) bVar2.d()).floatValue())) << 32));
            case 1:
                androidx.compose.ui.graphics.w0 w0Var = (androidx.compose.ui.graphics.w0) obj;
                w0Var.getClass();
                w0Var.F(((Number) bVar2.d()).floatValue());
                w0Var.G(((Number) bVar.d()).floatValue());
                return Unit.f87273a;
            default:
                androidx.compose.ui.graphics.w0 w0Var2 = (androidx.compose.ui.graphics.w0) obj;
                w0Var2.getClass();
                w0Var2.o(((Number) bVar2.d()).floatValue());
                w0Var2.t(((Number) bVar.d()).floatValue());
                w0Var2.D(com.facebook.appevents.cloudbridge.c.e(1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                return Unit.f87273a;
        }
    }
}
