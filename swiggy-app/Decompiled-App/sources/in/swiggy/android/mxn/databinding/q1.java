package in.swiggy.android.mxn.databinding;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class q1 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58427a;
    public in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.k b;

    public /* synthetic */ q1(int i2) {
        this.f58427a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f58427a) {
            case 0:
                this.b.V0();
                break;
            case 1:
                this.b.V0();
                break;
            default:
                this.b.onClick();
                break;
        }
        return null;
    }
}
