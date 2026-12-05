package in.swiggy.android.splashrevamped.view;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.commonsui.view.FadedTrapeziumView$GradientCenter;
import in.swiggy.android.commonsui.view.e;
import in.swiggy.android.commonsui.view.r;
import in.swiggy.android.dls.f;
import in.swiggy.android.imOverlay.ui.b;
import java.util.ArrayList;
import kotlin.collections.a0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
public final class AggregatedSkeletonTilesShimmerView extends FrameLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f64646c = Color.parseColor("#e2e2e2");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f64647d = Color.parseColor("#f1f4f3");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f64648a;
    public final ArrayList b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AggregatedSkeletonTilesShimmerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = new ArrayList();
        int i2 = 0;
        setClipChildren(false);
        setClipToPadding(false);
        int i3 = (int) (((double) getResources().getDisplayMetrics().widthPixels) * 0.22d);
        int iC = c(68);
        int iC2 = c(30);
        int iC3 = c(8);
        int iC4 = c(-8);
        r rVar = new r(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) (iC * 1.14f));
        layoutParams.leftMargin = -iC2;
        layoutParams.gravity = 80;
        rVar.setLayoutParams(layoutParams);
        rVar.setFilled(true);
        rVar.setShowPlateau(true);
        rVar.setPlateauWidthPx(i3);
        rVar.setUpdateXPosition(iC2 + iC3);
        this.f64648a = rVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(80);
        while (i2 < 5) {
            e eVar = new e(context);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i3, iC);
            layoutParams2.setMarginStart(i2 == 0 ? iC3 : iC4);
            eVar.setLayoutParams(layoutParams2);
            eVar.setGradientCenter(FadedTrapeziumView$GradientCenter.TOP_TRAILING);
            this.b.add(eVar);
            linearLayout.addView(eVar);
            i2++;
        }
        b(null);
        ShimmerFrameLayout shimmerFrameLayout = new ShimmerFrameLayout(context);
        shimmerFrameLayout.addView(linearLayout);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 80;
        shimmerFrameLayout.setLayoutParams(layoutParams3);
        this.f64648a.setVisibility(4);
        addView(shimmerFrameLayout);
        addView(this.f64648a);
        postDelayed(new b(this, 23), 650L);
    }

    public static int a(float f2, int i2) {
        return Color.argb((int) (Color.alpha(i2) * f2), Color.red(i2), Color.green(i2), Color.blue(i2));
    }

    public static Integer d(Context context, int i2) {
        TypedValue typedValue = new TypedValue();
        boolean zResolveAttribute = context.getTheme().resolveAttribute(i2, typedValue, true);
        int i3 = typedValue.type;
        boolean z = 28 <= i3 && i3 < 32;
        if (zResolveAttribute && z) {
            return Integer.valueOf(typedValue.data);
        }
        return null;
    }

    public final void b(ContextThemeWrapper contextThemeWrapper) {
        Integer numD;
        Integer numD2;
        Integer numD3;
        int iIntValue = (contextThemeWrapper == null || (numD3 = d(contextThemeWrapper, f.canvasSecondary)) == null) ? -1 : numD3.intValue();
        int iIntValue2 = (contextThemeWrapper == null || (numD2 = d(contextThemeWrapper, f.dividerColor)) == null) ? f64646c : numD2.intValue();
        int iIntValue3 = (contextThemeWrapper == null || (numD = d(contextThemeWrapper, f.colorBackgroundTertiary)) == null) ? f64647d : numD.intValue();
        r rVar = this.f64648a;
        rVar.setPlateauBackgroundColor(iIntValue);
        rVar.setIndicatorColor(iIntValue2);
        rVar.invalidate();
        for (e eVar : this.b) {
            eVar.setFillGradientColors(a0.j(Integer.valueOf(a(0.95f, iIntValue3)), Integer.valueOf(a(0.65f, iIntValue3)), Integer.valueOf(a(0.08f, iIntValue3))));
            eVar.setStrokeGradientColors(a0.j(Integer.valueOf(a(0.88f, iIntValue2)), Integer.valueOf(a(0.48f, iIntValue2)), Integer.valueOf(a(0.04f, iIntValue2))));
            eVar.invalidate();
        }
    }

    public final int c(int i2) {
        return (int) (i2 * getResources().getDisplayMetrics().density);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AggregatedSkeletonTilesShimmerView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ AggregatedSkeletonTilesShimmerView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
