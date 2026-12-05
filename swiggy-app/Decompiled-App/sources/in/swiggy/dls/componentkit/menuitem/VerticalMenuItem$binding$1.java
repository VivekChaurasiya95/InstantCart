package in.swiggy.dls.componentkit.menuitem;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import in.swiggy.android.dls.addbutton.AddItemButton;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.v2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class VerticalMenuItem$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, v2> {
    public static final VerticalMenuItem$binding$1 b = new VerticalMenuItem$binding$1(2, v2.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkVerticalMenuItemBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.dls.componentkit.i.dls_ck_vertical_menu_item, viewGroup);
        int i2 = in.swiggy.dls.componentkit.g.card_container;
        ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2);
        if (constraintLayout != null) {
            i2 = in.swiggy.dls.componentkit.g.offer_icon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
            if (appCompatImageView != null) {
                i2 = in.swiggy.dls.componentkit.g.vertical_dietary_preference_icon;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                if (appCompatImageView2 != null) {
                    i2 = in.swiggy.dls.componentkit.g.vertical_item_add_button;
                    AddItemButton addItemButton = (AddItemButton) com.facebook.appevents.c.u(viewGroup, i2);
                    if (addItemButton != null) {
                        i2 = in.swiggy.dls.componentkit.g.vertical_item_button_guide;
                        Guideline guideline = (Guideline) com.facebook.appevents.c.u(viewGroup, i2);
                        if (guideline != null) {
                            i2 = in.swiggy.dls.componentkit.g.vertical_item_buttons_barrier;
                            if (((Barrier) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                                i2 = in.swiggy.dls.componentkit.g.vertical_item_image_card;
                                ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                                if (imageCard != null) {
                                    i2 = in.swiggy.dls.componentkit.g.vertical_item_offer_text;
                                    DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (dlsTextView != null) {
                                        i2 = in.swiggy.dls.componentkit.g.vertical_item_price;
                                        DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (dlsTextView2 != null) {
                                            i2 = in.swiggy.dls.componentkit.g.vertical_item_proofing_marker;
                                            DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (dlsTextView3 != null) {
                                                i2 = in.swiggy.dls.componentkit.g.vertical_item_struckthrough_price;
                                                DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                if (dlsStrikethroughTextView != null) {
                                                    i2 = in.swiggy.dls.componentkit.g.vertical_item_title;
                                                    DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                    if (dlsTextView4 != null) {
                                                        i2 = in.swiggy.dls.componentkit.g.vertical_item_unavailable_button;
                                                        UnavailableItemButton unavailableItemButton = (UnavailableItemButton) com.facebook.appevents.c.u(viewGroup, i2);
                                                        if (unavailableItemButton != null) {
                                                            return new v2(viewGroup, constraintLayout, appCompatImageView, appCompatImageView2, addItemButton, guideline, imageCard, dlsTextView, dlsTextView2, dlsTextView3, dlsStrikethroughTextView, dlsTextView4, unavailableItemButton);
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
