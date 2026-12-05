package in.swiggy.android.dagger;

/* JADX INFO: loaded from: classes4.dex */
public final class v5 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40440a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y0 f40441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u5 f40442d;

    public /* synthetic */ v5(w1 w1Var, y0 y0Var, u5 u5Var, int i2) {
        this.f40440a = i2;
        this.b = w1Var;
        this.f40441c = y0Var;
        this.f40442d = u5Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f40440a;
        u5 u5Var = this.f40442d;
        y0 y0Var = this.f40441c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.searchlanding.y yVar = (in.swiggy.android.searchlanding.y) obj;
                yVar.getClass();
                return new w5(w1Var, y0Var, u5Var, yVar);
            case 1:
                in.swiggy.android.searchresults.o0 o0Var = (in.swiggy.android.searchresults.o0) obj;
                o0Var.getClass();
                return new y5(w1Var, y0Var, u5Var, o0Var);
            default:
                in.swiggy.android.searchsuggestion.g0 g0Var = (in.swiggy.android.searchsuggestion.g0) obj;
                g0Var.getClass();
                return new b2(w1Var, y0Var, u5Var, g0Var);
        }
    }
}
