package in.swiggy.android.widget.instamart.item.component;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textview.MaterialTextView;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.view.SwiggyImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class FestiveYGTIComponent$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, in.swiggy.android.widget_instamart_item.databinding.f> {
    public static final FestiveYGTIComponent$binding$1 b = new FestiveYGTIComponent$binding$1(2, in.swiggy.android.widget_instamart_item.databinding.f.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/android/widget_instamart_item/databinding/ImCkFestiveYgtiBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.android.widget_instamart_item.f.im_ck_festive_ygti, viewGroup);
        int i2 = in.swiggy.android.widget_instamart_item.e.actual_price;
        MaterialTextView materialTextView = (MaterialTextView) com.facebook.appevents.c.u(viewGroup, i2);
        if (materialTextView != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.add_button;
            FestiveAddButtonV2 festiveAddButtonV2 = (FestiveAddButtonV2) com.facebook.appevents.c.u(viewGroup, i2);
            if (festiveAddButtonV2 != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.background_image;
                SwiggyImageView swiggyImageView = (SwiggyImageView) com.facebook.appevents.c.u(viewGroup, i2);
                if (swiggyImageView != null) {
                    i2 = in.swiggy.android.widget_instamart_item.e.final_price;
                    MaterialTextView materialTextView2 = (MaterialTextView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (materialTextView2 != null) {
                        i2 = in.swiggy.android.widget_instamart_item.e.image_card;
                        ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                        if (imageCard != null) {
                            i2 = in.swiggy.android.widget_instamart_item.e.image_container;
                            FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
                            if (frameLayout != null) {
                                i2 = in.swiggy.android.widget_instamart_item.e.quantity_container;
                                MaterialCardView materialCardView = (MaterialCardView) com.facebook.appevents.c.u(viewGroup, i2);
                                if (materialCardView != null) {
                                    i2 = in.swiggy.android.widget_instamart_item.e.quantity_text;
                                    MaterialTextView materialTextView3 = (MaterialTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (materialTextView3 != null) {
                                        i2 = in.swiggy.android.widget_instamart_item.e.root_container;
                                        if (((ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                                            i2 = in.swiggy.android.widget_instamart_item.e.sold_out_stamp_stub;
                                            ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (viewStub != null) {
                                                i2 = in.swiggy.android.widget_instamart_item.e.text_container;
                                                LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                                if (linearLayout != null) {
                                                    i2 = in.swiggy.android.widget_instamart_item.e.title;
                                                    MaterialTextView materialTextView4 = (MaterialTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                    if (materialTextView4 != null) {
                                                        return new in.swiggy.android.widget_instamart_item.databinding.f(viewGroup, materialTextView, festiveAddButtonV2, swiggyImageView, materialTextView2, imageCard, frameLayout, materialCardView, materialTextView3, viewStub, linearLayout, materialTextView4);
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
