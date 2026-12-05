package in.swiggy.dls.componentkit.reels;

import androidx.databinding.m;
import androidx.databinding.n;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81690a;
    public final /* synthetic */ ReelView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f81691c;

    public /* synthetic */ i(ReelView reelView, e eVar, int i2) {
        this.f81690a = i2;
        this.b = reelView;
        this.f81691c = eVar;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, n nVar) {
        int i3 = this.f81690a;
        e eVar = this.f81691c;
        ReelView reelView = this.b;
        switch (i3) {
            case 0:
                reelView.getBinding().r.setVisibility(eVar.f81683j.b ? 0 : 8);
                break;
            default:
                reelView.getBinding().n.setProgress(eVar.f81684k.b);
                break;
        }
    }
}
