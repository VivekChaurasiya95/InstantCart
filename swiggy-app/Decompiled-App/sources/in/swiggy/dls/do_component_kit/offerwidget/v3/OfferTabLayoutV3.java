package in.swiggy.dls.do_component_kit.offerwidget.v3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.material.tabs.l;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0018\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014¨\u0006\u0019"}, d2 = {"Lin/swiggy/dls/do_component_kit/offerwidget/v3/OfferTabLayoutV3;", "Lin/swiggy/dls/do_component_kit/pagesection/a;", "", "Lin/swiggy/dls/do_component_kit/offerwidget/model/i;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/offerwidget/model/i;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/i;)V", "", "C0", "Lkotlin/Lazy;", "getSmallSpacingPx", "()I", "smallSpacingPx", "c1", "getSmallSpacingWithOffsetPx", "smallSpacingWithOffsetPx", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferTabLayoutV3 extends in.swiggy.dls.do_component_kit.pagesection.a {
    public static final /* synthetic */ int e1 = 0;
    public final l A0;

    /* JADX INFO: renamed from: C0, reason: from kotlin metadata */
    public final Lazy smallSpacingPx;

    /* JADX INFO: renamed from: c1, reason: from kotlin metadata */
    public final Lazy smallSpacingWithOffsetPx;
    public in.swiggy.dls.do_component_kit.offerwidget.model.i p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfferTabLayoutV3(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        l lVar = new l(4, this);
        this.A0 = lVar;
        this.smallSpacingPx = LazyKt.lazy(new g(context, 1));
        this.smallSpacingWithOffsetPx = LazyKt.lazy(new g(context, 2));
        setBackground(context.getDrawable(in.swiggy.dls.do_component_kit.e.dls_ck_offer_tab_background));
        setTabRippleColor(null);
        setSelectedTabIndicatorHeight(0);
        a(lVar);
    }

    private final int getSmallSpacingPx() {
        return ((Number) this.smallSpacingPx.getF87262a()).intValue();
    }

    private final int getSmallSpacingWithOffsetPx() {
        return ((Number) this.smallSpacingWithOffsetPx.getF87262a()).intValue();
    }

    public static void t(View view, boolean z) {
        Float f2;
        Float f3;
        k kVar = view instanceof k ? (k) view : null;
        if (kVar == null) {
            return;
        }
        CornerRadius cornerRadius = kVar.E;
        in.swiggy.dls.do_component_kit.offerwidget.model.k kVar2 = kVar.D;
        if (z) {
            if (kVar2 != null) {
                kVar.setTextStyleV2(kVar2.f83023e);
                kVar.A(kVar2.f83021c, 250L);
                GradientDrawable gradientDrawable = new GradientDrawable();
                Resources.Theme theme = kVar.getContext().getTheme();
                theme.getClass();
                gradientDrawable.setColor(kVar.getContext().getColor(m.O(theme, kVar2.f83020a.getColorAttr())));
                gradientDrawable.setCornerRadius((cornerRadius == null || (f3 = cornerRadius.f79598a) == null) ? androidx.compose.ui.contentcapture.b.c(30.0f, kVar.getContext()) : androidx.compose.ui.contentcapture.b.c(f3.floatValue(), kVar.getContext()));
                kVar.setBackgroundDrawable(gradientDrawable);
                return;
            }
            return;
        }
        if (kVar2 != null) {
            kVar.setTextStyleV2(kVar2.f83024f);
            kVar.A(kVar2.f83022d, 250L);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            Resources.Theme theme2 = kVar.getContext().getTheme();
            theme2.getClass();
            gradientDrawable2.setColor(kVar.getContext().getColor(m.O(theme2, kVar2.b.getColorAttr())));
            gradientDrawable2.setCornerRadius((cornerRadius == null || (f2 = cornerRadius.f79598a) == null) ? androidx.compose.ui.contentcapture.b.c(30.0f, kVar.getContext()) : androidx.compose.ui.contentcapture.b.c(f2.floatValue(), kVar.getContext()));
            kVar.setBackgroundDrawable(gradientDrawable2);
        }
    }

    @Override // com.google.android.material.tabs.TabLayout, android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_offer_panel_tab_height_small), 1073741824));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0169  */
    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.offerwidget.model.i model) {
        String str;
        in.swiggy.dls.do_component_kit.offerwidget.model.k kVar;
        model.getClass();
        this.p0 = model;
        boolean z = model.f83006g;
        ArrayList arrayList = model.f83001a;
        if (z) {
            setPadding(0, getSmallSpacingWithOffsetPx(), 0, getSmallSpacingPx());
        } else {
            setPadding(0, getSmallSpacingPx(), 0, getSmallSpacingPx());
        }
        int size = arrayList.size();
        if (size <= 4) {
            setTabMode(1);
        } else {
            setTabMode(0);
        }
        if (getTabCount() < size) {
            while (getTabCount() != size) {
                int tabCount = getTabCount();
                in.swiggy.dls.do_component_kit.offerwidget.model.i iVar = this.p0;
                if (iVar == null || (kVar = iVar.b) == null) {
                    if (iVar != null) {
                        in.swiggy.dls.do_component_kit.offerwidget.model.h hVar = (in.swiggy.dls.do_component_kit.offerwidget.model.h) CollectionsKt.W(getTabCount(), iVar.f83001a);
                        if (hVar != null) {
                            kVar = hVar.f82996c;
                        } else {
                            kVar = null;
                        }
                    } else {
                        kVar = null;
                    }
                }
                Context context = getContext();
                context.getClass();
                in.swiggy.dls.do_component_kit.offerwidget.model.i iVar2 = this.p0;
                k kVar2 = new k(context, kVar, iVar2 != null ? iVar2.f83002c : null);
                kVar2.setGravity(17);
                kVar2.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                com.google.android.material.tabs.h hVarH = h();
                hVarH.b = kVar2;
                com.google.android.material.tabs.k kVar3 = hVarH.f22453d;
                if (kVar3 != null) {
                    kVar3.d();
                }
                b(hVarH, false);
                View childAt = getChildAt(0);
                LinearLayout linearLayout = childAt instanceof LinearLayout ? (LinearLayout) childAt : null;
                View childAt2 = linearLayout != null ? linearLayout.getChildAt(tabCount) : null;
                ViewGroup.LayoutParams layoutParams = childAt2 != null ? childAt2.getLayoutParams() : null;
                LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
                in.swiggy.dls.do_component_kit.offerwidget.model.i iVar3 = this.p0;
                int size2 = iVar3 != null ? iVar3.f83001a.size() : 0;
                if (tabCount == 0) {
                    if (layoutParams2 != null) {
                        layoutParams2.setMarginStart(getSmallSpacingPx());
                    }
                } else if (tabCount == size2 - 1 && layoutParams2 != null) {
                    layoutParams2.setMarginEnd(getSmallSpacingPx());
                }
                if (size2 <= 4) {
                    if (layoutParams2 != null) {
                        layoutParams2.width = 0;
                    }
                    if (layoutParams2 != null) {
                        layoutParams2.weight = 1.0f;
                    }
                } else if (layoutParams2 != null) {
                    layoutParams2.width = -2;
                }
                if (layoutParams2 != null) {
                    layoutParams2.height = -1;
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
            com.google.android.material.tabs.h hVarG = g(i2);
            View view = hVarG != null ? hVarG.b : null;
            k kVar4 = view instanceof k ? (k) view : null;
            if (kVar4 != null) {
                in.swiggy.dls.do_component_kit.offerwidget.model.h hVar2 = (in.swiggy.dls.do_component_kit.offerwidget.model.h) CollectionsKt.W(i2, arrayList);
                if (hVar2 == null || (str = hVar2.b) == null) {
                    str = "";
                }
                kVar4.setText(str);
                if ((hVar2 != null ? hVar2.f82996c : null) != null) {
                    kVar4.setTabStyle(hVar2.f82996c);
                }
                kVar4.setPosition(i2);
                Function1 function1 = model.f83005f;
                if (function1 == null) {
                    t(kVar4, false);
                } else if (((Boolean) function1.invoke(hVar2 != null ? hVar2.f82995a : null)).booleanValue()) {
                    com.google.android.material.tabs.c cVar = this.A0;
                    k(cVar);
                    hVarG.a();
                    t(kVar4, true);
                    a(cVar);
                } else {
                    t(kVar4, false);
                }
            }
        }
        Drawable background = getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        Resources.Theme theme = getContext().getTheme();
        theme.getClass();
        int iN = in.swiggy.android.feature.logout.a.N(theme, model.f83003d.getColorAttr());
        if (gradientDrawable != null) {
            gradientDrawable.setColor(getContext().getColor(iN));
        }
        Float f2 = model.f83002c.f79598a;
        float fC = androidx.compose.ui.contentcapture.b.c(f2 != null ? f2.floatValue() : 30.0f, getContext());
        if (gradientDrawable != null) {
            gradientDrawable.setCornerRadius(fC);
        }
        setBackground(gradientDrawable);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.offerwidget.model.i m460getDataModel() {
        return this.p0;
    }
}
