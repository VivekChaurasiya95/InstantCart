package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3470a;
    public final /* synthetic */ Ref$FloatRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v0 f3471c;

    public /* synthetic */ u0(Ref$FloatRef ref$FloatRef, v0 v0Var, int i2) {
        this.f3470a = i2;
        this.b = ref$FloatRef;
        this.f3471c = v0Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f3470a;
        v0 v0Var = this.f3471c;
        Ref$FloatRef ref$FloatRef = this.b;
        float fFloatValue = ((Float) obj).floatValue();
        ((Float) obj2).getClass();
        switch (i2) {
            case 0:
                float f2 = ref$FloatRef.f87426a;
                ref$FloatRef.f87426a = v0Var.a(fFloatValue - f2) + f2;
                break;
            default:
                float f3 = ref$FloatRef.f87426a;
                ref$FloatRef.f87426a = v0Var.a(fFloatValue - f3) + f3;
                break;
        }
        return Unit.f87273a;
    }
}
