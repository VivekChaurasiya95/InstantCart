package in.swiggy.android.composer.feature.landing.plan.benefittracker;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37938a;
    public final /* synthetic */ androidx.compose.animation.core.b b;

    public /* synthetic */ a(androidx.compose.animation.core.b bVar, int i2) {
        this.f37938a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float fFloatValue;
        int i2 = this.f37938a;
        androidx.compose.animation.core.b bVar = this.b;
        switch (i2) {
            case 0:
                fFloatValue = ((Number) bVar.d()).floatValue();
                break;
            case 1:
                fFloatValue = ((Number) bVar.d()).floatValue();
                break;
            case 2:
                fFloatValue = ((Number) bVar.d()).floatValue();
                break;
            case 3:
                fFloatValue = ((Number) bVar.d()).floatValue();
                break;
            default:
                return bVar;
        }
        return Float.valueOf(fFloatValue);
    }
}
