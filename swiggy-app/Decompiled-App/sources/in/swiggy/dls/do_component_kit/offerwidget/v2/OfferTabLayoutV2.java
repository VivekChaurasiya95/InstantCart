package in.swiggy.dls.do_component_kit.offerwidget.v2;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.material.tabs.l;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.do_component_kit.offerwidget.model.h;
import in.swiggy.dls.do_component_kit.offerwidget.model.i;
import in.swiggy.dls.do_component_kit.offerwidget.model.k;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0018\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014¨\u0006\u0019"}, d2 = {"Lin/swiggy/dls/do_component_kit/offerwidget/v2/OfferTabLayoutV2;", "Lin/swiggy/dls/do_component_kit/pagesection/a;", "", "Lin/swiggy/dls/do_component_kit/offerwidget/model/i;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/offerwidget/model/i;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/i;)V", "", "C0", "Lkotlin/Lazy;", "getSmallSpacingPx", "()I", "smallSpacingPx", "c1", "getSmallSpacingWithOffsetPx", "smallSpacingWithOffsetPx", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferTabLayoutV2 extends in.swiggy.dls.do_component_kit.pagesection.a {
    public static final /* synthetic */ int e1 = 0;
    public final l A0;

    /* JADX INFO: renamed from: C0, reason: from kotlin metadata */
    public final Lazy smallSpacingPx;

    /* JADX INFO: renamed from: c1, reason: from kotlin metadata */
    public final Lazy smallSpacingWithOffsetPx;
    public i p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfferTabLayoutV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        l lVar = new l(3, this);
        this.A0 = lVar;
        this.smallSpacingPx = LazyKt.lazy(new d(context, 1));
        this.smallSpacingWithOffsetPx = LazyKt.lazy(new d(context, 2));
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

    @Override // com.google.android.material.tabs.TabLayout, android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_offer_panel_tab_height_small), 1073741824));
    }

    /* JADX WARN: Code duplicated, block: B:122:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    public void setDataModel(@NotNull i model) {
        String str;
        k kVar;
        model.getClass();
        this.p0 = model;
        setTabDisabled(new e(0, this));
        setOnDisabledTabClicked(new e(1, this));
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
                i iVar = this.p0;
                if (iVar == null || (kVar = iVar.b) == null) {
                    if (iVar != null) {
                        h hVar = (h) CollectionsKt.W(getTabCount(), iVar.f83001a);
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
                i iVar2 = this.p0;
                g gVar = new g(context, kVar, iVar2 != null ? iVar2.f83002c : null);
                gVar.setGravity(17);
                gVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                com.google.android.material.tabs.h hVarH = h();
                hVarH.b = gVar;
                com.google.android.material.tabs.k kVar2 = hVarH.f22453d;
                if (kVar2 != null) {
                    kVar2.d();
                }
                b(hVarH, false);
                View childAt = getChildAt(0);
                LinearLayout linearLayout = childAt instanceof LinearLayout ? (LinearLayout) childAt : null;
                View childAt2 = linearLayout != null ? linearLayout.getChildAt(tabCount) : null;
                ViewGroup.LayoutParams layoutParams = childAt2 != null ? childAt2.getLayoutParams() : null;
                LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
                i iVar3 = this.p0;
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
            g gVar2 = view instanceof g ? (g) view : null;
            if (gVar2 != null) {
                h hVar2 = (h) CollectionsKt.W(i2, arrayList);
                if (hVar2 == null || (str = hVar2.b) == null) {
                    str = "";
                }
                gVar2.L = str;
                if (gVar2.E()) {
                    gVar2.F();
                } else {
                    gVar2.setText(str);
                }
                if ((hVar2 != null ? hVar2.f82996c : null) != null) {
                    gVar2.setTabStyle(hVar2.f82996c);
                }
                gVar2.setPosition(i2);
                in.swiggy.android.dls.imageloading.e eVar = hVar2 != null ? hVar2.f82997d : null;
                in.swiggy.android.dls.imageloading.e eVar2 = hVar2 != null ? hVar2.f82998e : null;
                in.swiggy.android.dls.imageloading.e eVar3 = hVar2 != null ? hVar2.f82999f : null;
                gVar2.I = eVar;
                gVar2.J = eVar2;
                gVar2.K = eVar3;
                if (gVar2.L.length() > 0 && gVar2.E()) {
                    gVar2.F();
                }
                if (hVar2 == null || !hVar2.f83000g) {
                    Function1 function1 = model.f83005f;
                    if (function1 == null) {
                        t(gVar2, i2, false);
                    } else if (((Boolean) function1.invoke(hVar2 != null ? hVar2.f82995a : null)).booleanValue()) {
                        com.google.android.material.tabs.c cVar = this.A0;
                        k(cVar);
                        hVarG.a();
                        t(gVar2, i2, true);
                        a(cVar);
                    } else {
                        t(gVar2, i2, false);
                    }
                } else {
                    t(gVar2, i2, false);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{model.f83003d.getColorAttr()});
        typedArrayObtainStyledAttributes.getClass();
        int color = typedArrayObtainStyledAttributes.getColor(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        Float f2 = model.f83002c.f79598a;
        float fC = androidx.compose.ui.contentcapture.b.c(f2 != null ? f2.floatValue() : 30.0f, getContext());
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(color);
        gradientDrawable.setCornerRadius(fC);
        setBackground(gradientDrawable);
    }

    public final void t(View view, int i2, boolean z) {
        Integer numValueOf = null;
        g gVar = view instanceof g ? (g) view : null;
        if (gVar == null) {
            return;
        }
        i iVar = this.p0;
        h hVar = iVar != null ? (h) CollectionsKt.W(i2, iVar.f83001a) : null;
        if (hVar != null && hVar.f83000g) {
            gVar.M = OfferTabV2$TabState.DISABLED;
            k kVar = gVar.D;
            if (kVar != null) {
                gVar.setTextStyleV2(kVar.f83024f);
                TextColor textColor = kVar.f83025g;
                if (textColor == null) {
                    textColor = kVar.f83022d;
                }
                gVar.A(textColor, 250L);
                Context context = gVar.getContext();
                context.getClass();
                int iL = androidx.compose.ui.contentcapture.b.l(context, kVar.b);
                TextColor textColor2 = kVar.f83026h;
                if (textColor2 == null) {
                    textColor2 = kVar.f83031m;
                }
                if (textColor2 != null) {
                    Context context2 = gVar.getContext();
                    context2.getClass();
                    numValueOf = Integer.valueOf(androidx.compose.ui.contentcapture.b.l(context2, textColor2));
                }
                gVar.D(iL, numValueOf);
            }
            gVar.F();
            return;
        }
        if (z) {
            gVar.M = OfferTabV2$TabState.SELECTED;
            k kVar2 = gVar.D;
            if (kVar2 != null) {
                gVar.setTextStyleV2(kVar2.f83023e);
                gVar.A(kVar2.f83021c, 250L);
                Context context3 = gVar.getContext();
                context3.getClass();
                int iL2 = androidx.compose.ui.contentcapture.b.l(context3, kVar2.f83020a);
                TextColor textColor3 = kVar2.f83030l;
                if (textColor3 != null) {
                    Context context4 = gVar.getContext();
                    context4.getClass();
                    numValueOf = Integer.valueOf(androidx.compose.ui.contentcapture.b.l(context4, textColor3));
                }
                gVar.D(iL2, numValueOf);
            }
            gVar.F();
            return;
        }
        gVar.M = OfferTabV2$TabState.UNSELECTED;
        k kVar3 = gVar.D;
        if (kVar3 != null) {
            gVar.setTextStyleV2(kVar3.f83024f);
            gVar.A(kVar3.f83022d, 250L);
            Context context5 = gVar.getContext();
            context5.getClass();
            int iL3 = androidx.compose.ui.contentcapture.b.l(context5, kVar3.b);
            TextColor textColor4 = kVar3.f83031m;
            if (textColor4 != null) {
                Context context6 = gVar.getContext();
                context6.getClass();
                numValueOf = Integer.valueOf(androidx.compose.ui.contentcapture.b.l(context6, textColor4));
            }
            gVar.D(iL3, numValueOf);
        }
        gVar.F();
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public i m451getDataModel() {
        return this.p0;
    }
}
