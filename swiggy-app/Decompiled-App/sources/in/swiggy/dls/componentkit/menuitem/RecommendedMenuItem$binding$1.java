package in.swiggy.dls.componentkit.menuitem;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.t0;
import in.swiggy.dls.componentkit.menuitem.dishtagitem.DishTagItem;
import in.swiggy.dls.componentkit.menuitem.rating.MenuItemRating;
import in.swiggy.dls.componentkit.slot.BadgeSlotView;
import in.swiggy.dls.componentkit.view.RoundedFrameLayout;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class RecommendedMenuItem$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, t0> {
    public static final RecommendedMenuItem$binding$1 b = new RecommendedMenuItem$binding$1(2, t0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkLayoutRecommendedMenuItemBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        View viewU2;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.dls.componentkit.i.dls_ck_layout_recommended_menu_item, viewGroup);
        int i2 = in.swiggy.dls.componentkit.g.actual_price_text;
        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
        if (dlsTextView != null) {
            i2 = in.swiggy.dls.componentkit.g.add_item_button;
            AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) com.facebook.appevents.c.u(viewGroup, i2);
            if (addItemButtonV2 != null) {
                i2 = in.swiggy.dls.componentkit.g.badge_parent;
                RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
                if (roundedFrameLayout != null) {
                    i2 = in.swiggy.dls.componentkit.g.badge_slot_above_description;
                    BadgeSlotView badgeSlotView = (BadgeSlotView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (badgeSlotView != null) {
                        i2 = in.swiggy.dls.componentkit.g.badge_slot_below_dish_title;
                        BadgeSlotView badgeSlotView2 = (BadgeSlotView) com.facebook.appevents.c.u(viewGroup, i2);
                        if (badgeSlotView2 != null) {
                            i2 = in.swiggy.dls.componentkit.g.badge_slot_top_left;
                            BadgeSlotView badgeSlotView3 = (BadgeSlotView) com.facebook.appevents.c.u(viewGroup, i2);
                            if (badgeSlotView3 != null) {
                                i2 = in.swiggy.dls.componentkit.g.badge_slot_top_right;
                                BadgeSlotView badgeSlotView4 = (BadgeSlotView) com.facebook.appevents.c.u(viewGroup, i2);
                                if (badgeSlotView4 != null) {
                                    i2 = in.swiggy.dls.componentkit.g.badge_slot_top_title;
                                    BadgeSlotView badgeSlotView5 = (BadgeSlotView) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (badgeSlotView5 != null) {
                                        i2 = in.swiggy.dls.componentkit.g.button_container;
                                        ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (constraintLayout != null) {
                                            i2 = in.swiggy.dls.componentkit.g.deal_rush_offer_item;
                                            ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (viewStub != null) {
                                                i2 = in.swiggy.dls.componentkit.g.dietary_icon;
                                                AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                                if (appCompatImageView != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.divider))) != null) {
                                                    i2 = in.swiggy.dls.componentkit.g.horizontal_item_rating;
                                                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                    if (dlsTextView2 != null) {
                                                        i2 = in.swiggy.dls.componentkit.g.horizontal_item_rating_count;
                                                        DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                        if (dlsTextView3 != null) {
                                                            i2 = in.swiggy.dls.componentkit.g.horizontal_rating_icon;
                                                            if (((AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                                                                i2 = in.swiggy.dls.componentkit.g.imageBadge;
                                                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                if (appCompatImageView2 != null) {
                                                                    i2 = in.swiggy.dls.componentkit.g.image_card;
                                                                    ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                                                                    if (imageCard != null) {
                                                                        i2 = in.swiggy.dls.componentkit.g.item_rating_v3;
                                                                        MenuItemRating menuItemRating = (MenuItemRating) com.facebook.appevents.c.u(viewGroup, i2);
                                                                        if (menuItemRating != null) {
                                                                            i2 = in.swiggy.dls.componentkit.g.layout_image_card;
                                                                            FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                                                            if (frameLayout != null) {
                                                                                i2 = in.swiggy.dls.componentkit.g.out_of_stock;
                                                                                ImageCard imageCard2 = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                if (imageCard2 != null) {
                                                                                    i2 = in.swiggy.dls.componentkit.g.overlay_tag_icon;
                                                                                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                    if (appCompatImageView3 != null) {
                                                                                        i2 = in.swiggy.dls.componentkit.g.price_container;
                                                                                        if (((ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                                                                                            i2 = in.swiggy.dls.componentkit.g.price_text;
                                                                                            DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                            if (dlsTextView4 != null) {
                                                                                                i2 = in.swiggy.dls.componentkit.g.rating_card_container;
                                                                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                if (constraintLayout2 != null) {
                                                                                                    i2 = in.swiggy.dls.componentkit.g.rest_sla;
                                                                                                    DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                    if (dlsTextView5 != null) {
                                                                                                        i2 = in.swiggy.dls.componentkit.g.restaurant_name;
                                                                                                        DlsTextView dlsTextView6 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                        if (dlsTextView6 != null) {
                                                                                                            i2 = in.swiggy.dls.componentkit.g.sla_icon;
                                                                                                            DlsIcon dlsIcon = (DlsIcon) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                            if (dlsIcon != null && (viewU2 = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.spacer_view))) != null) {
                                                                                                                i2 = in.swiggy.dls.componentkit.g.strike_price_text;
                                                                                                                DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                if (dlsStrikethroughTextView != null) {
                                                                                                                    i2 = in.swiggy.dls.componentkit.g.strike_price_text_v2;
                                                                                                                    DlsStrikethroughTextView dlsStrikethroughTextView2 = (DlsStrikethroughTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                    if (dlsStrikethroughTextView2 != null) {
                                                                                                                        i2 = in.swiggy.dls.componentkit.g.tag_icon;
                                                                                                                        AppCompatImageView appCompatImageView4 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                        if (appCompatImageView4 != null) {
                                                                                                                            i2 = in.swiggy.dls.componentkit.g.title;
                                                                                                                            DlsTextView dlsTextView7 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                            if (dlsTextView7 != null) {
                                                                                                                                i2 = in.swiggy.dls.componentkit.g.tvMetaInfo;
                                                                                                                                DishTagItem dishTagItem = (DishTagItem) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                if (dishTagItem != null) {
                                                                                                                                    i2 = in.swiggy.dls.componentkit.g.unavailable_item_button;
                                                                                                                                    UnavailableItemButton unavailableItemButton = (UnavailableItemButton) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                                                                    if (unavailableItemButton != null) {
                                                                                                                                        return new t0(viewGroup, dlsTextView, addItemButtonV2, roundedFrameLayout, badgeSlotView, badgeSlotView2, badgeSlotView3, badgeSlotView4, badgeSlotView5, constraintLayout, viewStub, appCompatImageView, viewU, dlsTextView2, dlsTextView3, appCompatImageView2, imageCard, menuItemRating, frameLayout, imageCard2, appCompatImageView3, dlsTextView4, constraintLayout2, dlsTextView5, dlsTextView6, dlsIcon, viewU2, dlsStrikethroughTextView, dlsStrikethroughTextView2, appCompatImageView4, dlsTextView7, dishTagItem, unavailableItemButton);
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
