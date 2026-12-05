package in.swiggy.android.dls.bottomhalfcards;

import android.R;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.swiggy.android.dovoucher.fragments.VoucherDetailCardFragment;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements DialogInterface.OnShowListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44002a = 1;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(com.google.android.material.bottomsheet.g gVar, VoucherDetailCardFragment voucherDetailCardFragment) {
        this.b = gVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        int i2 = this.f44002a;
        boolean z = false;
        Object obj = this.b;
        switch (i2) {
            case 0:
                DlsBottomHalfCard dlsBottomHalfCard = (DlsBottomHalfCard) obj;
                dialogInterface.getClass();
                View viewFindViewById = ((com.google.android.material.bottomsheet.g) dialogInterface).findViewById(com.google.android.material.f.design_bottom_sheet);
                FrameLayout frameLayout = viewFindViewById instanceof FrameLayout ? (FrameLayout) viewFindViewById : null;
                if (frameLayout != null) {
                    frameLayout.setBackgroundResource(R.color.transparent);
                    if (!dlsBottomHalfCard.R && dlsBottomHalfCard.Q) {
                        Resources resources = frameLayout.getContext().getResources();
                        int dimensionPixelSize = resources.getDimensionPixelSize(in.swiggy.android.dls.h.half_card_max_width);
                        int measuredWidth = frameLayout.getMeasuredWidth();
                        Integer numValueOf = Integer.valueOf(measuredWidth);
                        if (measuredWidth <= 0) {
                            numValueOf = null;
                        }
                        int iIntValue = numValueOf != null ? numValueOf.intValue() : (int) (resources.getConfiguration().screenWidthDp * resources.getDisplayMetrics().density);
                        if (1 <= dimensionPixelSize && dimensionPixelSize < iIntValue && frameLayout.getChildCount() != 0) {
                            View childAt = frameLayout.getChildAt(0);
                            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                            if (layoutParams2 != null) {
                                layoutParams2.width = dimensionPixelSize;
                                layoutParams2.gravity = 1;
                                childAt.setLayoutParams(layoutParams2);
                            }
                        }
                    }
                    BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y(frameLayout);
                    dlsBottomHalfCard.e1 = bottomSheetBehaviorY;
                    if (dlsBottomHalfCard.Y && !dlsBottomHalfCard.z1()) {
                        z = true;
                    }
                    bottomSheetBehaviorY.E = z;
                    if (dlsBottomHalfCard.P) {
                        bottomSheetBehaviorY.F(true);
                        bottomSheetBehaviorY.D = true;
                    }
                    if (!dlsBottomHalfCard.z1()) {
                        bottomSheetBehaviorY.L(dlsBottomHalfCard.c1);
                    }
                    bottomSheetBehaviorY.D(new com.google.android.material.bottomsheet.e(dlsBottomHalfCard, 2));
                }
                break;
            default:
                int i3 = VoucherDetailCardFragment.c2;
                Window window = ((com.google.android.material.bottomsheet.g) obj).getWindow();
                if (window != null) {
                    window.setBackgroundDrawable(new ColorDrawable(0));
                }
                com.google.android.material.bottomsheet.g gVar = dialogInterface instanceof com.google.android.material.bottomsheet.g ? (com.google.android.material.bottomsheet.g) dialogInterface : null;
                View viewFindViewById2 = gVar != null ? gVar.findViewById(com.google.android.material.f.design_bottom_sheet) : null;
                FrameLayout frameLayout2 = viewFindViewById2 instanceof FrameLayout ? (FrameLayout) viewFindViewById2 : null;
                if (frameLayout2 != null) {
                    frameLayout2.setBackgroundColor(0);
                    VoucherDetailCardFragment.M1(frameLayout2);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ f(DlsBottomHalfCard dlsBottomHalfCard) {
        this.b = dlsBottomHalfCard;
    }
}
