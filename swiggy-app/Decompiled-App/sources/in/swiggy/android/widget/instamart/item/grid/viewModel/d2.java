package in.swiggy.android.widget.instamart.item.grid.viewModel;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d2 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74189a;
    public final /* synthetic */ h2 b;

    public /* synthetic */ d2(h2 h2Var, int i2) {
        this.f74189a = i2;
        this.b = h2Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        in.swiggy.dls.im.componentkit.items.u0 u0Var;
        int i2 = this.f74189a;
        h2 h2Var = this.b;
        switch (i2) {
            case 0:
                in.swiggy.dls.im.componentkit.items.z0 z0Var = (in.swiggy.dls.im.componentkit.items.z0) h2Var.k2.b;
                if (z0Var != null && (u0Var = z0Var.f84210h) != null) {
                    z = u0Var.f84166a;
                }
                return Boolean.valueOf(z);
            default:
                return (in.swiggy.android.widget.instamart.item.kit.helpers.l) h2Var.i2.B.get();
        }
    }
}
