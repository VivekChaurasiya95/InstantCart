package in.swiggy.android.feature.rating.sampling.ui;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.swiggy.android.commonapp.databinding.b6;
import in.swiggy.android.commonapp.databinding.g6;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.feature.rating.ui.RatingBottomSheetDialogFragment;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49934a;
    public final /* synthetic */ BottomSheetBehavior b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BaseBottomSheetDialogFragment f49935c;

    public /* synthetic */ d(BottomSheetBehavior bottomSheetBehavior, BaseBottomSheetDialogFragment baseBottomSheetDialogFragment, int i2) {
        this.f49934a = i2;
        this.b = bottomSheetBehavior;
        this.f49935c = baseBottomSheetDialogFragment;
    }

    @Override // com.google.android.material.bottomsheet.b
    public final void onSlide(View view, float f2) {
        int i2 = this.f49934a;
    }

    @Override // com.google.android.material.bottomsheet.b
    public final void onStateChanged(View view, int i2) {
        int i3 = this.f49934a;
        BottomSheetBehavior bottomSheetBehavior = this.b;
        BaseBottomSheetDialogFragment baseBottomSheetDialogFragment = this.f49935c;
        switch (i3) {
            case 0:
                RatingSampleHalfCardFragment ratingSampleHalfCardFragment = (RatingSampleHalfCardFragment) baseBottomSheetDialogFragment;
                if (i2 == 3) {
                    bottomSheetBehavior.E = false;
                    int i4 = RatingSampleHalfCardFragment.g2;
                    ((g6) ratingSampleHalfCardFragment.D1()).B.C0();
                    ((g6) ratingSampleHalfCardFragment.D1()).B.u0(0);
                }
                break;
            default:
                RatingBottomSheetDialogFragment ratingBottomSheetDialogFragment = (RatingBottomSheetDialogFragment) baseBottomSheetDialogFragment;
                if (i2 == 3) {
                    bottomSheetBehavior.E = false;
                    int i5 = RatingBottomSheetDialogFragment.a2;
                    ((b6) ratingBottomSheetDialogFragment.D1()).C.C0();
                    ((b6) ratingBottomSheetDialogFragment.D1()).C.u0(0);
                }
                break;
        }
    }

    private final void a(View view, float f2) {
    }

    private final void b(View view, float f2) {
    }
}
