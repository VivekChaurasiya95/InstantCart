package in.swiggy.dls.do_component_kit.offerwidget.v3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.android.commonsui.bindingadapters.g0;
import in.swiggy.android.commonsui.bindingadapters.h0;
import in.swiggy.android.nux.databinding.a0;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import in.swiggy.dls.do_component_kit.databinding.d1;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0011\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lin/swiggy/dls/do_component_kit/offerwidget/v3/OfferTabbedPageV3;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/offerwidget/model/j;", "getDataModel", "()Lin/swiggy/dls/do_component_kit/offerwidget/model/j;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/j;)V", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"ViewConstructor"})
public final class OfferTabbedPageV3 extends ConstraintLayout {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f83166j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.dls.do_component_kit.offerwidget.model.j f83167a;
    public final d1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewPager2 f83168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DotIndicator f83169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h0 f83170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g0 f83171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.viewpager2.adapter.e f83172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.dls.do_component_kit.utils.g f83173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a0 f83174i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfferTabbedPageV3(Context context) {
        super(context);
        context.getClass();
        d1 d1Var = (d1) androidx.databinding.h.d(LayoutInflater.from(context), in.swiggy.dls.do_component_kit.g.dls_ck_layout_tabbed_offer_page_v3, this, true, null);
        this.b = d1Var;
        ViewPager2 viewPager2 = d1Var.y;
        viewPager2.getClass();
        this.f83168c = viewPager2;
        DotIndicator dotIndicator = d1Var.w;
        dotIndicator.getClass();
        this.f83169d = dotIndicator;
        this.f83174i = new a0(this, 17);
    }

    public final void l(int i2) {
        in.swiggy.dls.do_component_kit.offerwidget.model.j jVar = this.f83167a;
        in.swiggy.android.dls.imageloading.e eVar = jVar != null ? (in.swiggy.android.dls.imageloading.e) CollectionsKt.W(i2, jVar.f83014h) : null;
        ImageView imageView = this.b.x;
        imageView.getClass();
        if (eVar != null) {
            String str = eVar.f45173a;
            if (str.length() > 0) {
                imageView.setVisibility(0);
                eVar.f45174c.a(eVar.b.b(getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_108dp), -1, str), imageView, this.f83174i);
                return;
            }
        }
        imageView.setVisibility(8);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_offer_panel_tabbed_offer_content_height_v3), 1073741824));
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.offerwidget.model.j model) {
        OfferTabbedPageV3 offerTabbedPageV3;
        in.swiggy.dls.do_component_kit.view.recyclerview.a aVar;
        model.getClass();
        this.f83167a = model;
        h0 h0Var = this.f83170e;
        ViewPager2 viewPager2 = this.f83168c;
        if (h0Var != null) {
            viewPager2.k(h0Var);
        }
        g0 g0Var = this.f83171f;
        if (g0Var != null) {
            viewPager2.k(g0Var);
        }
        androidx.viewpager2.adapter.e eVar = this.f83172g;
        if (eVar != null) {
            viewPager2.k(eVar);
        }
        in.swiggy.dls.do_component_kit.offerwidget.model.j jVar = this.f83167a;
        byte b = 0;
        DotIndicator dotIndicator = this.f83169d;
        if (jVar != null) {
            int i2 = 6;
            viewPager2.setAdapter(new in.swiggy.android.dinersone.dineoutHalfCard.e(jVar.f83011e, new b(this, 3), new in.swiggy.dls.do_component_kit.offerwidget.v2.c(b, i2)));
            this.f83170e = new h0(dotIndicator, viewPager2);
            offerTabbedPageV3 = this;
            offerTabbedPageV3.f83171f = new g0(2, new OfferTabbedPageV3$setupPager$4(1, offerTabbedPageV3, OfferTabbedPageV3.class, "sendItemImpression", "sendItemImpression(I)V", 0));
            offerTabbedPageV3.f83172g = new androidx.viewpager2.adapter.e(offerTabbedPageV3, i2);
            h0 h0Var2 = offerTabbedPageV3.f83170e;
            if (h0Var2 != null) {
                viewPager2.f(h0Var2);
            }
            g0 g0Var2 = offerTabbedPageV3.f83171f;
            if (g0Var2 != null) {
                viewPager2.f(g0Var2);
            }
            androidx.viewpager2.adapter.e eVar2 = offerTabbedPageV3.f83172g;
            if (eVar2 != null) {
                viewPager2.f(eVar2);
            }
            offerTabbedPageV3.l(0);
            in.swiggy.dls.do_component_kit.utils.g gVar = offerTabbedPageV3.f83173h;
            if (gVar != null) {
                gVar.a();
            }
            in.swiggy.dls.do_component_kit.offerwidget.model.j jVar2 = offerTabbedPageV3.f83167a;
            if (jVar2 != null && (aVar = jVar2.f83013g) != null) {
                offerTabbedPageV3.f83173h = new in.swiggy.dls.do_component_kit.utils.g(viewPager2, aVar, true);
            }
        } else {
            offerTabbedPageV3 = this;
        }
        in.swiggy.dls.do_component_kit.offerwidget.model.j jVar3 = offerTabbedPageV3.f83167a;
        in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar = jVar3 != null ? jVar3.f83012f : null;
        if (fVar == null) {
            dotIndicator.setVisibility(4);
        } else {
            dotIndicator.setVisibility(0);
            dotIndicator.setDataModel(fVar);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.offerwidget.model.j m461getDataModel() {
        return this.f83167a;
    }
}
