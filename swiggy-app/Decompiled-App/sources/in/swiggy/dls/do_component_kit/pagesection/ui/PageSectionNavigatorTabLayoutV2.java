package in.swiggy.dls.do_component_kit.pagesection.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.material.tabs.l;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.f;
import in.swiggy.dls.do_component_kit.d;
import in.swiggy.dls.do_component_kit.e;
import in.swiggy.dls.do_component_kit.offerwidget.model.h;
import in.swiggy.dls.do_component_kit.offerwidget.model.i;
import in.swiggy.dls.do_component_kit.offerwidget.model.k;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/dls/do_component_kit/pagesection/ui/PageSectionNavigatorTabLayoutV2;", "Lin/swiggy/dls/do_component_kit/pagesection/a;", "", "Lin/swiggy/dls/do_component_kit/offerwidget/model/i;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/offerwidget/model/i;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/i;)V", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PageSectionNavigatorTabLayoutV2 extends in.swiggy.dls.do_component_kit.pagesection.a {
    public final l A0;
    public i p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageSectionNavigatorTabLayoutV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        l lVar = new l(5, this);
        this.A0 = lVar;
        setBackground(null);
        setTabRippleColor(null);
        setTabIndicatorFullWidth(false);
        setTabIndicatorAnimationMode(0);
        setSelectedTabIndicator(context.getDrawable(e.dls_ck_shape_page_section_navigator_tab_indicator));
        setSelectedTabIndicatorHeight(getResources().getDimensionPixelSize(d.dls_ck_page_section_navigator_v2_indicator_height));
        setSelectedTabIndicatorColor(in.swiggy.android.feature.logout.a.g0(context, f.colorPositive));
        a(lVar);
    }

    public static void t(View view, boolean z) {
        b bVar = view instanceof b ? (b) view : null;
        if (bVar == null) {
            return;
        }
        k kVar = bVar.D;
        if (z) {
            if (kVar != null) {
                bVar.setTextStyleV2(kVar.f83023e);
                bVar.A(kVar.f83021c, 250L);
                return;
            }
            return;
        }
        if (kVar != null) {
            bVar.setTextStyleV2(kVar.f83024f);
            bVar.A(kVar.f83022d, 250L);
        }
    }

    @Override // com.google.android.material.tabs.TabLayout, android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(d.dls_ck_page_section_navigator_v2_tab_height), 1073741824));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0040  */
    /* JADX WARN: Code duplicated, block: B:74:0x0115  */
    public void setDataModel(@NotNull i model) {
        String str;
        k kVar;
        model.getClass();
        this.p0 = model;
        ArrayList arrayList = model.f83001a;
        int size = arrayList.size();
        setTabMode(0);
        setTabGravity(2);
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
                b bVar = new b(context, kVar);
                bVar.setGravity(17);
                bVar.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
                com.google.android.material.tabs.h hVarH = h();
                hVarH.b = bVar;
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
                if (layoutParams2 != null) {
                    layoutParams2.width = -2;
                }
                if (layoutParams2 != null) {
                    layoutParams2.weight = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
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
            b bVar2 = view instanceof b ? (b) view : null;
            if (bVar2 != null) {
                h hVar2 = (h) CollectionsKt.W(i2, arrayList);
                if (hVar2 == null || (str = hVar2.b) == null) {
                    str = "";
                }
                bVar2.setText(str);
                if ((hVar2 != null ? hVar2.f82996c : null) != null) {
                    bVar2.setTabStyle(hVar2.f82996c);
                }
                bVar2.setPosition(i2);
                Function1 function1 = model.f83005f;
                if (function1 == null) {
                    t(bVar2, false);
                } else if (((Boolean) function1.invoke(hVar2 != null ? hVar2.f82995a : null)).booleanValue()) {
                    l lVar = this.A0;
                    k(lVar);
                    hVarG.a();
                    t(bVar2, true);
                    a(lVar);
                } else {
                    t(bVar2, false);
                }
            }
        }
        setBackground(null);
        setBackgroundColor(0);
    }

    public final void u(com.google.android.material.tabs.h hVar, com.google.android.material.tabs.h hVar2) {
        View view;
        if (hVar2 != null && (view = hVar2.b) != null) {
            t(view, false);
        }
        l lVar = this.A0;
        k(lVar);
        o(hVar, true);
        View view2 = hVar.b;
        if (view2 != null) {
            t(view2, true);
        }
        a(lVar);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public i m462getDataModel() {
        return this.p0;
    }

    public /* synthetic */ PageSectionNavigatorTabLayoutV2(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
