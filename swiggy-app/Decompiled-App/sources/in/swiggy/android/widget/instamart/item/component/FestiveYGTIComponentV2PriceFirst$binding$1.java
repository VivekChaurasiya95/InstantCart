package in.swiggy.android.widget.instamart.item.component;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.SwiggyImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class FestiveYGTIComponentV2PriceFirst$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, in.swiggy.android.widget_instamart_item.databinding.h> {
    public static final FestiveYGTIComponentV2PriceFirst$binding$1 b = new FestiveYGTIComponentV2PriceFirst$binding$1(2, in.swiggy.android.widget_instamart_item.databinding.h.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/android/widget_instamart_item/databinding/ImCkFestiveYgtiV2PriceFirstBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.android.widget_instamart_item.f.im_ck_festive_ygti_v2_price_first, viewGroup);
        int i2 = in.swiggy.android.widget_instamart_item.e.actual_price;
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(viewGroup, i2);
        if (dlsStrikethroughTextView != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.add_button;
            FestiveAddButtonV2 festiveAddButtonV2 = (FestiveAddButtonV2) com.facebook.appevents.c.u(viewGroup, i2);
            if (festiveAddButtonV2 != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.background_image;
                SwiggyImageView swiggyImageView = (SwiggyImageView) com.facebook.appevents.c.u(viewGroup, i2);
                if (swiggyImageView != null) {
                    i2 = in.swiggy.android.widget_instamart_item.e.final_price;
                    DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (dlsTextView != null) {
                        i2 = in.swiggy.android.widget_instamart_item.e.image_card;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                        if (appCompatImageView != null) {
                            i2 = in.swiggy.android.widget_instamart_item.e.image_container;
                            FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
                            if (frameLayout != null) {
                                i2 = in.swiggy.android.widget_instamart_item.e.sold_out_stamp_stub;
                                ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                                if (viewStub != null) {
                                    i2 = in.swiggy.android.widget_instamart_item.e.title;
                                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (dlsTextView2 != null) {
                                        i2 = in.swiggy.android.widget_instamart_item.e.variant_quantity_tags;
                                        SwiggyFlowView swiggyFlowView = (SwiggyFlowView) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (swiggyFlowView != null) {
                                            return new in.swiggy.android.widget_instamart_item.databinding.h(viewGroup, dlsStrikethroughTextView, festiveAddButtonV2, swiggyImageView, dlsTextView, appCompatImageView, frameLayout, viewStub, dlsTextView2, swiggyFlowView);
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
