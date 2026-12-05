package in.swiggy.dls.do_component_kit.offerwidget.v3;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.q;
import androidx.viewpager2.widget.ViewPager2;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commonsui.bindingadapters.g0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.l;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import in.swiggy.dls.do_component_kit.databinding.q0;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lin/swiggy/dls/do_component_kit/offerwidget/v3/DigitalMenuOfferPanelV3;", "Landroid/widget/LinearLayout;", "", "Lin/swiggy/dls/do_component_kit/offerwidget/model/e;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/dls/do_component_kit/offerwidget/model/g;", "segment", "", "setupTitleOffers", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/g;)V", "setupAddonOffers", "", "marginPx", "setDotIndicatorBottomMargin", "(I)V", "setupFooter", "getDataModel", "()Lin/swiggy/dls/do_component_kit/offerwidget/model/e;", "model", "setDataModel", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/e;)V", "Lin/swiggy/dls/do_component_kit/offerwidget/v3/i;", "getAddonContentViewIds", "()Lin/swiggy/dls/do_component_kit/offerwidget/v3/i;", "addonContentViewIds", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DigitalMenuOfferPanelV3 extends LinearLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f83132f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.dls.do_component_kit.offerwidget.model.e f83133a;
    public final q0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.viewpager2.widget.j f83134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g0 f83135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.dls.do_component_kit.utils.g f83136e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DigitalMenuOfferPanelV3(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = (q0) androidx.databinding.h.d(LayoutInflater.from(context), in.swiggy.dls.do_component_kit.g.dls_ck_layout_digital_menu_offer_panvel_v3, this, true, null);
    }

    public static boolean a(in.swiggy.dls.do_component_kit.offerwidget.model.g gVar) {
        in.swiggy.dls.do_component_kit.offerwidget.model.j jVar;
        in.swiggy.dls.do_component_kit.offerwidget.model.j jVar2 = gVar.f82990h;
        return (jVar2 != null && (jVar2.f83011e.isEmpty() ^ true)) || ((jVar = gVar.f82991i) != null && (jVar.f83011e.isEmpty() ^ true));
    }

    private final i getAddonContentViewIds() {
        q0 q0Var = this.b;
        return new i(q0Var.E.getId(), q0Var.D.getId(), q0Var.y.getId());
    }

    private final void setDotIndicatorBottomMargin(int marginPx) {
        DotIndicator dotIndicator = this.b.F;
        dotIndicator.getClass();
        ViewGroup.LayoutParams layoutParams = dotIndicator.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = marginPx;
        dotIndicator.setLayoutParams(marginLayoutParams);
    }

    private final void setupAddonOffers(in.swiggy.dls.do_component_kit.offerwidget.model.g segment) {
        in.swiggy.dls.do_component_kit.view.recyclerview.a aVar;
        in.swiggy.dls.do_component_kit.view.recyclerview.a aVar2;
        q0 q0Var = this.b;
        ViewPager2 viewPager2 = q0Var.C;
        DineCashOfferItem dineCashOfferItem = q0Var.E;
        DotIndicator dotIndicator = q0Var.F;
        ViewPager2 viewPager3 = q0Var.C;
        ConstraintLayout constraintLayout = q0Var.x;
        viewPager2.getClass();
        androidx.viewpager2.widget.j jVar = this.f83134c;
        g0 g0Var = this.f83135d;
        if (jVar != null) {
            viewPager2.k(jVar);
        }
        if (g0Var != null) {
            viewPager2.k(g0Var);
        }
        in.swiggy.dls.do_component_kit.offerwidget.model.j jVar2 = segment.f82990h;
        if (jVar2 == null || jVar2.f83011e.isEmpty()) {
            jVar2 = null;
        }
        in.swiggy.dls.do_component_kit.offerwidget.model.j jVar3 = segment.f82991i;
        if (jVar3 == null || jVar3.f83011e.isEmpty()) {
            jVar3 = null;
        }
        ArcCardView arcCardView = q0Var.B;
        arcCardView.getClass();
        arcCardView.setVisibility((jVar3 == null && jVar2 == null) ? 8 : 0);
        if (jVar3 == null && jVar2 == null) {
            in.swiggy.dls.do_component_kit.utils.g gVar = this.f83136e;
            if (gVar != null) {
                gVar.a();
            }
            viewPager3.setAdapter(null);
            dotIndicator.setVisibility(8);
            return;
        }
        if (jVar3 != null && jVar2 != null) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_4dp);
            constraintLayout.getClass();
            constraintLayout.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
            constraintLayout.getClass();
            in.swiggy.android.notificationkit.processors.b.i(constraintLayout, getAddonContentViewIds());
            setDotIndicatorBottomMargin(dimensionPixelSize);
            dineCashOfferItem.l(false);
            dineCashOfferItem.f83147g.setBackgroundResource(in.swiggy.dls.do_component_kit.e.dls_ck_background_primary_border_corner_12dp);
            viewPager3.getClass();
            dotIndicator.getClass();
            j jVarK = in.swiggy.android.notificationkit.processors.b.k(viewPager3, jVar2, segment, false, dotIndicator);
            androidx.viewpager2.widget.j jVar4 = jVarK.f83186a;
            this.f83134c = jVar4;
            this.f83135d = jVarK.b;
            if (jVar4 != null) {
                q0Var.C.f(jVar4);
            }
            g0 g0Var2 = this.f83135d;
            if (g0Var2 != null) {
                q0Var.C.f(g0Var2);
            }
            in.swiggy.dls.do_component_kit.utils.g gVar2 = this.f83136e;
            Context context = getContext();
            context.getClass();
            if (gVar2 != null) {
                gVar2.a();
            }
            if (!in.swiggy.android.widget.instamart.grid.di.a.p(context) && (aVar2 = jVar2.f83013g) != null) {
                this.f83136e = new in.swiggy.dls.do_component_kit.utils.g(viewPager3, aVar2, true);
            }
        } else if (jVar3 != null) {
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_4dp);
            constraintLayout.getClass();
            constraintLayout.setPadding(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
            constraintLayout.getClass();
            i addonContentViewIds = getAddonContentViewIds();
            addonContentViewIds.getClass();
            q qVar = new q();
            qVar.g(constraintLayout);
            int i2 = addonContentViewIds.f83184a;
            qVar.x(i2, 0);
            qVar.x(addonContentViewIds.b, 8);
            qVar.x(addonContentViewIds.f83185c, 8);
            qVar.h(i2, 6, 0, 6);
            qVar.h(i2, 7, 0, 7);
            qVar.b(constraintLayout);
            dineCashOfferItem.l(true);
            dineCashOfferItem.f83147g.setBackgroundResource(in.swiggy.dls.do_component_kit.e.dls_ck_background_primary_border_corner_12dp);
        } else if (jVar2 != null) {
            int dimensionPixelSize3 = getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_4dp);
            constraintLayout.getClass();
            constraintLayout.setPadding(dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3);
            constraintLayout.getClass();
            in.swiggy.android.notificationkit.processors.b.h(constraintLayout, getAddonContentViewIds());
            setDotIndicatorBottomMargin(0);
            viewPager3.getClass();
            dotIndicator.getClass();
            j jVarK2 = in.swiggy.android.notificationkit.processors.b.k(viewPager3, jVar2, segment, true, dotIndicator);
            androidx.viewpager2.widget.j jVar5 = jVarK2.f83186a;
            this.f83134c = jVar5;
            this.f83135d = jVarK2.b;
            if (jVar5 != null) {
                q0Var.C.f(jVar5);
            }
            g0 g0Var3 = this.f83135d;
            if (g0Var3 != null) {
                q0Var.C.f(g0Var3);
            }
            in.swiggy.dls.do_component_kit.utils.g gVar3 = this.f83136e;
            Context context2 = getContext();
            context2.getClass();
            if (gVar3 != null) {
                gVar3.a();
            }
            if (!in.swiggy.android.widget.instamart.grid.di.a.p(context2) && (aVar = jVar2.f83013g) != null) {
                this.f83136e = new in.swiggy.dls.do_component_kit.utils.g(viewPager3, aVar, true);
            }
        }
        if (jVar3 != null) {
            dineCashOfferItem.getClass();
            dineCashOfferItem.post(new in.swiggy.dls.componentkit.combinedinventory.paymodal.ui.a(3, dineCashOfferItem, jVar3, segment));
        }
    }

    private final void setupFooter(in.swiggy.dls.do_component_kit.offerwidget.model.g segment) {
        in.swiggy.dls.do_component_kit.offerwidget.model.b bVar = segment.f82993k;
        q0 q0Var = this.b;
        ConstraintLayout constraintLayout = q0Var.z;
        DlsTextView dlsTextView = q0Var.A;
        DlsTextView dlsTextView2 = q0Var.I;
        constraintLayout.getClass();
        int i2 = 8;
        constraintLayout.setVisibility(bVar != null ? 0 : 8);
        if (bVar == null) {
            dlsTextView2.setOnClickListener(null);
            return;
        }
        String str = bVar.f82952a;
        dlsTextView.setText(str);
        dlsTextView.getClass();
        dlsTextView.setVisibility(!StringsKt.T(str) ? 0 : 8);
        TextStyleV2 textStyleV2 = bVar.f82956f;
        if (textStyleV2 != null) {
            dlsTextView.setTextStyleV2(textStyleV2);
        }
        final in.swiggy.dls.componentkit.deals.datamodels.a aVar = bVar.b;
        String str2 = aVar != null ? aVar.f80840a : null;
        if (str2 == null) {
            str2 = "";
        }
        dlsTextView2.setText(str2);
        dlsTextView2.getClass();
        if (aVar != null && !StringsKt.T(aVar.f80840a)) {
            i2 = 0;
        }
        dlsTextView2.setVisibility(i2);
        dlsTextView2.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.do_component_kit.offerwidget.v3.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = DigitalMenuOfferPanelV3.f83132f;
                in.swiggy.dls.componentkit.deals.datamodels.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.f80842d.invoke();
                }
            }
        });
        l lVar = bVar.f82953c;
        if (lVar != null) {
            q0Var.z.setPadding((int) androidx.compose.ui.contentcapture.b.c(lVar.f79671a, getContext()), (int) androidx.compose.ui.contentcapture.b.c(lVar.b, getContext()), (int) androidx.compose.ui.contentcapture.b.c(lVar.f79672c, getContext()), (int) androidx.compose.ui.contentcapture.b.c(lVar.f79673d, getContext()));
        }
    }

    private final void setupTitleOffers(in.swiggy.dls.do_component_kit.offerwidget.model.g segment) {
        in.swiggy.dls.do_component_kit.offerwidget.model.j jVarC = c(segment);
        boolean z = jVarC != null;
        q0 q0Var = this.b;
        ConstraintLayout constraintLayout = q0Var.H;
        constraintLayout.getClass();
        constraintLayout.setVisibility(z ? 0 : 8);
        ArcCardView arcCardView = q0Var.J;
        arcCardView.getClass();
        arcCardView.setVisibility(z ? 0 : 8);
        ImageButton imageButton = q0Var.w;
        imageButton.getClass();
        imageButton.setVisibility((z && a(segment)) ? 0 : 8);
        if (jVarC == null) {
            return;
        }
        q0Var.K.setDataModel(jVarC);
    }

    public final void b(View view, l lVar) {
        Context context = getContext();
        context.getClass();
        view.getClass();
        lVar.getClass();
        context.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins((int) androidx.compose.ui.contentcapture.b.c(lVar.f79671a, context), (int) androidx.compose.ui.contentcapture.b.c(lVar.b, context), (int) androidx.compose.ui.contentcapture.b.c(lVar.f79672c, context), (int) androidx.compose.ui.contentcapture.b.c(lVar.f79673d, context));
        view.setLayoutParams(marginLayoutParams);
    }

    public final in.swiggy.dls.do_component_kit.offerwidget.model.j c(in.swiggy.dls.do_component_kit.offerwidget.model.g gVar) {
        Object obj;
        Object next;
        Iterator it = gVar.f82986d.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            in.swiggy.dls.do_component_kit.offerwidget.model.j jVar = (in.swiggy.dls.do_component_kit.offerwidget.model.j) next;
            in.swiggy.dls.do_component_kit.offerwidget.model.e eVar = this.f83133a;
            if (eVar != null && ((Boolean) eVar.f82979h.invoke(jVar.b)).booleanValue() && !jVar.f83011e.isEmpty()) {
                break;
            }
        }
        in.swiggy.dls.do_component_kit.offerwidget.model.j jVar2 = (in.swiggy.dls.do_component_kit.offerwidget.model.j) next;
        if (jVar2 != null) {
            return jVar2;
        }
        for (Object obj2 : gVar.f82986d) {
            if (!((in.swiggy.dls.do_component_kit.offerwidget.model.j) obj2).f83011e.isEmpty()) {
                obj = obj2;
                break;
            }
        }
        return (in.swiggy.dls.do_component_kit.offerwidget.model.j) obj;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g0 g0Var = this.f83135d;
        q0 q0Var = this.b;
        if (g0Var != null) {
            q0Var.C.k(g0Var);
        }
        androidx.viewpager2.widget.j jVar = this.f83134c;
        if (jVar != null) {
            q0Var.C.k(jVar);
        }
        in.swiggy.dls.do_component_kit.utils.g gVar = this.f83136e;
        if (gVar != null) {
            gVar.a();
        }
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.offerwidget.model.e model) {
        in.swiggy.dls.do_component_kit.offerwidget.model.f fVar;
        l lVar;
        model.getClass();
        this.f83133a = model;
        l lVar2 = model.f82974c;
        if (lVar2 != null) {
            b(this, lVar2);
        }
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar = this.f83133a;
        q0 q0Var = this.b;
        if (eVar != null && (fVar = eVar.f82975d) != null && (lVar = fVar.f82982a) != null) {
            DlsTextView dlsTextView = q0Var.G;
            dlsTextView.getClass();
            b(dlsTextView, lVar);
        }
        in.swiggy.dls.do_component_kit.offerwidget.model.g gVar = (in.swiggy.dls.do_component_kit.offerwidget.model.g) CollectionsKt.firstOrNull(model.f82973a);
        if (gVar == null) {
            return;
        }
        q0Var.G.setText(gVar.b);
        DineCashOfferItem dineCashOfferItem = q0Var.E;
        in.swiggy.dls.do_component_kit.offerwidget.model.j jVar = gVar.f82991i;
        dineCashOfferItem.setDataModel(jVar != null ? (in.swiggy.dls.do_component_kit.offerwidget.model.d) CollectionsKt.firstOrNull(jVar.f83011e) : null);
        model.f82981j = new f(this, 2);
        setupTitleOffers(gVar);
        setupAddonOffers(gVar);
        setupFooter(gVar);
        int color = Color.parseColor("#F4F4F8");
        float fC = androidx.compose.ui.contentcapture.b.c(12.0f, getContext());
        boolean z = c(gVar) != null && a(gVar);
        float fC2 = z ? androidx.compose.ui.contentcapture.b.c(13.0f, getContext()) : 0.0f;
        float fC3 = z ? androidx.compose.ui.contentcapture.b.c(10.0f, getContext()) : 0.0f;
        ArcCardView arcCardView = q0Var.J;
        arcCardView.setCornerRadius(fC);
        arcCardView.setBackgroundColor(color);
        arcCardView.setNotchPosition(1);
        arcCardView.setNotchRadiusX(fC2);
        arcCardView.setNotchRadiusY(fC3);
        arcCardView.setBorderWidth(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        ArcCardView arcCardView2 = q0Var.B;
        arcCardView2.setCornerRadius(fC);
        arcCardView2.setBackgroundColor(color);
        arcCardView2.setNotchPosition(0);
        arcCardView2.setNotchRadiusX(fC2);
        arcCardView2.setNotchRadiusY(fC3);
        arcCardView2.setBorderWidth(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        gVar.f82992j.invoke(gVar.f82984a);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.offerwidget.model.e m455getDataModel() {
        return this.f83133a;
    }
}
