package in.swiggy.android.widget.instamart.item.component;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.UnavailableItemButtonV2;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.items.productRating.IMProductRating;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class HorizontalOpenItemComponent$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, in.swiggy.android.widget_instamart_item.databinding.n> {
    public static final HorizontalOpenItemComponent$binding$1 b = new HorizontalOpenItemComponent$binding$1(2, in.swiggy.android.widget_instamart_item.databinding.n.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/android/widget_instamart_item/databinding/ImCkOpenItemHorizontalBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.android.widget_instamart_item.f.im_ck_open_item_horizontal, viewGroup);
        int i2 = in.swiggy.android.widget_instamart_item.e.actual_price;
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(viewGroup, i2);
        if (dlsStrikethroughTextView != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.add_to_cart;
            AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) com.facebook.appevents.c.u(viewGroup, i2);
            if (addItemButtonV2 != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.description;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                if (dlsTextView != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.android.widget_instamart_item.e.dotted_line))) != null) {
                    i2 = in.swiggy.android.widget_instamart_item.e.final_price;
                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (dlsTextView2 != null) {
                        i2 = in.swiggy.android.widget_instamart_item.e.image_card;
                        ShapeableImageView shapeableImageView = (ShapeableImageView) com.facebook.appevents.c.u(viewGroup, i2);
                        if (shapeableImageView != null) {
                            i2 = in.swiggy.android.widget_instamart_item.e.image_container;
                            FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
                            if (frameLayout != null) {
                                i2 = in.swiggy.android.widget_instamart_item.e.offer;
                                DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                if (dlsTextView3 != null) {
                                    i2 = in.swiggy.android.widget_instamart_item.e.oos;
                                    UnavailableItemButtonV2 unavailableItemButtonV2 = (UnavailableItemButtonV2) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (unavailableItemButtonV2 != null) {
                                        i2 = in.swiggy.android.widget_instamart_item.e.quantity;
                                        DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (dlsTextView4 != null) {
                                            i2 = in.swiggy.android.widget_instamart_item.e.ratingSection;
                                            IMProductRating iMProductRating = (IMProductRating) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (iMProductRating != null) {
                                                i2 = in.swiggy.android.widget_instamart_item.e.show_option_down_arrow;
                                                AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                                if (appCompatImageView != null) {
                                                    i2 = in.swiggy.android.widget_instamart_item.e.sla_tag;
                                                    SlaTag slaTag = (SlaTag) com.facebook.appevents.c.u(viewGroup, i2);
                                                    if (slaTag != null) {
                                                        i2 = in.swiggy.android.widget_instamart_item.e.top_fifteen_numbering;
                                                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                                        if (appCompatImageView2 != null) {
                                                            return new in.swiggy.android.widget_instamart_item.databinding.n(viewGroup, dlsStrikethroughTextView, addItemButtonV2, dlsTextView, viewU, dlsTextView2, shapeableImageView, frameLayout, dlsTextView3, unavailableItemButtonV2, dlsTextView4, iMProductRating, appCompatImageView, slaTag, appCompatImageView2);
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
