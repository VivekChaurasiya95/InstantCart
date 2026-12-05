package in.swiggy.dls.componentkit.restaurantlist.datamodels;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.c2;
import in.swiggy.dls.componentkit.icon.DlsCkIcon;
import in.swiggy.dls.componentkit.progresswheel.DlsCkProgressWheel;
import in.swiggy.dls.componentkit.rating.RestaurantRatingComponent;
import in.swiggy.dls.componentkit.slot.BadgeSlotView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class RestaurantListItem$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, c2> {
    public static final RestaurantListItem$binding$1 b = new RestaurantListItem$binding$1(2, c2.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkRestaurantListItemBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        View viewU2;
        View viewU3;
        View viewU4;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.dls.componentkit.i.dls_ck_restaurant_list_item, viewGroup);
        int i2 = in.swiggy.dls.componentkit.g.ad_tag;
        AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
        if (appCompatImageView != null) {
            i2 = in.swiggy.dls.componentkit.g.dls_ck_free_delivery_toing_view_stub;
            ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
            if (viewStub != null) {
                i2 = in.swiggy.dls.componentkit.g.dls_ck_free_delivery_view_stub;
                ViewStub viewStub2 = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                if (viewStub2 != null) {
                    i2 = in.swiggy.dls.componentkit.g.dls_ck_more_outlets_view_stub;
                    ViewStub viewStub3 = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                    if (viewStub3 != null) {
                        i2 = in.swiggy.dls.componentkit.g.dls_ck_now_on_one_view_stub;
                        ViewStub viewStub4 = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                        if (viewStub4 != null) {
                            i2 = in.swiggy.dls.componentkit.g.dls_ck_one_label_view_stub;
                            ViewStub viewStub5 = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                            if (viewStub5 != null) {
                                i2 = in.swiggy.dls.componentkit.g.dls_ck_one_lite_view_stub;
                                ViewStub viewStub6 = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                                if (viewStub6 != null) {
                                    i2 = in.swiggy.dls.componentkit.g.dls_ck_swiggy_black_view_stub;
                                    ViewStub viewStub7 = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (viewStub7 != null) {
                                        i2 = in.swiggy.dls.componentkit.g.express_lottie_container;
                                        LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (linearLayout != null) {
                                            i2 = in.swiggy.dls.componentkit.g.expressLottieViewStub;
                                            ViewStub viewStub8 = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (viewStub8 != null) {
                                                i2 = in.swiggy.dls.componentkit.g.extra_actions_layout;
                                                FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                                if (frameLayout != null) {
                                                    i2 = in.swiggy.dls.componentkit.g.list_item_badge_icon;
                                                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                                    if (appCompatImageView2 != null) {
                                                        i2 = in.swiggy.dls.componentkit.g.list_item_badge_slot_above_title;
                                                        BadgeSlotView badgeSlotView = (BadgeSlotView) com.facebook.appevents.c.u(viewGroup, i2);
                                                        if (badgeSlotView != null) {
                                                            i2 = in.swiggy.dls.componentkit.g.list_item_brand_header_container;
                                                            FrameLayout frameLayout2 = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                                            if (frameLayout2 != null) {
                                                                i2 = in.swiggy.dls.componentkit.g.list_item_desc2_info_text_1;
                                                                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                if (dlsTextView != null) {
                                                                    i2 = in.swiggy.dls.componentkit.g.list_item_desc2_info_text_2;
                                                                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                    if (dlsTextView2 != null) {
                                                                        i2 = in.swiggy.dls.componentkit.g.list_item_desc2_separator;
                                                                        DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                        if (dlsTextView3 != null) {
                                                                            i2 = in.swiggy.dls.componentkit.g.list_item_description_1;
                                                                            DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                            if (dlsTextView4 != null) {
                                                                                i2 = in.swiggy.dls.componentkit.g.list_item_detail_container;
                                                                                ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                if (constraintLayout != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.list_item_divider))) != null && (viewU2 = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.list_item_fav_icon_overlay))) != null && (viewU3 = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.list_item_fav_image_stub))) != null) {
                                                                                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) viewU3;
                                                                                    in.swiggy.android.blpathways.databinding.g gVar = new in.swiggy.android.blpathways.databinding.g(appCompatImageView3, appCompatImageView3, 4);
                                                                                    int i3 = in.swiggy.dls.componentkit.g.list_item_fav_lottie_stub;
                                                                                    ViewStub viewStub9 = (ViewStub) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                    if (viewStub9 != null) {
                                                                                        i3 = in.swiggy.dls.componentkit.g.list_item_image_card;
                                                                                        ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                        if (imageCard != null) {
                                                                                            i3 = in.swiggy.dls.componentkit.g.list_item_inactive_description;
                                                                                            DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                            if (dlsTextView5 != null) {
                                                                                                i3 = in.swiggy.dls.componentkit.g.list_item_inactive_section_container;
                                                                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                if (constraintLayout2 != null) {
                                                                                                    i3 = in.swiggy.dls.componentkit.g.list_item_item_logo;
                                                                                                    AppCompatImageView appCompatImageView4 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                    if (appCompatImageView4 != null) {
                                                                                                        i3 = in.swiggy.dls.componentkit.g.list_item_item_logo_description;
                                                                                                        DlsTextView dlsTextView6 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                        if (dlsTextView6 != null) {
                                                                                                            i3 = in.swiggy.dls.componentkit.g.list_item_more_outlets_barrier;
                                                                                                            if (((Barrier) com.facebook.appevents.c.u(viewGroup, i3)) != null) {
                                                                                                                i3 = in.swiggy.dls.componentkit.g.list_item_more_outlets_layout;
                                                                                                                LinearLayout linearLayout2 = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                                if (linearLayout2 != null) {
                                                                                                                    i3 = in.swiggy.dls.componentkit.g.list_item_one_label_container;
                                                                                                                    LinearLayout linearLayout3 = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                                    if (linearLayout3 != null) {
                                                                                                                        i3 = in.swiggy.dls.componentkit.g.list_item_rating_layout;
                                                                                                                        RestaurantRatingComponent restaurantRatingComponent = (RestaurantRatingComponent) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                                        if (restaurantRatingComponent != null) {
                                                                                                                            i3 = in.swiggy.dls.componentkit.g.list_item_sla;
                                                                                                                            DlsTextView dlsTextView7 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                                            if (dlsTextView7 != null) {
                                                                                                                                i3 = in.swiggy.dls.componentkit.g.list_item_store_logo;
                                                                                                                                AppCompatImageView appCompatImageView5 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                                                if (appCompatImageView5 != null) {
                                                                                                                                    i3 = in.swiggy.dls.componentkit.g.list_item_subtext1;
                                                                                                                                    DlsTextView dlsTextView8 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                                                    if (dlsTextView8 != null) {
                                                                                                                                        i3 = in.swiggy.dls.componentkit.g.list_item_subtext2;
                                                                                                                                        DlsTextView dlsTextView9 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                                                        if (dlsTextView9 != null) {
                                                                                                                                            i3 = in.swiggy.dls.componentkit.g.list_item_text_separator;
                                                                                                                                            DlsTextView dlsTextView10 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                                                            if (dlsTextView10 != null) {
                                                                                                                                                i3 = in.swiggy.dls.componentkit.g.list_item_title;
                                                                                                                                                DlsTextView dlsTextView11 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                                                                if (dlsTextView11 != null) {
                                                                                                                                                    i3 = in.swiggy.dls.componentkit.g.pre_order_text;
                                                                                                                                                    DlsTextView dlsTextView12 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                                                                    if (dlsTextView12 != null) {
                                                                                                                                                        i3 = in.swiggy.dls.componentkit.g.pulse_layout_iv;
                                                                                                                                                        ImageView imageView = (ImageView) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                                                                        if (imageView != null) {
                                                                                                                                                            i3 = in.swiggy.dls.componentkit.g.resto_extra_actions;
                                                                                                                                                            DlsCkIcon dlsCkIcon = (DlsCkIcon) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                                                                            if (dlsCkIcon != null && (viewU4 = com.facebook.appevents.c.u(viewGroup, (i3 = in.swiggy.dls.componentkit.g.resto_extra_actions_overlay))) != null) {
                                                                                                                                                                i3 = in.swiggy.dls.componentkit.g.resto_loading_icon;
                                                                                                                                                                DlsCkProgressWheel dlsCkProgressWheel = (DlsCkProgressWheel) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                                                                                if (dlsCkProgressWheel != null) {
                                                                                                                                                                    i3 = in.swiggy.dls.componentkit.g.sla_icon;
                                                                                                                                                                    DlsIcon dlsIcon = (DlsIcon) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                                                                                    if (dlsIcon != null) {
                                                                                                                                                                        i3 = in.swiggy.dls.componentkit.g.sla_icon_1;
                                                                                                                                                                        DlsIcon dlsIcon2 = (DlsIcon) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                                                                                        if (dlsIcon2 != null) {
                                                                                                                                                                            return new c2(viewGroup, appCompatImageView, viewStub, viewStub2, viewStub3, viewStub4, viewStub5, viewStub6, viewStub7, linearLayout, viewStub8, frameLayout, appCompatImageView2, badgeSlotView, frameLayout2, dlsTextView, dlsTextView2, dlsTextView3, dlsTextView4, constraintLayout, viewU, viewU2, gVar, viewStub9, imageCard, dlsTextView5, constraintLayout2, appCompatImageView4, dlsTextView6, linearLayout2, linearLayout3, restaurantRatingComponent, dlsTextView7, appCompatImageView5, dlsTextView8, dlsTextView9, dlsTextView10, dlsTextView11, dlsTextView12, imageView, dlsCkIcon, viewU4, dlsCkProgressWheel, dlsIcon, dlsIcon2);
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
                                                                                    i2 = i3;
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
