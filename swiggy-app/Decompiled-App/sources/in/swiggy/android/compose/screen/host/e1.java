package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class e1 extends androidx.databinding.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34840a;
    public final /* synthetic */ j1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.partialcart.m f34841c;

    public /* synthetic */ e1(j1 j1Var, in.swiggy.android.partialcart.m mVar, int i2) {
        this.f34840a = i2;
        this.b = j1Var;
        this.f34841c = mVar;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, androidx.databinding.n nVar) {
        int i3 = this.f34840a;
        in.swiggy.android.partialcart.m mVar = this.f34841c;
        j1 j1Var = this.b;
        switch (i3) {
            case 0:
                kotlinx.coroutines.flow.q0 q0Var = j1Var.W2;
                b1 b1VarA = b1.a((b1) q0Var.getValue(), mVar.f61693g.f61703f.b, null, false, null, 14);
                q0Var.getClass();
                q0Var.l(null, b1VarA);
                break;
            case 1:
                kotlinx.coroutines.flow.q0 q0Var2 = j1Var.W2;
                b1 b1VarA2 = b1.a((b1) q0Var2.getValue(), false, (String) mVar.f61693g.f61704g.b, false, null, 13);
                q0Var2.getClass();
                q0Var2.l(null, b1VarA2);
                break;
            case 2:
                kotlinx.coroutines.flow.q0 q0Var3 = j1Var.W2;
                b1 b1VarA3 = b1.a((b1) q0Var3.getValue(), false, null, mVar.f61693g.f61705h.b, null, 11);
                q0Var3.getClass();
                q0Var3.l(null, b1VarA3);
                break;
            default:
                kotlinx.coroutines.flow.q0 q0Var4 = j1Var.W2;
                b1 b1VarA4 = b1.a((b1) q0Var4.getValue(), false, null, false, (String) mVar.f61693g.f61706i.b, 7);
                q0Var4.getClass();
                q0Var4.l(null, b1VarA4);
                break;
        }
    }
}
