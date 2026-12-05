package in.swiggy.android.nux.loginsignup.ui.username;

import androidx.databinding.m;
import androidx.databinding.n;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60857a;
    public final /* synthetic */ f b;

    public /* synthetic */ e(f fVar, int i2) {
        this.f60857a = i2;
        this.b = fVar;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, n nVar) {
        int i3 = this.f60857a;
        f fVar = this.b;
        switch (i3) {
            case 0:
                Boolean bool = (Boolean) fVar.H.b;
                fVar.i4(bool != null ? bool.booleanValue() : false);
                break;
            default:
                fVar.p0.f(Boolean.TRUE);
                break;
        }
    }
}
