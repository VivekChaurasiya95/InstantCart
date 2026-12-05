package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/TopPicksComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/widget/instamart/item/component/b1;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/android/dls/addbutton/g;", "addItemButtonDataModelV2", "", "setAddButton", "(Lin/swiggy/android/dls/addbutton/g;)V", "", "price", "setActualPrice", "(Ljava/lang/String;)V", "setFinalPrice", "getDataModel", "()Lin/swiggy/android/widget/instamart/item/component/b1;", "model", "setDataModel", "(Lin/swiggy/android/widget/instamart/item/component/b1;)V", "", "quantity", "setQuantity", "(I)V", "Lin/swiggy/android/dls/cardcontainer/CardContainer;", "getEntryView", "()Lin/swiggy/android/dls/cardcontainer/CardContainer;", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TopPicksComponent extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Haptic f73868a;
    public final in.swiggy.android.commonsui.ui.databinding.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b1 f73869c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopPicksComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        Haptic haptic = Haptic.Weak;
        this.f73868a = haptic;
        this.f73868a = kotlin.jvm.internal.m.v(context, attributeSet, haptic);
        View viewInflate = LayoutInflater.from(context).inflate(in.swiggy.android.widget_instamart_item.f.im_ck_top_picks, (ViewGroup) this, false);
        addView(viewInflate);
        int i2 = in.swiggy.android.widget_instamart_item.e.add_to_cart;
        AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) com.facebook.appevents.c.u(viewInflate, i2);
        if (addItemButtonV2 != null) {
            CardContainer cardContainer = (CardContainer) viewInflate;
            i2 = in.swiggy.android.widget_instamart_item.e.final_price;
            DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i2);
            if (dlsTextView != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.image_card;
                ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewInflate, i2);
                if (imageCard != null) {
                    i2 = in.swiggy.android.widget_instamart_item.e.strike_price;
                    DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(viewInflate, i2);
                    if (dlsStrikethroughTextView != null) {
                        this.b = new in.swiggy.android.commonsui.ui.databinding.j(cardContainer, addItemButtonV2, cardContainer, dlsTextView, imageCard, dlsStrikethroughTextView, 2);
                        return;
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        throw null;
    }

    private final void setActualPrice(String price) {
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) this.b.f32424g;
        if (price == null) {
            price = "";
        }
        dlsStrikethroughTextView.setText(price);
    }

    private final void setAddButton(in.swiggy.android.dls.addbutton.g addItemButtonDataModelV2) {
        ((AddItemButtonV2) this.b.f32420c).setDataModel(addItemButtonDataModelV2);
    }

    private final void setFinalPrice(String price) {
        DlsTextView dlsTextView = (DlsTextView) this.b.f32421d;
        if (price == null) {
            price = "";
        }
        dlsTextView.setText(price);
    }

    @NotNull
    public final CardContainer getEntryView() {
        CardContainer cardContainer = (CardContainer) this.b.b;
        cardContainer.getClass();
        return cardContainer;
    }

    public void setDataModel(@NotNull b1 model) {
        model.getClass();
        this.f73869c = model;
        in.swiggy.android.dls.imageloading.e eVar = model.f73892a;
        in.swiggy.android.commonsui.ui.databinding.j jVar = this.b;
        ImageCard imageCard = (ImageCard) jVar.f32423f;
        String str = eVar.f45173a;
        in.swiggy.android.dls.imageloading.h hVar = eVar.b;
        in.swiggy.android.dls.imageloading.g gVar = eVar.f45174c;
        o6.w(imageCard, gVar, hVar.b(j4.d(imageCard, gVar, hVar, str).height, imageCard.getLayoutParams().width, str), imageCard.getImageView$lib_release());
        setFinalPrice(model.f73893c);
        setActualPrice(model.b);
        ((CardContainer) jVar.f32422e).setDataModel(new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.dls.cardcontainer.l.b, in.swiggy.android.dls.cardcontainer.f.f44052m, in.swiggy.android.dls.cardcontainer.h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56));
        setAddButton(model.f73894d);
        in.swiggy.android.dish.dishviewmodels.h0.l(this);
        ((ImageCard) jVar.f32423f).getParent();
        setOnClickListener(new in.swiggy.android.track.v4.fragment.a(this, 15));
    }

    public final void setQuantity(int quantity) {
        ((AddItemButtonV2) this.b.f32420c).B(quantity);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public b1 m337getDataModel() {
        return this.f73869c;
    }
}
