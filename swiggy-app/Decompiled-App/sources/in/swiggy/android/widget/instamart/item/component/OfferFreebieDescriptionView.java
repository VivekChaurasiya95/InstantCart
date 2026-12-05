package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/OfferFreebieDescriptionView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/n0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/dls/im/componentkit/models/j;", "dataModel", "", "setVariantTag", "(Lin/swiggy/dls/im/componentkit/models/j;)V", "", "actualPrice", "setFreePrice", "(Ljava/lang/String;)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/n0;", "model", "setDataModel", "(Lin/swiggy/dls/im/componentkit/items/n0;)V", "Lin/swiggy/android/widget/instamart/item/component/h;", "c", "Lkotlin/Lazy;", "getCustomViewPool", "()Lin/swiggy/android/widget/instamart/item/component/h;", "customViewPool", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferFreebieDescriptionView extends ConstraintLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f73818d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.databinding.h f73819a;
    public in.swiggy.dls.im.componentkit.items.n0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public final Lazy customViewPool;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfferFreebieDescriptionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.customViewPool = LazyKt.lazy(new in.swiggy.android.commons.utils.z(context, 13));
        View.inflate(context, in.swiggy.android.widget_instamart_item.f.im_ck_offer_freebie_description, this);
        int i2 = in.swiggy.android.widget_instamart_item.e.free_price_container;
        View viewU = com.facebook.appevents.c.u(this, i2);
        if (viewU != null) {
            int i3 = in.swiggy.android.widget_instamart_item.e.free_label;
            DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewU, i3);
            if (dlsTextView != null) {
                i3 = in.swiggy.android.widget_instamart_item.e.slashed_price;
                DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(viewU, i3);
                if (dlsStrikethroughTextView != null) {
                    in.swiggy.android.clusterwidget.databinding.g gVar = new in.swiggy.android.clusterwidget.databinding.g((LinearLayout) viewU, dlsTextView, dlsStrikethroughTextView, 4);
                    i2 = in.swiggy.android.widget_instamart_item.e.item_description;
                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                    if (dlsTextView2 != null) {
                        i2 = in.swiggy.android.widget_instamart_item.e.variant_quantity_tags;
                        SwiggyFlowView swiggyFlowView = (SwiggyFlowView) com.facebook.appevents.c.u(this, i2);
                        if (swiggyFlowView != null) {
                            this.f73819a = new in.swiggy.android.dls.databinding.h(this, gVar, dlsTextView2, swiggyFlowView, 3);
                            return;
                        }
                    }
                }
            }
            com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewU.getResources().getResourceName(i3)));
            throw null;
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        throw null;
    }

    private final h getCustomViewPool() {
        return (h) this.customViewPool.getF87262a();
    }

    private final void setFreePrice(String actualPrice) {
        if (actualPrice == null || StringsKt.T(actualPrice)) {
            actualPrice = null;
        }
        in.swiggy.android.dls.databinding.h hVar = this.f73819a;
        in.swiggy.android.clusterwidget.databinding.g gVar = (in.swiggy.android.clusterwidget.databinding.g) hVar.f44996e;
        in.swiggy.android.clusterwidget.databinding.g gVar2 = (in.swiggy.android.clusterwidget.databinding.g) hVar.f44996e;
        ((LinearLayout) gVar.b).setVisibility(actualPrice != null ? 0 : 8);
        ((DlsStrikethroughTextView) gVar2.f31142d).setText(actualPrice);
        ((DlsTextView) gVar2.f31141c).setTextColor(getContext().getColor(in.swiggy.android.widget_instamart_item.b.im_ck_offer_freebie_label));
    }

    private final void setVariantTag(in.swiggy.dls.im.componentkit.models.j dataModel) {
        in.swiggy.android.dls.databinding.h hVar = this.f73819a;
        if (dataModel == null || dataModel.f84229a.isEmpty()) {
            ((SwiggyFlowView) hVar.f44994c).setVisibility(8);
            ((SwiggyFlowView) hVar.f44994c).setDataModel(null);
            return;
        }
        SwiggyFlowView swiggyFlowView = (SwiggyFlowView) hVar.f44994c;
        SwiggyFlowView swiggyFlowView2 = (SwiggyFlowView) hVar.f44994c;
        swiggyFlowView.setVisibility(0);
        swiggyFlowView2.setSharedViewPool(getCustomViewPool());
        swiggyFlowView2.setDataModel(dataModel);
    }

    public void setDataModel(@NotNull in.swiggy.dls.im.componentkit.items.n0 model) {
        model.getClass();
        this.b = model;
        Function0 function0 = model.y;
        in.swiggy.dls.im.componentkit.items.e eVar = function0 != null ? (in.swiggy.dls.im.componentkit.items.e) function0.invoke() : null;
        setVariantTag(model.e0);
        setFreePrice(model.f83921k);
        String str = model.f83918h;
        TextStyleV2 textStyleV2 = eVar != null ? eVar.f83804a : null;
        in.swiggy.android.dls.databinding.h hVar = this.f73819a;
        in.swiggy.android.instamart.utils.b.h((DlsTextView) hVar.b, str, textStyleV2, null);
        float f2 = model.f83923m ? 1.0f : 0.5f;
        ((SwiggyFlowView) hVar.f44994c).setAlpha(f2);
        ((LinearLayout) ((in.swiggy.android.clusterwidget.databinding.g) hVar.f44996e).b).setAlpha(f2);
        ((DlsTextView) hVar.b).setAlpha(f2);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.im.componentkit.items.n0 m328getDataModel() {
        return this.b;
    }

    public /* synthetic */ OfferFreebieDescriptionView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
