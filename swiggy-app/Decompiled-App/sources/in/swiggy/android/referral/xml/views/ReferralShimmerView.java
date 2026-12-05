package in.swiggy.android.referral.xml.views;

import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import in.swiggy.android.referral.databinding.h;
import in.swiggy.android.referral.f;
import in.swiggy.android.referral.xml.c;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
public final class ReferralShimmerView extends FrameLayout {
    public static final /* synthetic */ int b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f62712a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferralShimmerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f62712a = (h) androidx.databinding.h.d(LayoutInflater.from(context), f.layout_referral_shimmer_content, this, true, null);
    }

    private final float getDensity() {
        return getResources().getDisplayMetrics().density;
    }

    private final void setupLayout(int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i3 = displayMetrics.heightPixels;
        int i4 = displayMetrics.widthPixels;
        int density = i2 + ((int) (20.0f * getDensity()));
        h hVar = this.f62712a;
        hVar.F.setPadding(0, density, 0, density);
        ViewGroup.LayoutParams layoutParams = hVar.D.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.width = (int) (i4 * 0.5f);
            marginLayoutParams.height = (int) (i3 * 0.033f);
        }
        ViewGroup.LayoutParams layoutParams2 = hVar.C.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.height = (int) (i3 * 0.081f);
        }
        ViewGroup.LayoutParams layoutParams3 = hVar.E.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        if (marginLayoutParams3 != null) {
            marginLayoutParams3.height = (int) (i3 * 0.033f);
            marginLayoutParams3.bottomMargin = density;
        }
        ViewGroup.LayoutParams layoutParams4 = hVar.B.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        if (marginLayoutParams4 != null) {
            marginLayoutParams4.width = (int) (i4 * 0.6f);
            marginLayoutParams4.height = (int) (i3 * 0.4f);
        }
        hVar.f10142e.requestLayout();
    }

    public final void a() {
        h hVar = this.f62712a;
        hVar.y.stopShimmer();
        hVar.x.stopShimmer();
        hVar.z.stopShimmer();
        hVar.w.stopShimmer();
        hVar.A.setOnClickListener(null);
        setVisibility(8);
    }

    public final void b(int i2, c cVar) {
        setVisibility(0);
        h hVar = this.f62712a;
        hVar.A.setOnClickListener(new in.swiggy.android.dogallery.ui.a(cVar, 27));
        setupLayout(i2);
        hVar.y.startShimmer();
        hVar.x.startShimmer();
        hVar.z.startShimmer();
        hVar.w.startShimmer();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReferralShimmerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReferralShimmerView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ReferralShimmerView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
