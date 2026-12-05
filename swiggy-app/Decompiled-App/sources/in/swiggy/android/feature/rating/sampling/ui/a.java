package in.swiggy.android.feature.rating.sampling.ui;

import android.content.DialogInterface;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.g;
import in.swiggy.android.commonapp.databinding.b6;
import in.swiggy.android.commonapp.databinding.g6;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.feature.rating.ui.RatingBottomSheetDialogFragment;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements DialogInterface.OnShowListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49930a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BaseBottomSheetDialogFragment f49931c;

    public /* synthetic */ a(g gVar, BaseBottomSheetDialogFragment baseBottomSheetDialogFragment, int i2) {
        this.f49930a = i2;
        this.b = gVar;
        this.f49931c = baseBottomSheetDialogFragment;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        int i2 = this.f49930a;
        BaseBottomSheetDialogFragment baseBottomSheetDialogFragment = this.f49931c;
        g gVar = this.b;
        int i3 = 1;
        switch (i2) {
            case 0:
                RatingSampleHalfCardFragment ratingSampleHalfCardFragment = (RatingSampleHalfCardFragment) baseBottomSheetDialogFragment;
                int i4 = RatingSampleHalfCardFragment.g2;
                dialogInterface.getClass();
                g gVar2 = (g) dialogInterface;
                Window window = gVar.getWindow();
                if (window != null) {
                    window.setSoftInputMode(32);
                }
                FrameLayout frameLayout = (FrameLayout) gVar2.findViewById(com.google.android.material.f.design_bottom_sheet);
                if (frameLayout != null) {
                    androidx.databinding.b bVar = ratingSampleHalfCardFragment.f2;
                    try {
                        BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y(frameLayout);
                        ratingSampleHalfCardFragment.c2 = frameLayout;
                        ratingSampleHalfCardFragment.d2 = bottomSheetBehaviorY;
                        ((in.swiggy.android.feature.rating.sampling.viewmodel.c) ratingSampleHalfCardFragment.E1()).q.y3(bVar);
                        ((in.swiggy.android.feature.rating.sampling.viewmodel.c) ratingSampleHalfCardFragment.E1()).q.z(bVar);
                        if (((in.swiggy.android.feature.rating.sampling.viewmodel.c) ratingSampleHalfCardFragment.E1()).q.b) {
                            ratingSampleHalfCardFragment.L1();
                        }
                        float f2 = ratingSampleHalfCardFragment.getResources().getDisplayMetrics().heightPixels;
                        int i5 = (int) (0.7f * f2);
                        frameLayout.setBackgroundResource(in.swiggy.android.commonapp.g.rating_half_card_background);
                        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                        layoutParams.height = i5;
                        frameLayout.setLayoutParams(layoutParams);
                        bottomSheetBehaviorY.E = true;
                        bottomSheetBehaviorY.D = true;
                        bottomSheetBehaviorY.L(4);
                        bottomSheetBehaviorY.I(i5);
                        bottomSheetBehaviorY.s(new d(bottomSheetBehaviorY, ratingSampleHalfCardFragment, 0));
                        ((g6) ratingSampleHalfCardFragment.D1()).B.l(new e(ratingSampleHalfCardFragment, frameLayout, (int) (f2 * 0.9f), bottomSheetBehaviorY));
                    } catch (Exception e2) {
                        w.l("RatingSampleHalfCardFragment", e2);
                        return;
                    }
                    break;
                }
                break;
            default:
                RatingBottomSheetDialogFragment ratingBottomSheetDialogFragment = (RatingBottomSheetDialogFragment) baseBottomSheetDialogFragment;
                int i6 = RatingBottomSheetDialogFragment.a2;
                dialogInterface.getClass();
                g gVar3 = (g) dialogInterface;
                Window window2 = gVar.getWindow();
                if (window2 != null) {
                    window2.setSoftInputMode(32);
                }
                FrameLayout frameLayout2 = (FrameLayout) gVar3.findViewById(com.google.android.material.f.design_bottom_sheet);
                if (frameLayout2 != null) {
                    try {
                        BottomSheetBehavior bottomSheetBehaviorY2 = BottomSheetBehavior.y(frameLayout2);
                        float f3 = ratingBottomSheetDialogFragment.getResources().getDisplayMetrics().heightPixels;
                        int i7 = (int) (0.6f * f3);
                        int i8 = (int) (f3 * 0.9f);
                        frameLayout2.setBackgroundResource(in.swiggy.android.commonapp.g.rating_half_card_background);
                        ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
                        layoutParams2.height = i7;
                        frameLayout2.setLayoutParams(layoutParams2);
                        bottomSheetBehaviorY2.E = true;
                        bottomSheetBehaviorY2.D = true;
                        bottomSheetBehaviorY2.L(4);
                        bottomSheetBehaviorY2.I(i7);
                        bottomSheetBehaviorY2.s(new d(bottomSheetBehaviorY2, ratingBottomSheetDialogFragment, i3));
                        ((b6) ratingBottomSheetDialogFragment.D1()).C.l(new in.swiggy.android.feature.rating.ui.e(new Ref$BooleanRef(), new Ref$BooleanRef(), ratingBottomSheetDialogFragment, frameLayout2, i8, bottomSheetBehaviorY2));
                    } catch (Exception e3) {
                        w.l("RatingBottomSheetDialogFragment", e3);
                    }
                    break;
                }
                break;
        }
    }
}
