package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.items.DiscountRibbon;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u0019\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0012J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b!\u0010 J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\"¢\u0006\u0004\b\u0015\u0010#R\u0014\u0010'\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/YGTIV2Component;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/n0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "inStock", "", "setAvailable", "(Z)V", "", "price", "setActualPrice", "(Ljava/lang/String;)V", "setFinalPrice", "quantity", "setQuantity", FirebaseAnalytics.Param.DISCOUNT, "setDiscount", "Lin/swiggy/android/dls/addbutton/g;", "addButtonDataModel", "setDataModels", "(Lin/swiggy/android/dls/addbutton/g;)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/n0;", "model", "setDataModel", "(Lin/swiggy/dls/im/componentkit/items/n0;)V", "setUpdatedDataModel", "", "(I)V", "Lin/swiggy/android/dls/imagecard/ImageCard;", "getImageCard", "()Lin/swiggy/android/dls/imagecard/ImageCard;", "imageCard", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class YGTIV2Component extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Haptic f73873a;
    public final in.swiggy.android.widget_instamart_item.databinding.e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.dls.im.componentkit.items.n0 f73874c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YGTIV2Component(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        Haptic haptic = Haptic.Weak;
        this.f73873a = haptic;
        this.f73873a = kotlin.jvm.internal.m.v(context, attributeSet, haptic);
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, YGTIV2Component$binding$1.b);
        aVarO.getClass();
        this.b = (in.swiggy.android.widget_instamart_item.databinding.e0) aVarO;
    }

    private final ImageCard getImageCard() {
        return this.b.f79072e;
    }

    private final void setActualPrice(String price) {
        DlsStrikethroughTextView dlsStrikethroughTextView = this.b.b;
        if (price == null) {
            price = "";
        }
        dlsStrikethroughTextView.setText(price);
    }

    private final void setAvailable(boolean inStock) {
        this.b.f79070c.setVisibility(inStock ? 0 : 8);
    }

    private final void setDataModels(in.swiggy.android.dls.addbutton.g addButtonDataModel) {
        in.swiggy.android.widget_instamart_item.databinding.e0 e0Var = this.b;
        e0Var.f79073f.setDataModel(new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.dls.cardcontainer.n.b, in.swiggy.android.dls.cardcontainer.f.n, in.swiggy.android.dls.cardcontainer.h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56));
        e0Var.f79070c.setDataModel(addButtonDataModel);
    }

    private final void setDiscount(String discount) {
        in.swiggy.android.widget_instamart_item.databinding.e0 e0Var = this.b;
        if (discount == null || discount.length() == 0) {
            e0Var.f79075h.setVisibility(8);
            e0Var.f79074g.setVisibility(8);
            return;
        }
        DiscountRibbon discountRibbon = e0Var.f79075h;
        DlsTextView dlsTextView = e0Var.f79074g;
        discountRibbon.setVisibility(0);
        dlsTextView.setVisibility(0);
        dlsTextView.setText(discount);
    }

    private final void setFinalPrice(String price) {
        DlsTextView dlsTextView = this.b.f79071d;
        if (price == null) {
            price = "";
        }
        dlsTextView.setText(price);
    }

    private final void setQuantity(String quantity) {
        DlsTextView dlsTextView = this.b.f79076i;
        if (quantity == null) {
            quantity = "";
        }
        dlsTextView.setText(quantity);
    }

    public void setDataModel(@NotNull in.swiggy.dls.im.componentkit.items.n0 model) {
        model.getClass();
        this.f73874c = model;
        in.swiggy.android.widget_instamart_item.databinding.e0 e0Var = this.b;
        e0Var.f79072e.setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(21, this, model));
        in.swiggy.android.dls.imageloading.e eVar = model.f83912a;
        boolean z = model.f83923m;
        ImageCard imageCard = getImageCard();
        String str = eVar.f45173a;
        in.swiggy.android.dls.imageloading.h hVar = eVar.b;
        in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
        hVar.getClass();
        gVar.getClass();
        imageCard.getClass();
        str.getClass();
        o6.w(imageCard, gVar, hVar.b(imageCard.getLayoutParams().height, imageCard.getLayoutParams().width, str), imageCard.getImageView$lib_release());
        getImageCard().setAlpha(z ? 1.0f : 0.5f);
        e0Var.f79075h.setAlpha(z ? 1.0f : 0.5f);
        setQuantity(model.f83920j);
        setActualPrice(model.f83921k);
        setFinalPrice(model.f83922l);
        setDataModels(model.r);
        setDiscount(model.f83919i);
        setAvailable(z);
    }

    public final void setUpdatedDataModel(in.swiggy.dls.im.componentkit.items.n0 model) {
        if (model != null) {
            setDataModel(model);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.im.componentkit.items.n0 m338getDataModel() {
        return this.f73874c;
    }

    public final void setQuantity(int quantity) {
        this.b.f79070c.B(quantity);
    }
}
