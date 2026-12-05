package in.swiggy.android.widget.instamart.item.component;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.items.DiscountRibbon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class YGTIV2Component$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, in.swiggy.android.widget_instamart_item.databinding.e0> {
    public static final YGTIV2Component$binding$1 b = new YGTIV2Component$binding$1(2, in.swiggy.android.widget_instamart_item.databinding.e0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/android/widget_instamart_item/databinding/ImCkYgtiV2Binding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.android.widget_instamart_item.f.im_ck_ygti_v2, viewGroup);
        int i2 = in.swiggy.android.widget_instamart_item.e.actual_price;
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(viewGroup, i2);
        if (dlsStrikethroughTextView != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.add_to_cart;
            AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) com.facebook.appevents.c.u(viewGroup, i2);
            if (addItemButtonV2 != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.final_price;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                if (dlsTextView != null) {
                    i2 = in.swiggy.android.widget_instamart_item.e.image_card;
                    ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                    if (imageCard != null) {
                        i2 = in.swiggy.android.widget_instamart_item.e.image_container;
                        CardContainer cardContainer = (CardContainer) com.facebook.appevents.c.u(viewGroup, i2);
                        if (cardContainer != null) {
                            i2 = in.swiggy.android.widget_instamart_item.e.offer;
                            DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                            if (dlsTextView2 != null) {
                                i2 = in.swiggy.android.widget_instamart_item.e.offer_tag;
                                DiscountRibbon discountRibbon = (DiscountRibbon) com.facebook.appevents.c.u(viewGroup, i2);
                                if (discountRibbon != null) {
                                    i2 = in.swiggy.android.widget_instamart_item.e.quantity;
                                    DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (dlsTextView3 != null) {
                                        return new in.swiggy.android.widget_instamart_item.databinding.e0(viewGroup, dlsStrikethroughTextView, addItemButtonV2, dlsTextView, imageCard, cardContainer, dlsTextView2, discountRibbon, dlsTextView3);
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
