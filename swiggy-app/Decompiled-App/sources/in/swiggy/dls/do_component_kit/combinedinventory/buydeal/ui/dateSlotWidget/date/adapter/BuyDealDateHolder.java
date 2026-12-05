package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.compose.ui.platform.q;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.x0;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.k;
import in.swiggy.android.dls.cardcontainer.l;
import in.swiggy.android.dls.cardcontainer.p;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.do_component_kit.databinding.e0;
import in.swiggy.dls.do_component_kit.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B\u0019\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R(\u0010\r\u001a\u0004\u0018\u00010\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, d2 = {"Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/ui/dateSlotWidget/date/adapter/BuyDealDateHolder;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/dateSlots/a;", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/manager/c;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/dateSlots/a;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/dateSlots/a;)V", "value", "a", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/dateSlots/a;", "setModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BuyDealDateHolder extends ConstraintLayout implements in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a model;
    public final e0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuyDealDateHolder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82592i.add(this);
        this.b = (e0) androidx.databinding.h.d(LayoutInflater.from(context), in.swiggy.dls.do_component_kit.g.dls_ck_item_buydeal_date, this, true, null);
    }

    private final void setModel(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar) {
        this.model = aVar;
        if (aVar != null) {
            l();
            e0 e0Var = this.b;
            DlsTextView dlsTextView = e0Var.x;
            CardContainer cardContainer = e0Var.w;
            DlsTextView dlsTextView2 = e0Var.A;
            String str = aVar.b;
            String str2 = aVar.f82513c;
            dlsTextView.setText(str);
            e0Var.y.setText(aVar.f82512a);
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.d dVar = aVar.f82517g.f82556a;
            TextColor textColor = dVar.f82546e;
            if (textColor != null) {
                dlsTextView2.setTextColor(textColor);
            }
            CardThemeColor cardThemeColor = dVar.f82547f;
            cardContainer.setDataModel(new in.swiggy.android.dls.cardcontainer.a(l.b, new in.swiggy.android.dls.cardcontainer.d(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_10dp), new in.swiggy.android.dls.cardcontainer.g(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_1dp), cardThemeColor, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
            TextColor textColor2 = dVar.f82546e;
            if (textColor2 != null) {
                dlsTextView2.setTextColor(textColor2);
            }
            if (str2 == null || str2.length() == 0) {
                dlsTextView2.setVisibility(8);
                cardContainer.setVisibility(4);
            } else {
                dlsTextView2.setVisibility(0);
                cardContainer.setVisibility(0);
                dlsTextView2.setText(str2);
            }
            m();
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0058  */
    public final void l() {
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.d dVar;
        p kVar;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar = this.model;
        if (aVar != null) {
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.f fVar = aVar.f82517g;
            String str = aVar.b;
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.b;
            if (Intrinsics.e(aVar2 != null ? aVar2.b : null, str)) {
                dVar = fVar.f82556a;
            } else {
                dVar = aVar.f82514d <= 0 ? fVar.f82557c : fVar.b;
            }
            e0 e0Var = this.b;
            CardContainer cardContainer = e0Var.z;
            DlsTextView dlsTextView = e0Var.y;
            DlsTextView dlsTextView2 = e0Var.x;
            CardThemeColor cardThemeColor = dVar.b;
            in.swiggy.android.dls.cardcontainer.d dVar2 = new in.swiggy.android.dls.cardcontainer.d(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp);
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar3 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.b;
            if (Intrinsics.e(aVar3 != null ? aVar3.b : null, str)) {
                Context context = getContext();
                context.getClass();
                if (in.swiggy.android.widget.instamart.grid.di.a.p(context)) {
                    kVar = new k(CardThemeColor.COLOR_POSITIVE, 3.0f);
                } else {
                    kVar = dVar.f82543a;
                }
            } else {
                kVar = dVar.f82543a;
            }
            cardContainer.setDataModel(new in.swiggy.android.dls.cardcontainer.a(kVar, dVar2, in.swiggy.android.dls.cardcontainer.h.f44054a, cardThemeColor, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
            dlsTextView2.setTextColor(dVar.f82544c);
            dlsTextView.setTextColor(dVar.f82545d);
            CardContainer cardContainer2 = e0Var.z;
            CardContainer cardContainer3 = e0Var.w;
            ViewGroup.LayoutParams layoutParams = cardContainer2.getLayoutParams();
            layoutParams.width = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_70dp);
            layoutParams.height = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_60dp);
            ViewGroup.LayoutParams layoutParams2 = cardContainer3.getLayoutParams();
            layoutParams2.width = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_45dp);
            layoutParams2.height = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_18dp);
            cardContainer3.setTranslationY(-getContext().getResources().getDimension(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_5dp));
            dlsTextView2.setTextStyleV2(TextStyleV2.BODY1_NEUTRAL_MEDIUM);
            dlsTextView.setTextStyleV2(TextStyleV2.OVERLINE_NEUTRAL_MEDIUM);
            ViewGroup.LayoutParams layoutParams3 = dlsTextView2.getLayoutParams();
            if (layoutParams3 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams3;
            ((ViewGroup.MarginLayoutParams) eVar).topMargin = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_12dp);
            dlsTextView2.setLayoutParams(eVar);
            ViewGroup.LayoutParams layoutParams4 = dlsTextView.getLayoutParams();
            if (layoutParams4 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) layoutParams4;
            ((ViewGroup.MarginLayoutParams) eVar2).topMargin = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_2dp);
            ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_10dp);
            dlsTextView.setLayoutParams(eVar2);
        }
    }

    public final void m() {
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar = this.model;
        if (aVar != null) {
            String string = getContext().getString(j.dls_ck_selected_date_display_content_dec, aVar.f82512a, aVar.b, aVar.f82513c);
            string.getClass();
            Context context = getContext();
            context.getClass();
            boolean zP = in.swiggy.android.widget.instamart.grid.di.a.p(context);
            setClickable(true);
            if (zP) {
                setFocusable(true);
                setFocusableInTouchMode(true);
            } else {
                setFocusable(false);
                setFocusableInTouchMode(false);
            }
            x0.o(this, new q(4, aVar, string, this));
        }
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.c
    public final void p0(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar) {
        aVar.getClass();
        l();
        m();
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a model) {
        model.getClass();
        setModel(model);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a m430getDataModel() {
        return this.model;
    }
}
