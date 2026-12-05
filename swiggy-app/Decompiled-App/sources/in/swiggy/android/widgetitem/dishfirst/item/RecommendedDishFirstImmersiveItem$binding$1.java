package in.swiggy.android.widgetitem.dishfirst.item;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.onelabel.OneBanner;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.m0;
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
public final /* synthetic */ class RecommendedDishFirstImmersiveItem$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, m0> {
    public static final RecommendedDishFirstImmersiveItem$binding$1 b = new RecommendedDishFirstImmersiveItem$binding$1(2, m0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkLayoutLargeImageCardDishItemBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        View viewU2;
        View viewU3;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_layout_large_image_card_dish_item, viewGroup);
        int i2 = g.ad_icon;
        AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
        if (appCompatImageView != null) {
            i2 = g.add_item_button;
            AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) com.facebook.appevents.c.u(viewGroup, i2);
            if (addItemButtonV2 != null) {
                i2 = g.badge_parent;
                RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
                if (roundedFrameLayout != null) {
                    i2 = g.button_container;
                    if (((ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                        i2 = g.dietary_icon;
                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                        if (appCompatImageView2 != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = g.divider))) != null) {
                            i2 = g.foodImage;
                            ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                            if (imageCard != null) {
                                i2 = g.horizontal_item_rating;
                                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                if (dlsTextView != null) {
                                    i2 = g.horizontal_rating_icon;
                                    if (((AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                                        i2 = g.imageBadge;
                                        AppCompatImageView appCompatImageView3 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (appCompatImageView3 != null) {
                                            i2 = g.oneBanner;
                                            OneBanner oneBanner = (OneBanner) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (oneBanner != null && (viewU2 = com.facebook.appevents.c.u(viewGroup, (i2 = g.overlay))) != null) {
                                                i2 = g.parent_layout;
                                                ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                                if (constraintLayout != null) {
                                                    i2 = g.price_text;
                                                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                    if (dlsTextView2 != null) {
                                                        i2 = g.rating_card_container;
                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                                        if (constraintLayout2 != null) {
                                                            i2 = g.rest_sla;
                                                            DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                            if (dlsTextView3 != null) {
                                                                i2 = g.restaurant_name;
                                                                DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                if (dlsTextView4 != null) {
                                                                    i2 = g.sla_icon;
                                                                    DlsIcon dlsIcon = (DlsIcon) com.facebook.appevents.c.u(viewGroup, i2);
                                                                    if (dlsIcon != null && (viewU3 = com.facebook.appevents.c.u(viewGroup, (i2 = g.spacer_view))) != null) {
                                                                        i2 = g.strike_price_text;
                                                                        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                        if (dlsStrikethroughTextView != null) {
                                                                            i2 = g.tag_icon;
                                                                            AppCompatImageView appCompatImageView4 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                            if (appCompatImageView4 != null) {
                                                                                i2 = g.title;
                                                                                DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                if (dlsTextView5 != null) {
                                                                                    i2 = g.tvMetaInfo;
                                                                                    DishTagItem dishTagItem = (DishTagItem) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                    if (dishTagItem != null) {
                                                                                        i2 = g.unavailable_item_button;
                                                                                        UnavailableItemButton unavailableItemButton = (UnavailableItemButton) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                        if (unavailableItemButton != null) {
                                                                                            return new m0(viewGroup, appCompatImageView, addItemButtonV2, roundedFrameLayout, appCompatImageView2, viewU, imageCard, dlsTextView, appCompatImageView3, oneBanner, viewU2, constraintLayout, dlsTextView2, constraintLayout2, dlsTextView3, dlsTextView4, dlsIcon, viewU3, dlsStrikethroughTextView, appCompatImageView4, dlsTextView5, dishTagItem, unavailableItemButton);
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
