package in.swiggy.android.accounts.components.ui.screen;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29498a = 1;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f29499c;

    public /* synthetic */ b(float f2, int i2, int i3) {
        this.b = f2;
        this.f29499c = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f29498a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                v.e(this.b, this.f29499c, androidx.compose.runtime.j.t(1), mVar);
                break;
            default:
                in.swiggy.android.composer.feature.settings.ui.f.f(this.b, androidx.compose.runtime.j.t(1), this.f29499c, mVar);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(int i2, float f2, int i3) {
        this.f29499c = i2;
        this.b = f2;
    }
}
