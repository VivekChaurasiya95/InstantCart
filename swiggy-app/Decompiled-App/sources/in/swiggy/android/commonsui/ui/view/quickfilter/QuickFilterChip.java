package in.swiggy.android.commonsui.ui.view.quickfilter;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.ui.b0;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyle;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B\u0019\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lin/swiggy/android/commonsui/ui/view/quickfilter/QuickFilterChip;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/commonsui/ui/view/quickfilter/c;", "Lin/swiggy/android/commonsui/ui/view/quickfilter/g;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/android/dls/a;", "accessibilityInfo", "", "setAccessibilityInfo", "(Lin/swiggy/android/dls/a;)V", "Landroid/view/View;", "view", "setLeftChildView", "(Landroid/view/View;)V", "", "isVisible", "setChevronVisibility", "(Z)V", "getDataModel", "()Lin/swiggy/android/commonsui/ui/view/quickfilter/c;", "model", "setDataModel", "(Lin/swiggy/android/commonsui/ui/view/quickfilter/c;)V", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class QuickFilterChip extends ConstraintLayout implements g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f32529e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.databinding.g f32530a;
    public h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f32531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f32532d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickFilterChip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, QuickFilterChip$binding$1.b);
        aVarO.getClass();
        this.f32530a = (in.swiggy.android.dls.databinding.g) aVarO;
        this.b = new h(context, this, 0);
        DlsTextView dlsTextView = new DlsTextView(context, null, 2, null);
        dlsTextView.setTextStyle(TextStyle.BODY1_MEDIUM);
        this.f32532d = dlsTextView;
        setMinHeight(getResources().getDimensionPixelSize(in.swiggy.android.dls.h.filter_chip_height));
        setMaxHeight(getResources().getDimensionPixelSize(in.swiggy.android.dls.h.filter_chip_height));
        setClickable(true);
        setFocusable(true);
        setElevation(getResources().getDimension(in.swiggy.android.dls.h.filter_chip_elevation));
        setBackground(com.bumptech.glide.e.q(context, in.swiggy.android.dls.i.dropdown_chip_background_selector));
        super.setOnClickListener(new b0(this, 10));
        setPadding(getResources().getDimensionPixelSize(in.swiggy.android.dls.h.filter_chip_horizontal_padding), getPaddingTop(), getResources().getDimensionPixelSize(in.swiggy.android.dls.h.filter_chip_horizontal_padding), getPaddingBottom());
    }

    public static void l(QuickFilterChip quickFilterChip, View view, int i2) {
        view.clearAnimation();
        androidx.swiperefreshlayout.widget.h hVar = new androidx.swiperefreshlayout.widget.h(view, i2);
        hVar.setDuration(200L);
        view.startAnimation(hVar);
    }

    private final void setAccessibilityInfo(in.swiggy.android.dls.a accessibilityInfo) {
        setContentDescription(accessibilityInfo.f43904a);
    }

    private final void setChevronVisibility(boolean isVisible) {
        this.f32530a.b.setVisibility(isVisible ? 0 : 8);
    }

    private final void setLeftChildView(View view) {
        LinearLayout linearLayout = this.f32530a.f44992c;
        view.getClass();
        linearLayout.removeAllViews();
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        linearLayout.addView(view);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        measure(0, 0);
        layoutParams.height = getMeasuredHeight();
        layoutParams.width = getMeasuredWidth();
        setLayoutParams(layoutParams);
    }

    public final void m() {
        c cVar = this.f32531c;
        if (cVar != null) {
            a aVar = cVar.f32535a;
            setEnabled(true);
            setSelected(cVar.b instanceof i);
            setChevronVisibility(true);
            setAccessibilityInfo(aVar.b);
            setLeftChildView(aVar.f32533a);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        c cVar = this.f32531c;
        if (cVar == null || accessibilityNodeInfo == null) {
            return;
        }
        accessibilityNodeInfo.setSelected(false);
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, cVar.f32535a.b.b));
    }

    public void setDataModel(@NotNull c model) {
        model.getClass();
        this.f32531c = model;
        m();
    }

    @Override // android.view.View
    @kotlin.d
    public /* synthetic */ void setOnClickListener(View.OnClickListener l2) {
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public c m272getDataModel() {
        return this.f32531c;
    }
}
