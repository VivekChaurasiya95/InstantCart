package in.swiggy.dls.do_component_kit.offerwidget.v1;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.x0;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.h;
import com.google.android.material.tabs.k;
import com.google.android.material.tabs.l;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.g;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.do_component_kit.offerwidget.model.i;
import java.util.ArrayList;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lin/swiggy/dls/do_component_kit/offerwidget/v1/OfferTabLayoutV1;", "Lcom/google/android/material/tabs/TabLayout;", "", "Lin/swiggy/dls/do_component_kit/offerwidget/model/i;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/offerwidget/model/i;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/i;)V", "Landroid/graphics/Paint;", "S", "Lkotlin/Lazy;", "getLinePaint", "()Landroid/graphics/Paint;", "linePaint", "", "T", "getSpacingPx", "()I", "spacingPx", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferTabLayoutV1 extends TabLayout {
    public static final /* synthetic */ int U = 0;
    public i R;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public final Lazy linePaint;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final Lazy spacingPx;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfferTabLayoutV1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        l lVar = new l(2, this);
        this.linePaint = LazyKt.lazy(new c(context, 0));
        this.spacingPx = LazyKt.lazy(new c(context, 1));
        setBackground(null);
        setTabRippleColor(null);
        View childAt = getChildAt(0);
        LinearLayout linearLayout = childAt instanceof LinearLayout ? (LinearLayout) childAt : null;
        if (linearLayout != null) {
            linearLayout.setWeightSum(1.0f);
        }
        if (linearLayout != null) {
            linearLayout.setGravity(2);
        }
        setSelectedTabIndicatorColor(context.getColor(g.slate100));
        a(lVar);
    }

    private final Paint getLinePaint() {
        return (Paint) this.linePaint.getF87262a();
    }

    private final int getSpacingPx() {
        return ((Number) this.spacingPx.getF87262a()).intValue();
    }

    public static void t(View view, boolean z) {
        d dVar = view instanceof d ? (d) view : null;
        if (dVar == null) {
            return;
        }
        if (z) {
            dVar.A(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, 250L);
        } else {
            dVar.A(TextColor.TEXT_COLOR_LOW_EMPHASIS, 250L);
        }
    }

    @Override // com.google.android.material.tabs.TabLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        int paddingLeft = getPaddingLeft();
        int height = getHeight() - getPaddingBottom();
        int right = getRight() - getPaddingRight();
        getLinePaint().setStrokeWidth(getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_offer_panel_tab_line_height));
        float f2 = height;
        canvas.drawLine(paddingLeft, f2, right, f2, getLinePaint());
    }

    @Override // com.google.android.material.tabs.TabLayout, android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_offer_panel_tab_height), 1073741824));
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00fc  */
    public void setDataModel(@NotNull i model) {
        String str;
        model.getClass();
        this.R = model;
        ArrayList arrayList = model.f83001a;
        int size = arrayList.size();
        setTabMode(size > 2 ? 0 : 1);
        if (getTabCount() < size) {
            while (getTabCount() != size) {
                int tabCount = getTabCount();
                Context context = getContext();
                context.getClass();
                d dVar = new d(context);
                dVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                h hVarH = h();
                k kVar = hVarH.f22453d;
                WeakHashMap weakHashMap = x0.f10008a;
                kVar.setPaddingRelative(0, 0, 0, 0);
                hVarH.b = dVar;
                k kVar2 = hVarH.f22453d;
                if (kVar2 != null) {
                    kVar2.d();
                }
                b(hVarH, this.f22431a.isEmpty());
                View childAt = getChildAt(0);
                LinearLayout linearLayout = childAt instanceof LinearLayout ? (LinearLayout) childAt : null;
                View childAt2 = linearLayout != null ? linearLayout.getChildAt(tabCount) : null;
                ViewGroup.LayoutParams layoutParams = childAt2 != null ? childAt2.getLayoutParams() : null;
                LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    layoutParams2.weight = 0.5f;
                }
                if (layoutParams2 != null) {
                    layoutParams2.height = -1;
                }
                if (layoutParams2 != null) {
                    layoutParams2.setMarginEnd(getSpacingPx());
                }
                if (tabCount == 0 && layoutParams2 != null) {
                    layoutParams2.setMarginStart(getSpacingPx());
                }
                if (childAt2 != null) {
                    childAt2.setLayoutParams(layoutParams2);
                }
            }
        } else {
            while (size != getTabCount()) {
                l(getTabCount() - 1);
            }
        }
        int tabCount2 = getTabCount();
        for (int i2 = 0; i2 < tabCount2; i2++) {
            h hVarG = g(i2);
            View view = hVarG != null ? hVarG.b : null;
            d dVar2 = view instanceof d ? (d) view : null;
            if (dVar2 != null) {
                in.swiggy.dls.do_component_kit.offerwidget.model.h hVar = (in.swiggy.dls.do_component_kit.offerwidget.model.h) CollectionsKt.W(i2, arrayList);
                if (hVar == null || (str = hVar.b) == null) {
                    str = "";
                }
                dVar2.setText(str);
                dVar2.setPosition(i2);
                Function1 function1 = model.f83005f;
                if (function1 == null) {
                    t(dVar2, false);
                } else if (((Boolean) function1.invoke(hVar != null ? hVar.f82995a : null)).booleanValue()) {
                    hVarG.a();
                } else {
                    t(dVar2, false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public i m446getDataModel() {
        return this.R;
    }
}
