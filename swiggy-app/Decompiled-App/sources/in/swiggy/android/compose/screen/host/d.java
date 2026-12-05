package in.swiggy.android.compose.screen.host;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34780a;
    public final /* synthetic */ com.airbnb.lottie.compose.f b;

    public /* synthetic */ d(com.airbnb.lottie.compose.f fVar, int i2) {
        this.f34780a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float fFloatValue;
        int i2 = this.f34780a;
        com.airbnb.lottie.compose.f fVar = this.b;
        switch (i2) {
            case 0:
                fFloatValue = ((Number) fVar.getValue()).floatValue();
                break;
            case 1:
                fFloatValue = ((Number) fVar.getValue()).floatValue();
                break;
            case 2:
                fFloatValue = ((Number) fVar.getValue()).floatValue();
                break;
            case 3:
                fFloatValue = fVar.i();
                break;
            case 4:
                fFloatValue = ((Number) fVar.getValue()).floatValue();
                break;
            default:
                fFloatValue = fVar.i();
                break;
        }
        return Float.valueOf(fFloatValue);
    }
}
