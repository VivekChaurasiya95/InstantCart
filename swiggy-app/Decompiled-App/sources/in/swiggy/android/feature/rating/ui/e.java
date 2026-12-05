package in.swiggy.android.feature.rating.ui;

import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i1;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f49984a;
    public final /* synthetic */ Ref$BooleanRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RatingBottomSheetDialogFragment f49985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f49986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f49987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f49988f;

    public e(Ref$BooleanRef ref$BooleanRef, Ref$BooleanRef ref$BooleanRef2, RatingBottomSheetDialogFragment ratingBottomSheetDialogFragment, FrameLayout frameLayout, int i2, BottomSheetBehavior bottomSheetBehavior) {
        this.f49984a = ref$BooleanRef;
        this.b = ref$BooleanRef2;
        this.f49985c = ratingBottomSheetDialogFragment;
        this.f49986d = frameLayout;
        this.f49987e = i2;
        this.f49988f = bottomSheetBehavior;
    }

    @Override // androidx.recyclerview.widget.i1
    public final void d(RecyclerView recyclerView, int i2, int i3) {
        Ref$BooleanRef ref$BooleanRef = this.f49984a;
        if (ref$BooleanRef.f87424a) {
            return;
        }
        Ref$BooleanRef ref$BooleanRef2 = this.b;
        if (ref$BooleanRef2.f87424a || i3 == 0) {
            return;
        }
        recyclerView.C0();
        recyclerView.u0(0);
        ref$BooleanRef2.f87424a = true;
        ref$BooleanRef.f87424a = true;
        RatingBottomSheetDialogFragment ratingBottomSheetDialogFragment = this.f49985c;
        ValueAnimator valueAnimator = ratingBottomSheetDialogFragment.Z1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        FrameLayout frameLayout = this.f49986d;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(frameLayout.getHeight(), this.f49987e);
        valueAnimatorOfInt.setDuration(400L);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new in.swiggy.android.dls.filterchip.active.a(2, ratingBottomSheetDialogFragment, frameLayout, recyclerView));
        valueAnimatorOfInt.addListener(new d(ratingBottomSheetDialogFragment, frameLayout, this.f49988f, valueAnimatorOfInt, ref$BooleanRef2, 0));
        valueAnimatorOfInt.start();
        ratingBottomSheetDialogFragment.Z1 = valueAnimatorOfInt;
    }
}
