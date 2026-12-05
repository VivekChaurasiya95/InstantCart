package in.swiggy.android.dagger;

import in.swiggy.android.dish.pdp.fragment.MenuComboPdpFragment;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class b4 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39362a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j1 f39363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u2 f39364d;

    public /* synthetic */ b4(w1 w1Var, j1 j1Var, u2 u2Var, int i2) {
        this.f39362a = i2;
        this.b = w1Var;
        this.f39363c = j1Var;
        this.f39364d = u2Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        switch (this.f39362a) {
            case 0:
                ((TooltipHighlightFragment) obj).getClass();
                return new s(this.b, this.f39363c, this.f39364d);
            default:
                ((MenuComboPdpFragment) obj).getClass();
                return new f0(this.b, this.f39363c, this.f39364d);
        }
    }
}
