package in.swiggy.android.compose.search.result.overlays;

import androidx.compose.ui.graphics.w0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37058a;
    public final /* synthetic */ androidx.compose.animation.core.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f37059c;

    public /* synthetic */ i0(androidx.compose.animation.core.b bVar, androidx.compose.animation.core.b bVar2, int i2) {
        this.f37058a = i2;
        this.b = bVar;
        this.f37059c = bVar2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f37058a;
        androidx.compose.animation.core.b bVar = this.f37059c;
        androidx.compose.animation.core.b bVar2 = this.b;
        w0 w0Var = (w0) obj;
        w0Var.getClass();
        switch (i2) {
            case 0:
                w0Var.b(((Number) bVar2.d()).floatValue());
                w0Var.G(((Number) bVar.d()).floatValue());
                break;
            case 1:
                w0Var.G(((Number) bVar.d()).floatValue() + ((Float.intBitsToFloat((int) (w0Var.r & 4294967295L)) / 2.0f) * (1.0f - ((Number) bVar2.d()).floatValue())));
                w0Var.b(((Number) bVar2.d()).floatValue());
                break;
            case 2:
                w0Var.o(((Number) bVar2.d()).floatValue());
                w0Var.t(((Number) bVar2.d()).floatValue());
                w0Var.m(((Number) bVar.d()).floatValue());
                break;
            default:
                w0Var.b(((Number) bVar2.d()).floatValue());
                w0Var.o(((Number) bVar.d()).floatValue());
                w0Var.D(com.facebook.appevents.cloudbridge.c.e(1.0f, 0.5f));
                break;
        }
        return Unit.f87273a;
    }
}
