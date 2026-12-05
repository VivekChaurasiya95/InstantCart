package in.swiggy.android.mndutils.litemode;

import android.animation.ValueAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57165a;
    public final /* synthetic */ ValueAnimator b;

    public /* synthetic */ d(ValueAnimator valueAnimator, int i2) {
        this.f57165a = i2;
        this.b = valueAnimator;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f57165a;
        ValueAnimator valueAnimator = this.b;
        switch (i2) {
            case 0:
                valueAnimator.cancel();
                break;
            default:
                valueAnimator.cancel();
                break;
        }
        return Unit.f87273a;
    }
}
