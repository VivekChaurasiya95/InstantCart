package in.swiggy.android.track.v4.service;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: loaded from: classes7.dex */
public final class c0 extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f67139a;
    public final /* synthetic */ d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f67140c;

    public c0(BottomSheetBehavior bottomSheetBehavior, d0 d0Var, int i2) {
        this.f67139a = bottomSheetBehavior;
        this.b = d0Var;
        this.f67140c = i2;
    }

    @Override // com.google.android.material.bottomsheet.b
    public final void onSlide(View view, float f2) {
    }

    @Override // com.google.android.material.bottomsheet.b
    public final void onStateChanged(View view, int i2) {
        if (i2 == 1 || i2 == 2) {
            return;
        }
        BottomSheetBehavior bottomSheetBehavior = this.f67139a;
        if (i2 != 3) {
            bottomSheetBehavior.P.remove(this);
        } else {
            bottomSheetBehavior.P.remove(this);
            this.b.d().N.y0(this.f67140c);
        }
    }
}
