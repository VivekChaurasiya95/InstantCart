package in.swiggy.android.compose.search.navigation;

import in.swiggy.android.feature.voiceSearch.VoiceSearchHalfCardFragment;

/* JADX INFO: loaded from: classes5.dex */
public final class z implements androidx.compose.runtime.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36438a;
    public final /* synthetic */ c0 b;

    public /* synthetic */ z(c0 c0Var, int i2) {
        this.f36438a = i2;
        this.b = c0Var;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() {
        int i2 = this.f36438a;
        c0 c0Var = this.b;
        switch (i2) {
            case 0:
                VoiceSearchHalfCardFragment voiceSearchHalfCardFragmentA = ((in.swiggy.android.commonapp.search.compose.voice.b) c0Var.f36350k).a();
                if (voiceSearchHalfCardFragmentA != null) {
                    voiceSearchHalfCardFragmentA.dismissAllowingStateLoss();
                }
                break;
            case 1:
                c0Var.f36352m.close();
                break;
            default:
                ((in.swiggy.android.commonapp.search.compose.result.actions.e) c0Var.n).close();
                break;
        }
    }
}
