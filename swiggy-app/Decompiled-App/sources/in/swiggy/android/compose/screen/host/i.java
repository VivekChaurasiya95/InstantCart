package in.swiggy.android.compose.screen.host;

import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes5.dex */
public final class i implements androidx.compose.runtime.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35024a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35025c;

    public /* synthetic */ i(int i2, Object obj, Object obj2) {
        this.f35024a = i2;
        this.b = obj;
        this.f35025c = obj2;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() {
        int i2 = this.f35024a;
        Object obj = this.f35025c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                j1 j1Var = (j1) obj2;
                j1Var.j3 = null;
                ((in.swiggy.android.partialcart.z) obj).i();
                if (j1Var.N2) {
                    j1Var.V2 = true;
                    break;
                }
                break;
            case 1:
                ((j1) obj2).p0.removeObserver((in.swiggy.android.commons.utils.m) obj);
                break;
            default:
                ((LifecycleOwner) obj2).getLifecycle().removeObserver((a6) obj);
                break;
        }
    }
}
