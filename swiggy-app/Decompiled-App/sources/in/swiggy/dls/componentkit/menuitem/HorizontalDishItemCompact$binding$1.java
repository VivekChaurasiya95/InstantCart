package in.swiggy.dls.componentkit.menuitem;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.menuitem.dishtagitem.DishTagItem;
import in.swiggy.dls.componentkit.view.RoundedFrameLayout;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class HorizontalDishItemCompact$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, in.swiggy.dls.componentkit.databinding.w> {
    public static final HorizontalDishItemCompact$binding$1 b = new HorizontalDishItemCompact$binding$1(2, in.swiggy.dls.componentkit.databinding.w.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkHorizontalDishItemCompactBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.dls.componentkit.i.dls_ck_horizontal_dish_item_compact, viewGroup);
        int i2 = in.swiggy.dls.componentkit.g.badge_parent;
        RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
        if (roundedFrameLayout != null) {
            i2 = in.swiggy.dls.componentkit.g.card_container;
            CardContainer cardContainer = (CardContainer) com.facebook.appevents.c.u(viewGroup, i2);
            if (cardContainer != null) {
                i2 = in.swiggy.dls.componentkit.g.custom_item_add_button;
                CustomAddItemButton customAddItemButton = (CustomAddItemButton) com.facebook.appevents.c.u(viewGroup, i2);
                if (customAddItemButton != null) {
                    i2 = in.swiggy.dls.componentkit.g.dish_tag_item;
                    DishTagItem dishTagItem = (DishTagItem) com.facebook.appevents.c.u(viewGroup, i2);
                    if (dishTagItem != null) {
                        i2 = in.swiggy.dls.componentkit.g.horizontal_dietary_preference_icon;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                        if (appCompatImageView != null) {
                            i2 = in.swiggy.dls.componentkit.g.horizontal_item_heading;
                            DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                            if (dlsTextView != null) {
                                i2 = in.swiggy.dls.componentkit.g.horizontal_item_image_card;
                                ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                                if (imageCard != null) {
                                    i2 = in.swiggy.dls.componentkit.g.horizontal_item_price;
                                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (dlsTextView2 != null) {
                                        i2 = in.swiggy.dls.componentkit.g.horizontal_item_rating_desc;
                                        AppCompatTextView appCompatTextView = (AppCompatTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (appCompatTextView != null) {
                                            i2 = in.swiggy.dls.componentkit.g.horizontal_item_rating_text;
                                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (appCompatTextView2 != null) {
                                                i2 = in.swiggy.dls.componentkit.g.horizontal_item_struckthrough_price;
                                                DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                if (dlsStrikethroughTextView != null) {
                                                    i2 = in.swiggy.dls.componentkit.g.horizontal_item_tag_1;
                                                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                                    if (appCompatImageView2 != null) {
                                                        i2 = in.swiggy.dls.componentkit.g.imageBadge;
                                                        AppCompatImageView appCompatImageView3 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                                        if (appCompatImageView3 != null) {
                                                            i2 = in.swiggy.dls.componentkit.g.ratingBar;
                                                            SvgRatingBar svgRatingBar = (SvgRatingBar) com.facebook.appevents.c.u(viewGroup, i2);
                                                            if (svgRatingBar != null) {
                                                                i2 = in.swiggy.dls.componentkit.g.ratingSection;
                                                                LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                                                if (linearLayout != null) {
                                                                    i2 = in.swiggy.dls.componentkit.g.ratingSectionV2;
                                                                    HorizontalMenuItemRating horizontalMenuItemRating = (HorizontalMenuItemRating) com.facebook.appevents.c.u(viewGroup, i2);
                                                                    if (horizontalMenuItemRating != null) {
                                                                        i2 = in.swiggy.dls.componentkit.g.userRating;
                                                                        DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                        if (dlsTextView3 != null) {
                                                                            return new in.swiggy.dls.componentkit.databinding.w(viewGroup, roundedFrameLayout, cardContainer, customAddItemButton, dishTagItem, appCompatImageView, dlsTextView, imageCard, dlsTextView2, appCompatTextView, appCompatTextView2, dlsStrikethroughTextView, appCompatImageView2, appCompatImageView3, svgRatingBar, linearLayout, horizontalMenuItemRating, dlsTextView3);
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
