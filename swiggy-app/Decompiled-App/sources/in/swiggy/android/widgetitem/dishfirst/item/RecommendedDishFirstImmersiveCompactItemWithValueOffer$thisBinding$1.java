package in.swiggy.android.widgetitem.dishfirst.item;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.k0;
import in.swiggy.dls.componentkit.databinding.t2;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import in.swiggy.dls.componentkit.menuitem.dishtagitem.DishTagItem;
import in.swiggy.dls.componentkit.view.RoundedFrameLayout;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class RecommendedDishFirstImmersiveCompactItemWithValueOffer$thisBinding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, k0> {
    public static final RecommendedDishFirstImmersiveCompactItemWithValueOffer$thisBinding$1 b = new RecommendedDishFirstImmersiveCompactItemWithValueOffer$thisBinding$1(2, k0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkLayoutImageCardDishCompactItemValueOfferBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        View viewU2;
        View viewU3;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_layout_image_card_dish_compact_item_value_offer, viewGroup);
        int i2 = g.add_item_button;
        AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) com.facebook.appevents.c.u(viewGroup, i2);
        if (addItemButtonV2 != null) {
            i2 = g.badge_parent;
            if (((RoundedFrameLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                i2 = g.button_container;
                if (((ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                    i2 = g.dietary_icon;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (appCompatImageView != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = g.divider))) != null) {
                        i2 = g.foodImage;
                        ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                        if (imageCard != null) {
                            i2 = g.imageBadge;
                            AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                            if (appCompatImageView2 != null && (viewU2 = com.facebook.appevents.c.u(viewGroup, (i2 = g.overlay))) != null) {
                                i2 = g.price_text;
                                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                if (dlsTextView != null) {
                                    i2 = g.strike_price_text;
                                    DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (dlsStrikethroughTextView != null) {
                                        i2 = g.tag_icon;
                                        AppCompatImageView appCompatImageView3 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (appCompatImageView3 != null) {
                                            i2 = g.title;
                                            DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (dlsTextView2 != null) {
                                                i2 = g.tvMetaInfo;
                                                DishTagItem dishTagItem = (DishTagItem) com.facebook.appevents.c.u(viewGroup, i2);
                                                if (dishTagItem != null) {
                                                    i2 = g.unavailable_item_button;
                                                    UnavailableItemButton unavailableItemButton = (UnavailableItemButton) com.facebook.appevents.c.u(viewGroup, i2);
                                                    if (unavailableItemButton != null && (viewU3 = com.facebook.appevents.c.u(viewGroup, (i2 = g.value_offer_layout))) != null) {
                                                        return new k0(viewGroup, addItemButtonV2, appCompatImageView, viewU, imageCard, appCompatImageView2, viewU2, dlsTextView, dlsStrikethroughTextView, appCompatImageView3, dlsTextView2, dishTagItem, unavailableItemButton, t2.a(viewU3));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
