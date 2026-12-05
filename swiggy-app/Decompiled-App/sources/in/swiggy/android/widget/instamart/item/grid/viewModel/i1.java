package in.swiggy.android.widget.instamart.item.grid.viewModel;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i1 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74222a;
    public final /* synthetic */ k1 b;

    public /* synthetic */ i1(k1 k1Var, int i2) {
        this.f74222a = i2;
        this.b = k1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f74222a;
        k1 k1Var = this.b;
        switch (i2) {
            case 0:
                return Integer.valueOf(k1Var.v2());
            default:
                return k1Var.A1;
        }
    }
}
