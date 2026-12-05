package in.swiggy.android.compose.screen.host;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class p5 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35360a;
    public final /* synthetic */ com.airbnb.lottie.compose.f b;

    public /* synthetic */ p5(com.airbnb.lottie.compose.f fVar, int i2) {
        this.f35360a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float fFloatValue;
        int i2 = this.f35360a;
        com.airbnb.lottie.compose.f fVar = this.b;
        switch (i2) {
            case 0:
                fFloatValue = ((Number) fVar.getValue()).floatValue();
                break;
            default:
                fFloatValue = ((Number) fVar.getValue()).floatValue();
                break;
        }
        return Float.valueOf(fFloatValue);
    }
}
