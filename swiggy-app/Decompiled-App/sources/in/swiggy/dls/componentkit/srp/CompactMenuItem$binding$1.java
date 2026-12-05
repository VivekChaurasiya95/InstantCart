package in.swiggy.dls.componentkit.srp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import in.swiggy.dls.componentkit.menuitem.HorizontalMenuItemRating;
import in.swiggy.dls.componentkit.menuitem.rating.MenuItemRating;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class CompactMenuItem$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, in.swiggy.dls.componentkit.databinding.e> {
    public static final CompactMenuItem$binding$1 b = new CompactMenuItem$binding$1(2, in.swiggy.dls.componentkit.databinding.e.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkCompactMenuItemBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        View viewU2;
        View viewU3;
        View viewU4;
        View viewU5;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_compact_menu_item, viewGroup);
        int i2 = g.actual_price_text;
        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
        if (dlsTextView != null) {
            i2 = g.add_item_button;
            AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) com.facebook.appevents.c.u(viewGroup, i2);
            if (addItemButtonV2 != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = g.bottom_overlay_view))) != null) {
                i2 = g.deal_rush_offer_item;
                ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                if (viewStub != null && (viewU2 = com.facebook.appevents.c.u(viewGroup, (i2 = g.divider))) != null) {
                    i2 = g.horizontal_item_struckthrough_price;
                    DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (dlsStrikethroughTextView != null) {
                        i2 = g.item_image;
                        ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                        if (imageCard != null && (viewU3 = com.facebook.appevents.c.u(viewGroup, (i2 = g.item_image_border))) != null) {
                            i2 = g.item_name;
                            DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                            if (dlsTextView2 != null) {
                                i2 = g.item_price;
                                DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                if (dlsTextView3 != null) {
                                    i2 = g.item_strikehtough_price;
                                    DlsStrikethroughTextView dlsStrikethroughTextView2 = (DlsStrikethroughTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (dlsStrikethroughTextView2 != null) {
                                        i2 = g.overlay_image;
                                        ImageView imageView = (ImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (imageView != null) {
                                            i2 = g.overlay_text;
                                            DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (dlsTextView4 != null && (viewU4 = com.facebook.appevents.c.u(viewGroup, (i2 = g.overlay_view))) != null) {
                                                i2 = g.ratingSectionV2;
                                                HorizontalMenuItemRating horizontalMenuItemRating = (HorizontalMenuItemRating) com.facebook.appevents.c.u(viewGroup, i2);
                                                if (horizontalMenuItemRating != null) {
                                                    i2 = g.ratingSectionV3Variant1;
                                                    MenuItemRating menuItemRating = (MenuItemRating) com.facebook.appevents.c.u(viewGroup, i2);
                                                    if (menuItemRating != null) {
                                                        i2 = g.ratingSectionV3Variant2;
                                                        MenuItemRating menuItemRating2 = (MenuItemRating) com.facebook.appevents.c.u(viewGroup, i2);
                                                        if (menuItemRating2 != null) {
                                                            i2 = g.restaurant_name;
                                                            DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                            if (dlsTextView5 != null && (viewU5 = com.facebook.appevents.c.u(viewGroup, (i2 = g.spacer_view))) != null) {
                                                                i2 = g.unavailable_text;
                                                                DlsTextView dlsTextView6 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                if (dlsTextView6 != null) {
                                                                    i2 = g.value_offer_layout;
                                                                    if (((ViewStub) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                                                                        return new in.swiggy.dls.componentkit.databinding.e(viewGroup, dlsTextView, addItemButtonV2, viewU, viewStub, viewU2, dlsStrikethroughTextView, imageCard, viewU3, dlsTextView2, dlsTextView3, dlsStrikethroughTextView2, imageView, dlsTextView4, viewU4, horizontalMenuItemRating, menuItemRating, menuItemRating2, dlsTextView5, viewU5, dlsTextView6);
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
