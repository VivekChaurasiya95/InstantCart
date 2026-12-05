package in.swiggy.dls.componentkit.srp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.Barrier;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.f;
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
public final /* synthetic */ class CompactMenuItemV2$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, f> {
    public static final CompactMenuItemV2$binding$1 b = new CompactMenuItemV2$binding$1(2, f.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkCompactMenuItemV2Binding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        View viewU2;
        View viewU3;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_compact_menu_item_v2, viewGroup);
        int i2 = g.add_item_button;
        AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) com.facebook.appevents.c.u(viewGroup, i2);
        if (addItemButtonV2 != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = g.bottom_overlay_view))) != null) {
            i2 = g.deal_rush_offer_item;
            ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
            if (viewStub != null) {
                i2 = g.deal_rush_strike_through_price;
                DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(viewGroup, i2);
                if (dlsStrikethroughTextView != null) {
                    i2 = g.item_image;
                    ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                    if (imageCard != null && (viewU2 = com.facebook.appevents.c.u(viewGroup, (i2 = g.item_image_border))) != null) {
                        i2 = g.item_name;
                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                        if (dlsTextView != null) {
                            i2 = g.item_price;
                            DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                            if (dlsTextView2 != null) {
                                i2 = g.item_strikehtough_price;
                                DlsStrikethroughTextView dlsStrikethroughTextView2 = (DlsStrikethroughTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                if (dlsStrikethroughTextView2 != null) {
                                    i2 = g.offerBarrier;
                                    if (((Barrier) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                                        i2 = g.overlay_image;
                                        ImageView imageView = (ImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (imageView != null) {
                                            i2 = g.overlay_text;
                                            DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (dlsTextView3 != null) {
                                                i2 = g.overlay_view;
                                                LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                                if (linearLayout != null) {
                                                    i2 = g.rating_barrier;
                                                    if (((Barrier) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                                                        i2 = g.ratingSectionV2;
                                                        HorizontalMenuItemRating horizontalMenuItemRating = (HorizontalMenuItemRating) com.facebook.appevents.c.u(viewGroup, i2);
                                                        if (horizontalMenuItemRating != null) {
                                                            i2 = g.ratingSectionV3GradientV1;
                                                            MenuItemRating menuItemRating = (MenuItemRating) com.facebook.appevents.c.u(viewGroup, i2);
                                                            if (menuItemRating != null && (viewU3 = com.facebook.appevents.c.u(viewGroup, (i2 = g.spacer_view))) != null) {
                                                                i2 = g.unavailable_text;
                                                                DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                if (dlsTextView4 != null) {
                                                                    i2 = g.value_offer_layout;
                                                                    ViewStub viewStub2 = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                                                                    if (viewStub2 != null) {
                                                                        return new f(viewGroup, addItemButtonV2, viewU, viewStub, dlsStrikethroughTextView, imageCard, viewU2, dlsTextView, dlsTextView2, dlsStrikethroughTextView2, imageView, dlsTextView3, linearLayout, horizontalMenuItemRating, menuItemRating, viewU3, dlsTextView4, viewStub2);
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
