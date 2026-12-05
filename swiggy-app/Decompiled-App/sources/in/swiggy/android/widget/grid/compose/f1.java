package in.swiggy.android.widget.grid.compose;

import androidx.compose.runtime.y2;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f1 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71572a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f71573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y2 f71574d;

    public /* synthetic */ f1(boolean z, int i2, y2 y2Var, int i3) {
        this.f71572a = i3;
        this.b = z;
        this.f71573c = i2;
        this.f71574d = y2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f71572a;
        y2 y2Var = this.f71574d;
        int i3 = this.f71573c;
        boolean z = this.b;
        switch (i2) {
            case 0:
                return Integer.valueOf(z ? h1.c(((Number) y2Var.getValue()).intValue(), i3) : kotlin.ranges.r.d(((Number) y2Var.getValue()).intValue(), 0, i3 - 1));
            default:
                return Integer.valueOf(z ? ((Number) y2Var.getValue()).intValue() % i3 : kotlin.ranges.r.d(((Number) y2Var.getValue()).intValue(), 0, i3 - 1));
        }
    }
}
