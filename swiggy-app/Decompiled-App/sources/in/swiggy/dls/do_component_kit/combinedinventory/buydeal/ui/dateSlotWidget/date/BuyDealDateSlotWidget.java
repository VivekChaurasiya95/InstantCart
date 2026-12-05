package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.camera.camera2.internal.m;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.h;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.dinersone.dineoutHalfCard.j;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.k;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget_item_textbanner.c;
import in.swiggy.dls.componentkit.menuitem.d0;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.b;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.BuyDealSlotTabLayoutView;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.e;
import in.swiggy.dls.do_component_kit.d;
import in.swiggy.dls.do_component_kit.databinding.f;
import in.swiggy.dls.do_component_kit.g;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004J\u0017\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR(\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010\u000e¨\u0006 "}, d2 = {"Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/ui/dateSlotWidget/date/BuyDealDateSlotWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/dateSlots/e;", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/manager/b;", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/ui/dateSlotWidget/date/adapter/e;", "analyticsDelegate", "", "setAnalyticsImpressionDelegate", "(Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/ui/dateSlotWidget/date/adapter/e;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/dateSlots/e;", "model", "setDataModel", "(Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/dateSlots/e;)V", "Lin/swiggy/android/dls/cardcontainer/a;", "getCardContainerDataModel", "()Lin/swiggy/android/dls/cardcontainer/a;", "", "visibility", "setVisibility", "(I)V", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/ui/dateSlotWidget/BuyDealSlotTabLayoutView;", "c", "Lkotlin/Lazy;", "getBuyDealSlotTabWidget", "()Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/ui/dateSlotWidget/BuyDealSlotTabLayoutView;", "buyDealSlotTabWidget", "value", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/dateSlots/e;", "setModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class BuyDealDateSlotWidget extends ConstraintLayout implements b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f82620f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f82621a;
    public in.swiggy.dls.common_component_kit.util.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final Lazy buyDealSlotTabWidget;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.e model;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f82624e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuyDealDateSlotWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = new in.swiggy.dls.common_component_kit.util.a(context.getResources().getDimensionPixelSize(d.dls_ck_dimen_16dp), 14);
        this.buyDealSlotTabWidget = LazyKt.lazy(new c(this, 12));
        this.f82624e = (f) h.d(LayoutInflater.from(context), g.dls_ck_buy_deal_date_and_slot_widget, this, true, null);
    }

    private final BuyDealSlotTabLayoutView getBuyDealSlotTabWidget() {
        return (BuyDealSlotTabLayoutView) this.buyDealSlotTabWidget.getF87262a();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void setModel(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.e eVar) {
        this.model = eVar;
        if (eVar != null) {
            f fVar = this.f82624e;
            DlsTextView dlsTextView = fVar.E;
            CardContainer cardContainer = fVar.F;
            RecyclerView recyclerView = fVar.w;
            dlsTextView.setText(eVar.f82550a);
            fVar.x.setText(eVar.b);
            fVar.E.setTextColor(eVar.f82551c);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(0);
                marginLayoutParams.setMarginEnd(0);
                setLayoutParams(marginLayoutParams);
            }
            cardContainer.setDataModel(getCardContainerDataModel());
            BuyDealDateSlotWidgetV2 buyDealDateSlotWidgetV2 = (BuyDealDateSlotWidgetV2) this;
            cardContainer.setPadding(cardContainer.getPaddingLeft(), buyDealDateSlotWidgetV2.getResources().getDimensionPixelSize(d.dls_ck_dimen_0dp), cardContainer.getPaddingRight(), buyDealDateSlotWidgetV2.getResources().getDimensionPixelSize(d.dls_ck_dimen_0dp));
            this.b = new in.swiggy.dls.common_component_kit.util.a(buyDealDateSlotWidgetV2.getResources().getDimensionPixelSize(d.dls_ck_dimen_8dp), 6);
            ViewGroup.LayoutParams layoutParams2 = recyclerView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.topMargin = buyDealDateSlotWidgetV2.getResources().getDimensionPixelSize(d.dls_ck_dimen_8dp);
            }
            recyclerView.setLayoutParams(marginLayoutParams2);
            recyclerView.setPadding(buyDealDateSlotWidgetV2.getResources().getDimensionPixelSize(d.dls_ck_dimen_16dp), getPaddingTop(), getPaddingRight(), getPaddingBottom());
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            if (recyclerView.getItemDecorationCount() == 0) {
                recyclerView.h(this.b);
            }
            recyclerView.setAdapter(new j(2, eVar.f82552d));
            recyclerView.l(new in.swiggy.android.widget.clustercard.h(this, 4));
            getBuyDealSlotTabWidget().setOfferTabStyling(eVar.f82555g);
            l(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.b);
        }
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.b
    public final void c0(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar, Integer num) {
        aVar.getClass();
        v0 adapter = this.f82624e.w.getAdapter();
        if (adapter != null) {
            adapter.h();
        }
        l(aVar);
    }

    @NotNull
    public in.swiggy.android.dls.cardcontainer.a getCardContainerDataModel() {
        return new in.swiggy.android.dls.cardcontainer.a(new k(CardThemeColor.COLOR_BACKGROUND_BUTTON_TERTIARY_LOW), new in.swiggy.android.dls.cardcontainer.d(d.dls_ck_dimen_20dp), new in.swiggy.android.dls.cardcontainer.g(d.dls_ck_dimen_0dp), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56);
    }

    public final void l(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar) {
        List<in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b> list;
        f fVar = this.f82624e;
        ShimmerFrameLayout shimmerFrameLayout = fVar.z;
        ShimmerFrameLayout shimmerFrameLayout2 = fVar.z;
        RecyclerView recyclerView = fVar.y;
        DlsTextView dlsTextView = fVar.x;
        shimmerFrameLayout.getClass();
        in.swiggy.android.nux.fragments.b.n0(shimmerFrameLayout, false);
        FrameLayout frameLayout = fVar.C;
        frameLayout.getClass();
        in.swiggy.android.nux.fragments.b.P(frameLayout, false);
        if (aVar == null || (list = aVar.f82518h) == null || !(!list.isEmpty())) {
            dlsTextView.getClass();
            in.swiggy.android.nux.fragments.b.P(dlsTextView, false);
            recyclerView.setAdapter(null);
            in.swiggy.android.nux.fragments.b.P(getBuyDealSlotTabWidget(), false);
        } else {
            dlsTextView.getClass();
            in.swiggy.android.nux.fragments.b.P(dlsTextView, false);
            recyclerView.getClass();
            in.swiggy.android.nux.fragments.b.P(recyclerView, false);
            in.swiggy.android.nux.fragments.b.P(getBuyDealSlotTabWidget(), false);
            if (a.f82625a[in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.s.ordinal()] == 1) {
                DlsTextView dlsTextView2 = fVar.E;
                dlsTextView2.getClass();
                in.swiggy.android.nux.fragments.b.P(dlsTextView2, false);
                recyclerView.getClass();
                in.swiggy.android.nux.fragments.b.P(recyclerView, false);
                RecyclerView recyclerView2 = fVar.w;
                recyclerView2.getClass();
                in.swiggy.android.nux.fragments.b.P(recyclerView2, false);
                dlsTextView.getClass();
                in.swiggy.android.nux.fragments.b.P(dlsTextView, false);
                getBuyDealSlotTabWidget().setDataModel(list);
                in.swiggy.android.nux.fragments.b.n0(getBuyDealSlotTabWidget(), false);
                shimmerFrameLayout2.getClass();
                in.swiggy.android.nux.fragments.b.P(shimmerFrameLayout2, false);
            } else {
                recyclerView.getClass();
                in.swiggy.android.nux.fragments.b.P(recyclerView, false);
                dlsTextView.getClass();
                in.swiggy.android.nux.fragments.b.P(dlsTextView, false);
                getBuyDealSlotTabWidget().setDataModel(list);
                in.swiggy.android.nux.fragments.b.n0(getBuyDealSlotTabWidget(), false);
                shimmerFrameLayout2.getClass();
                in.swiggy.android.nux.fragments.b.P(shimmerFrameLayout2, false);
            }
        }
        if (aVar != null && aVar.f82522l) {
            frameLayout.getClass();
            in.swiggy.android.nux.fragments.b.n0(frameLayout, false);
            shimmerFrameLayout2.getClass();
            in.swiggy.android.nux.fragments.b.P(shimmerFrameLayout2, false);
        }
        fVar.D.w.setOnClickListener(new d0(9, aVar, this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.a(this);
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.p = this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82593j.remove(this);
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.p = null;
    }

    public final void setAnalyticsImpressionDelegate(e analyticsDelegate) {
        this.f82621a = analyticsDelegate;
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.e model) {
        model.getClass();
        setModel(model);
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        if (visibility == 8) {
            getLayoutParams().height = 0;
        } else {
            getLayoutParams().height = -2;
            Integer num = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.q;
            if (num != null) {
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.q = null;
            } else {
                num = null;
            }
            if (num != null) {
                this.f82624e.w.post(new m(this, num.intValue(), 12));
            }
        }
        requestLayout();
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.e m429getDataModel() {
        return this.model;
    }
}
