package in.swiggy.android.mvvm.bindingadapters;

import androidx.databinding.i;
import in.swiggy.dls.componentkit.ratingbar.SwiggyRatingBar;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements in.swiggy.dls.componentkit.ratingbar.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57530a;
    public final /* synthetic */ i b;

    public /* synthetic */ e(i iVar, int i2) {
        this.f57530a = i2;
        this.b = iVar;
    }

    @Override // in.swiggy.dls.componentkit.ratingbar.b
    public final void a(in.swiggy.dls.componentkit.ratingbar.d dVar, float f2, boolean z) {
        int i2 = this.f57530a;
        i iVar = this.b;
        switch (i2) {
            case 0:
                iVar.b();
                break;
            default:
                int i3 = SwiggyRatingBar.M;
                iVar.b();
                break;
        }
    }
}
