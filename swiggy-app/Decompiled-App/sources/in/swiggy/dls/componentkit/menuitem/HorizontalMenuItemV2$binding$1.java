package in.swiggy.dls.componentkit.menuitem;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import in.swiggy.android.dls.addbutton.AddItemButton;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.k2;
import in.swiggy.dls.componentkit.menuitem.dishtagitem.DishTagItem;
import in.swiggy.dls.componentkit.menuitem.rating.MenuItemRating;
import in.swiggy.dls.componentkit.view.RoundedFrameLayout;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class HorizontalMenuItemV2$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, in.swiggy.dls.componentkit.databinding.c0> {
    public static final HorizontalMenuItemV2$binding$1 b = new HorizontalMenuItemV2$binding$1(2, in.swiggy.dls.componentkit.databinding.c0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkHorizontalMenuItemV2Binding;", 0);

    /* JADX WARN: Code duplicated, block: B:72:0x01b8 A[PHI: r0
  0x01b8: PHI (r0v3 int) = 
  (r0v2 int)
  (r0v7 int)
  (r0v8 int)
  (r0v9 int)
  (r0v10 int)
  (r0v11 int)
  (r0v12 int)
  (r0v13 int)
  (r0v14 int)
  (r0v15 int)
  (r0v16 int)
  (r0v17 int)
  (r0v18 int)
  (r0v19 int)
  (r0v20 int)
  (r0v21 int)
  (r0v22 int)
  (r0v23 int)
  (r0v24 int)
  (r0v25 int)
  (r0v26 int)
  (r0v27 int)
  (r0v28 int)
  (r0v29 int)
  (r0v30 int)
  (r0v31 int)
  (r0v32 int)
 binds: [B:3:0x001e, B:5:0x0028, B:7:0x0032, B:9:0x003c, B:11:0x0046, B:13:0x0050, B:15:0x005a, B:17:0x0064, B:19:0x006e, B:21:0x0078, B:23:0x0082, B:25:0x008c, B:27:0x0096, B:29:0x00a0, B:31:0x00aa, B:33:0x00b4, B:35:0x00be, B:37:0x00c8, B:39:0x00d2, B:41:0x00dc, B:43:0x00e6, B:45:0x00f0, B:47:0x00fa, B:49:0x0104, B:51:0x010e, B:53:0x0118, B:55:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        View view;
        int i2;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.dls.componentkit.i.dls_ck_horizontal_menu_item_v2, viewGroup);
        int i3 = in.swiggy.dls.componentkit.g.badge_parent;
        RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) com.facebook.appevents.c.u(viewGroup, i3);
        if (roundedFrameLayout != null) {
            i3 = in.swiggy.dls.componentkit.g.bottomGuideline;
            Guideline guideline = (Guideline) com.facebook.appevents.c.u(viewGroup, i3);
            if (guideline != null) {
                i3 = in.swiggy.dls.componentkit.g.card_container;
                CardContainer cardContainer = (CardContainer) com.facebook.appevents.c.u(viewGroup, i3);
                if (cardContainer != null) {
                    i3 = in.swiggy.dls.componentkit.g.dish_tags;
                    DishTagItem dishTagItem = (DishTagItem) com.facebook.appevents.c.u(viewGroup, i3);
                    if (dishTagItem != null) {
                        i3 = in.swiggy.dls.componentkit.g.horizontal_dietary_preference_icon;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i3);
                        if (appCompatImageView != null) {
                            i3 = in.swiggy.dls.componentkit.g.horizontal_item_add_button;
                            AddItemButton addItemButton = (AddItemButton) com.facebook.appevents.c.u(viewGroup, i3);
                            if (addItemButton != null) {
                                i3 = in.swiggy.dls.componentkit.g.horizontal_item_add_button_toing_view_stub;
                                ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(viewGroup, i3);
                                if (viewStub != null) {
                                    i3 = in.swiggy.dls.componentkit.g.horizontal_item_buttons_barrier;
                                    if (((Barrier) com.facebook.appevents.c.u(viewGroup, i3)) != null) {
                                        i3 = in.swiggy.dls.componentkit.g.horizontal_item_heading;
                                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i3);
                                        if (dlsTextView != null) {
                                            i3 = in.swiggy.dls.componentkit.g.horizontal_item_image_card;
                                            ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i3);
                                            if (imageCard != null) {
                                                i3 = in.swiggy.dls.componentkit.g.horizontal_item_price;
                                                DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i3);
                                                if (dlsTextView2 != null) {
                                                    i3 = in.swiggy.dls.componentkit.g.horizontal_item_rating_desc;
                                                    AppCompatTextView appCompatTextView = (AppCompatTextView) com.facebook.appevents.c.u(viewGroup, i3);
                                                    if (appCompatTextView != null) {
                                                        i3 = in.swiggy.dls.componentkit.g.horizontal_item_rating_text;
                                                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) com.facebook.appevents.c.u(viewGroup, i3);
                                                        if (appCompatTextView2 != null) {
                                                            i3 = in.swiggy.dls.componentkit.g.horizontal_item_struckthrough_price;
                                                            DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(viewGroup, i3);
                                                            if (dlsStrikethroughTextView != null) {
                                                                i3 = in.swiggy.dls.componentkit.g.horizontal_item_tag_1;
                                                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i3);
                                                                if (appCompatImageView2 != null) {
                                                                    i3 = in.swiggy.dls.componentkit.g.horizontal_item_tag_2;
                                                                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i3);
                                                                    if (appCompatImageView3 != null) {
                                                                        i3 = in.swiggy.dls.componentkit.g.horizontal_item_unavailable_button;
                                                                        UnavailableItemButton unavailableItemButton = (UnavailableItemButton) com.facebook.appevents.c.u(viewGroup, i3);
                                                                        if (unavailableItemButton != null) {
                                                                            i3 = in.swiggy.dls.componentkit.g.horizontal_item_unavailable_button_toing_view_stub;
                                                                            ViewStub viewStub2 = (ViewStub) com.facebook.appevents.c.u(viewGroup, i3);
                                                                            if (viewStub2 != null) {
                                                                                i3 = in.swiggy.dls.componentkit.g.imageBadge;
                                                                                AppCompatImageView appCompatImageView4 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                if (appCompatImageView4 != null) {
                                                                                    i3 = in.swiggy.dls.componentkit.g.offer;
                                                                                    DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                    if (dlsTextView3 != null) {
                                                                                        i3 = in.swiggy.dls.componentkit.g.offer_icon;
                                                                                        if (((AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i3)) != null) {
                                                                                            i3 = in.swiggy.dls.componentkit.g.offer_tag_ll;
                                                                                            LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                            if (linearLayout != null) {
                                                                                                i3 = in.swiggy.dls.componentkit.g.price_top_barrier;
                                                                                                if (((Barrier) com.facebook.appevents.c.u(viewGroup, i3)) != null) {
                                                                                                    i3 = in.swiggy.dls.componentkit.g.ratingBar;
                                                                                                    SvgRatingBar svgRatingBar = (SvgRatingBar) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                    if (svgRatingBar != null) {
                                                                                                        i3 = in.swiggy.dls.componentkit.g.ratingSection;
                                                                                                        LinearLayout linearLayout2 = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                        if (linearLayout2 != null) {
                                                                                                            i3 = in.swiggy.dls.componentkit.g.ratingSectionV2;
                                                                                                            HorizontalMenuItemRating horizontalMenuItemRating = (HorizontalMenuItemRating) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                            if (horizontalMenuItemRating != null) {
                                                                                                                i3 = in.swiggy.dls.componentkit.g.ratingSectionV3;
                                                                                                                MenuItemRating menuItemRating = (MenuItemRating) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                                if (menuItemRating != null) {
                                                                                                                    i3 = in.swiggy.dls.componentkit.g.slashed_price_v1;
                                                                                                                    obj3 = null;
                                                                                                                    View viewU = com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                                    if (viewU != null) {
                                                                                                                        int i4 = in.swiggy.dls.componentkit.g.horizontal_item_price;
                                                                                                                        DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(viewU, i4);
                                                                                                                        if (dlsTextView4 != null) {
                                                                                                                            int i5 = in.swiggy.dls.componentkit.g.horizontal_item_struckthrough_price;
                                                                                                                            view = viewU;
                                                                                                                            DlsStrikethroughTextView dlsStrikethroughTextView2 = (DlsStrikethroughTextView) com.facebook.appevents.c.u(viewU, i5);
                                                                                                                            if (dlsStrikethroughTextView2 != null) {
                                                                                                                                k2 k2Var = new k2((ConstraintLayout) view, dlsTextView4, dlsStrikethroughTextView2, 1);
                                                                                                                                i3 = in.swiggy.dls.componentkit.g.userRating;
                                                                                                                                DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                                                if (dlsTextView5 != null) {
                                                                                                                                    i3 = in.swiggy.dls.componentkit.g.value_offer_layout;
                                                                                                                                    ViewStub viewStub3 = (ViewStub) com.facebook.appevents.c.u(viewGroup, i3);
                                                                                                                                    if (viewStub3 != null) {
                                                                                                                                        return new in.swiggy.dls.componentkit.databinding.c0(viewGroup, roundedFrameLayout, guideline, cardContainer, dishTagItem, appCompatImageView, addItemButton, viewStub, dlsTextView, imageCard, dlsTextView2, appCompatTextView, appCompatTextView2, dlsStrikethroughTextView, appCompatImageView2, appCompatImageView3, unavailableItemButton, viewStub2, appCompatImageView4, dlsTextView3, linearLayout, svgRatingBar, linearLayout2, horizontalMenuItemRating, menuItemRating, k2Var, dlsTextView5, viewStub3);
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                i2 = i5;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            view = viewU;
                                                                                                                            i2 = i4;
                                                                                                                        }
                                                                                                                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
                                                                                                                        return null;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    obj3 = null;
                                                                                                                }
                                                                                                            } else {
                                                                                                                obj3 = null;
                                                                                                            }
                                                                                                        } else {
                                                                                                            obj3 = null;
                                                                                                        }
                                                                                                    } else {
                                                                                                        obj3 = null;
                                                                                                    }
                                                                                                } else {
                                                                                                    obj3 = null;
                                                                                                }
                                                                                            } else {
                                                                                                obj3 = null;
                                                                                            }
                                                                                        } else {
                                                                                            obj3 = null;
                                                                                        }
                                                                                    } else {
                                                                                        obj3 = null;
                                                                                    }
                                                                                } else {
                                                                                    obj3 = null;
                                                                                }
                                                                            } else {
                                                                                obj3 = null;
                                                                            }
                                                                        } else {
                                                                            obj3 = null;
                                                                        }
                                                                    } else {
                                                                        obj3 = null;
                                                                    }
                                                                } else {
                                                                    obj3 = null;
                                                                }
                                                            } else {
                                                                obj3 = null;
                                                            }
                                                        } else {
                                                            obj3 = null;
                                                        }
                                                    } else {
                                                        obj3 = null;
                                                    }
                                                } else {
                                                    obj3 = null;
                                                }
                                            } else {
                                                obj3 = null;
                                            }
                                        } else {
                                            obj3 = null;
                                        }
                                    } else {
                                        obj3 = null;
                                    }
                                } else {
                                    obj3 = null;
                                }
                            } else {
                                obj3 = null;
                            }
                        } else {
                            obj3 = null;
                        }
                    } else {
                        obj3 = null;
                    }
                } else {
                    obj3 = null;
                }
            } else {
                obj3 = null;
            }
        } else {
            obj3 = null;
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i3)));
        return obj3;
    }
}
