package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.gestures.v0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3461a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$FloatRef f3462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f3463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f3464e;

    public /* synthetic */ g(float f2, Ref$FloatRef ref$FloatRef, v0 v0Var, Function1 function1, int i2) {
        this.f3461a = i2;
        this.b = f2;
        this.f3462c = ref$FloatRef;
        this.f3463d = v0Var;
        this.f3464e = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fA;
        int i2 = this.f3461a;
        Function1 function1 = this.f3464e;
        v0 v0Var = this.f3463d;
        Ref$FloatRef ref$FloatRef = this.f3462c;
        float f2 = this.b;
        androidx.compose.animation.core.h hVar = (androidx.compose.animation.core.h) obj;
        switch (i2) {
            case 0:
                float fAbs = Math.abs(((Number) ((w2) hVar.f2547e).getValue()).floatValue());
                float fAbs2 = Math.abs(f2);
                h1 h1Var = hVar.f2547e;
                if (fAbs >= fAbs2) {
                    float fD = h.d(((Number) ((w2) h1Var).getValue()).floatValue(), f2);
                    h.c(hVar, v0Var, function1, fD - ref$FloatRef.f87426a);
                    hVar.a();
                    ref$FloatRef.f87426a = fD;
                } else {
                    w2 w2Var = (w2) h1Var;
                    h.c(hVar, v0Var, function1, ((Number) w2Var.getValue()).floatValue() - ref$FloatRef.f87426a);
                    ref$FloatRef.f87426a = ((Number) w2Var.getValue()).floatValue();
                }
                break;
            default:
                float fD2 = h.d(((Number) ((w2) hVar.f2547e).getValue()).floatValue(), f2);
                float f3 = fD2 - ref$FloatRef.f87426a;
                try {
                    fA = v0Var.a(f3);
                } catch (CancellationException unused) {
                    hVar.a();
                    fA = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                function1.invoke(Float.valueOf(fA));
                if (Math.abs(f3 - fA) > 0.5f || fD2 != ((Number) ((w2) hVar.f2547e).getValue()).floatValue()) {
                    hVar.a();
                }
                ref$FloatRef.f87426a += fA;
                break;
        }
        return Unit.f87273a;
    }
}
