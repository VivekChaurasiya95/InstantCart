package in.swiggy.dls.do_component_kit.offerwidget.v2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.h;
import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.android.commonsui.bindingadapters.g0;
import in.swiggy.android.commonsui.bindingadapters.h0;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import in.swiggy.dls.do_component_kit.databinding.c1;
import in.swiggy.dls.do_component_kit.offerwidget.model.j;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0011\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lin/swiggy/dls/do_component_kit/offerwidget/v2/OfferTabbedPageV2;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/offerwidget/model/j;", "getDataModel", "()Lin/swiggy/dls/do_component_kit/offerwidget/model/j;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/j;)V", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"ViewConstructor"})
public final class OfferTabbedPageV2 extends ConstraintLayout {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f83099g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f83100a;
    public final ViewPager2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DotIndicator f83101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h0 f83102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g0 f83103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.dls.do_component_kit.utils.g f83104f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfferTabbedPageV2(Context context) {
        super(context);
        context.getClass();
        c1 c1Var = (c1) h.d(LayoutInflater.from(context), in.swiggy.dls.do_component_kit.g.dls_ck_layout_tabbed_offer_page_v2, this, true, null);
        ViewPager2 viewPager2 = c1Var.x;
        viewPager2.getClass();
        this.b = viewPager2;
        DotIndicator dotIndicator = c1Var.w;
        dotIndicator.getClass();
        this.f83101c = dotIndicator;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_offer_panel_tabbed_offer_content_height), 1073741824));
    }

    public void setDataModel(@NotNull j model) {
        OfferTabbedPageV2 offerTabbedPageV2;
        in.swiggy.dls.do_component_kit.view.recyclerview.a aVar;
        model.getClass();
        this.f83100a = model;
        h0 h0Var = this.f83102d;
        ViewPager2 viewPager2 = this.b;
        if (h0Var != null) {
            viewPager2.k(h0Var);
        }
        g0 g0Var = this.f83103e;
        if (g0Var != null) {
            viewPager2.k(g0Var);
        }
        j jVar = this.f83100a;
        byte b = 0;
        DotIndicator dotIndicator = this.f83101c;
        if (jVar != null) {
            viewPager2.setAdapter(new in.swiggy.android.dinersone.dineoutHalfCard.e(jVar.f83011e, new e(2, this), new c(b, 1)));
            this.f83102d = new h0(dotIndicator, viewPager2);
            offerTabbedPageV2 = this;
            offerTabbedPageV2.f83103e = new g0(2, new OfferTabbedPageV2$setupPager$3(1, offerTabbedPageV2, OfferTabbedPageV2.class, "sendItemImpression", "sendItemImpression(I)V", 0));
            h0 h0Var2 = offerTabbedPageV2.f83102d;
            if (h0Var2 != null) {
                viewPager2.f(h0Var2);
            }
            g0 g0Var2 = offerTabbedPageV2.f83103e;
            if (g0Var2 != null) {
                viewPager2.f(g0Var2);
            }
            in.swiggy.dls.do_component_kit.utils.g gVar = offerTabbedPageV2.f83104f;
            if (gVar != null) {
                gVar.a();
            }
            j jVar2 = offerTabbedPageV2.f83100a;
            if (jVar2 != null && (aVar = jVar2.f83013g) != null) {
                offerTabbedPageV2.f83104f = new in.swiggy.dls.do_component_kit.utils.g(viewPager2, aVar, false);
            }
        } else {
            offerTabbedPageV2 = this;
        }
        j jVar3 = offerTabbedPageV2.f83100a;
        in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar = jVar3 != null ? jVar3.f83012f : null;
        if (fVar == null) {
            dotIndicator.setVisibility(8);
        } else {
            dotIndicator.setVisibility(0);
            dotIndicator.setDataModel(fVar);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public j m452getDataModel() {
        return this.f83100a;
    }
}
