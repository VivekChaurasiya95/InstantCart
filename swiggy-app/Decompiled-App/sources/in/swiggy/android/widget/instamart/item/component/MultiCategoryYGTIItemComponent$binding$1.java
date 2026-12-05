package in.swiggy.android.widget.instamart.item.component;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class MultiCategoryYGTIItemComponent$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, in.swiggy.android.widget_instamart_item.databinding.d0> {
    public static final MultiCategoryYGTIItemComponent$binding$1 b = new MultiCategoryYGTIItemComponent$binding$1(2, in.swiggy.android.widget_instamart_item.databinding.d0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/android/widget_instamart_item/databinding/ImCkYgtiCollectionItemBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.android.widget_instamart_item.f.im_ck_ygti_collection_item, viewGroup);
        int i2 = in.swiggy.android.widget_instamart_item.e.backgroundImage;
        AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
        if (appCompatImageView != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.card_container;
            ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2);
            if (constraintLayout != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.imageCard1;
                ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                if (imageCard != null) {
                    i2 = in.swiggy.android.widget_instamart_item.e.imageCard2;
                    ImageCard imageCard2 = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                    if (imageCard2 != null) {
                        i2 = in.swiggy.android.widget_instamart_item.e.imageCard3;
                        ImageCard imageCard3 = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                        if (imageCard3 != null) {
                            i2 = in.swiggy.android.widget_instamart_item.e.imageCard4;
                            ImageCard imageCard4 = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                            if (imageCard4 != null) {
                                i2 = in.swiggy.android.widget_instamart_item.e.outer_background_image;
                                ShapeableImageView shapeableImageView = (ShapeableImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                if (shapeableImageView != null) {
                                    i2 = in.swiggy.android.widget_instamart_item.e.subtitle;
                                    DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (dlsTextView != null) {
                                        i2 = in.swiggy.android.widget_instamart_item.e.subtitle_container;
                                        FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (frameLayout != null) {
                                            i2 = in.swiggy.android.widget_instamart_item.e.title;
                                            DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (dlsTextView2 != null) {
                                                return new in.swiggy.android.widget_instamart_item.databinding.d0(viewGroup, appCompatImageView, constraintLayout, imageCard, imageCard2, imageCard3, imageCard4, shapeableImageView, dlsTextView, frameLayout, dlsTextView2);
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
