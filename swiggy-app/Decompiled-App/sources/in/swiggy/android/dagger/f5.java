package in.swiggy.android.dagger;

import in.swiggy.android.dish.pdp.fragment.MenuComboPdpFragment;
import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;
import in.swiggy.android.menupage.subpages.outletselector.fragment.MenuOutletSelectorFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class f5 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39598a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j1 f39599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x2 f39600d;

    public /* synthetic */ f5(w1 w1Var, j1 j1Var, x2 x2Var, int i2) {
        this.f39598a = i2;
        this.b = w1Var;
        this.f39599c = j1Var;
        this.f39600d = x2Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39598a;
        x2 x2Var = this.f39600d;
        j1 j1Var = this.f39599c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                ((MenuComboPdpFragment) obj).getClass();
                return new c5(w1Var, j1Var, x2Var);
            case 1:
                MenuOutletSelectorFragment menuOutletSelectorFragment = (MenuOutletSelectorFragment) obj;
                menuOutletSelectorFragment.getClass();
                return new w(w1Var, j1Var, x2Var, menuOutletSelectorFragment);
            default:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragment = (VoiceSearchHalfCardFragment) obj;
                voiceSearchHalfCardFragment.getClass();
                return new c5(w1Var, j1Var, x2Var, voiceSearchHalfCardFragment);
        }
    }
}
