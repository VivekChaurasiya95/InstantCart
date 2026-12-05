package in.swiggy.dls.do_component_kit.offerwidget.v1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.android.commonsui.bindingadapters.g0;
import in.swiggy.android.commonsui.bindingadapters.h0;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import in.swiggy.dls.common_component_kit.view.dotIndicator.model.f;
import in.swiggy.dls.do_component_kit.databinding.b1;
import in.swiggy.dls.do_component_kit.offerwidget.model.j;
import in.swiggy.dls.do_component_kit.utils.g;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0011\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lin/swiggy/dls/do_component_kit/offerwidget/v1/OfferTabbedPageV1;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/offerwidget/model/j;", "getDataModel", "()Lin/swiggy/dls/do_component_kit/offerwidget/model/j;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/j;)V", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"ViewConstructor"})
public final class OfferTabbedPageV1 extends ConstraintLayout {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f83061g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f83062a;
    public final ViewPager2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DotIndicator f83063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h0 f83064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g0 f83065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g f83066f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfferTabbedPageV1(Context context) {
        super(context);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, OfferTabbedPageV1$binding$1.b);
        aVarO.getClass();
        b1 b1Var = (b1) aVarO;
        this.b = b1Var.f82652c;
        this.f83063c = b1Var.b;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_offer_panel_tabbed_offer_content_height), 1073741824));
    }

    public void setDataModel(@NotNull j model) {
        OfferTabbedPageV1 offerTabbedPageV1;
        in.swiggy.dls.do_component_kit.view.recyclerview.a aVar;
        model.getClass();
        this.f83062a = model;
        h0 h0Var = this.f83064d;
        ViewPager2 viewPager2 = this.b;
        if (h0Var != null) {
            viewPager2.k(h0Var);
        }
        g0 g0Var = this.f83065e;
        if (g0Var != null) {
            viewPager2.k(g0Var);
        }
        j jVar = this.f83062a;
        DotIndicator dotIndicator = this.f83063c;
        if (jVar != null) {
            viewPager2.setAdapter(new in.swiggy.android.dinersone.dineoutHalfCard.e(jVar.f83011e, new Function1() { // from class: in.swiggy.dls.do_component_kit.offerwidget.v1.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Context context = (Context) obj;
                    int i2 = OfferTabbedPageV1.f83061g;
                    context.getClass();
                    return new OfferItemV1(context, new OfferTabbedPageV1$setupPager$adapter$1$1(1, this.f83071a, OfferTabbedPageV1.class, "sendItemClick", "sendItemClick(Ljava/lang/String;)V", 0));
                }
            }, new in.swiggy.android.widget.grid.open.item.v4.compose.a(28)));
            this.f83064d = new h0(dotIndicator, viewPager2);
            offerTabbedPageV1 = this;
            offerTabbedPageV1.f83065e = new g0(2, new OfferTabbedPageV1$setupPager$3(1, offerTabbedPageV1, OfferTabbedPageV1.class, "sendItemImpression", "sendItemImpression(I)V", 0));
            h0 h0Var2 = offerTabbedPageV1.f83064d;
            if (h0Var2 != null) {
                viewPager2.f(h0Var2);
            }
            g0 g0Var2 = offerTabbedPageV1.f83065e;
            if (g0Var2 != null) {
                viewPager2.f(g0Var2);
            }
            g gVar = offerTabbedPageV1.f83066f;
            if (gVar != null) {
                gVar.a();
            }
            j jVar2 = offerTabbedPageV1.f83062a;
            if (jVar2 != null && (aVar = jVar2.f83013g) != null) {
                offerTabbedPageV1.f83066f = new g(viewPager2, aVar, false);
            }
        } else {
            offerTabbedPageV1 = this;
        }
        j jVar3 = offerTabbedPageV1.f83062a;
        f fVar = jVar3 != null ? jVar3.f83012f : null;
        if (fVar == null) {
            dotIndicator.setVisibility(8);
        } else {
            dotIndicator.setVisibility(0);
            dotIndicator.setDataModel(fVar);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public j m447getDataModel() {
        return this.f83062a;
    }
}
