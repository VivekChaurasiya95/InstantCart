package in.swiggy.android.commonsui.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.ui.b0;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.commonsui.ui.p;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class FakeBottomSheet extends FrameLayout {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f32454i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f32455a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f32458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AccelerateDecelerateInterpolator f32459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AccelerateInterpolator f32460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function0 f32461h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FakeBottomSheet(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f32459f = new AccelerateDecelerateInterpolator();
        this.f32460g = new AccelerateInterpolator();
        int[] iArr = p.FakeBottomSheet;
        iArr.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        this.f32456c = typedArrayObtainStyledAttributes.getInt(p.FakeBottomSheet_fakeBottomSheetEntryAnimationDuration, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
        this.f32457d = typedArrayObtainStyledAttributes.getInt(p.FakeBottomSheet_fakeBottomSheetExitAnimationDuration, 220);
        this.f32458e = typedArrayObtainStyledAttributes.getFloat(p.FakeBottomSheet_fakeBottomSheetVerticalTranslationFraction, 0.3f);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final View getBackdropView() {
        View view = new View(getContext());
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        view.setBackgroundResource(in.swiggy.android.commonsui.ui.f.black60);
        view.setImportantForAccessibility(2);
        view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        view.setOnClickListener(new b0(this, 9));
        return view;
    }

    public final void a(in.swiggy.android.dodigitalmenu.ui.bottomsheet.b bVar) {
        View view = this.f32455a;
        if (view == null) {
            Intrinsics.l("backdrop");
            throw null;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        viewPropertyAnimatorAnimate.alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        long j2 = this.f32457d;
        viewPropertyAnimatorAnimate.setDuration(j2);
        viewPropertyAnimatorAnimate.withEndAction(new in.swiggy.android.commonsui.swipeslider.e(bVar, 1));
        View view2 = this.b;
        if (view2 == null) {
            Intrinsics.l("sheet");
            throw null;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view2.animate();
        View view3 = this.b;
        if (view3 == null) {
            Intrinsics.l("sheet");
            throw null;
        }
        viewPropertyAnimatorAnimate2.translationY(view3.getHeight() * this.f32458e);
        viewPropertyAnimatorAnimate2.alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        viewPropertyAnimatorAnimate2.setInterpolator(this.f32460g);
        viewPropertyAnimatorAnimate2.setDuration(j2);
    }

    public final Function0<Unit> getOnBackdropClicked() {
        return this.f32461h;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        if (getChildCount() != 1) {
            kotlinx.io.a.s(androidx.camera.camera2.internal.l.i(getChildCount(), "This view should have exactly 1 child but has "));
            return;
        }
        View childAt = getChildAt(0);
        childAt.getClass();
        this.b = childAt;
        childAt.setVisibility(4);
        View view = this.b;
        if (view == null) {
            Intrinsics.l("sheet");
            throw null;
        }
        view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        View backdropView = getBackdropView();
        this.f32455a = backdropView;
        if (backdropView == null) {
            Intrinsics.l("backdrop");
            throw null;
        }
        addView(backdropView, 0);
        super.onFinishInflate();
        View view2 = this.f32455a;
        if (view2 == null) {
            Intrinsics.l("backdrop");
            throw null;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
        if (viewPropertyAnimatorAnimate != null) {
            viewPropertyAnimatorAnimate.alpha(1.0f);
            viewPropertyAnimatorAnimate.setDuration(this.f32456c);
        }
        View view3 = this.b;
        if (view3 != null) {
            view3.post(new in.swiggy.android.commonsui.swipeslider.e(this, 2));
        } else {
            Intrinsics.l("sheet");
            throw null;
        }
    }

    public final void setOnBackdropClicked(Function0<Unit> function0) {
        this.f32461h = function0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FakeBottomSheet(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FakeBottomSheet(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ FakeBottomSheet(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
