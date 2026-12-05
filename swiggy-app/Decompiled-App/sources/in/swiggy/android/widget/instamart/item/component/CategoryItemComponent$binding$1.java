package in.swiggy.android.widget.instamart.item.component;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.Guideline;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class CategoryItemComponent$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, in.swiggy.android.widget_instamart_item.databinding.e> {
    public static final CategoryItemComponent$binding$1 b = new CategoryItemComponent$binding$1(2, in.swiggy.android.widget_instamart_item.databinding.e.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/android/widget_instamart_item/databinding/ImCkCategoryCollectionItemBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.android.widget_instamart_item.f.im_ck_category_collection_item, viewGroup);
        int i2 = in.swiggy.android.widget_instamart_item.e.arrow_icon;
        if (((DlsIcon) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.horizontalGuideline;
            Guideline guideline = (Guideline) com.facebook.appevents.c.u(viewGroup, i2);
            if (guideline != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.im_ck_linearlayout;
                if (((LinearLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                    i2 = in.swiggy.android.widget_instamart_item.e.im_ck_linearlayout2;
                    if (((LinearLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                        i2 = in.swiggy.android.widget_instamart_item.e.image_card_primary;
                        ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                        if (imageCard != null) {
                            i2 = in.swiggy.android.widget_instamart_item.e.image_card_secondary;
                            ImageCard imageCard2 = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                            if (imageCard2 != null) {
                                i2 = in.swiggy.android.widget_instamart_item.e.image_card_tertiary;
                                ImageCard imageCard3 = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                                if (imageCard3 != null) {
                                    i2 = in.swiggy.android.widget_instamart_item.e.image_card_v5_01;
                                    ShapeableImageView shapeableImageView = (ShapeableImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (shapeableImageView != null) {
                                        i2 = in.swiggy.android.widget_instamart_item.e.image_card_v5_02;
                                        ShapeableImageView shapeableImageView2 = (ShapeableImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (shapeableImageView2 != null) {
                                            i2 = in.swiggy.android.widget_instamart_item.e.image_card_v5_03;
                                            ShapeableImageView shapeableImageView3 = (ShapeableImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (shapeableImageView3 != null) {
                                                i2 = in.swiggy.android.widget_instamart_item.e.image_card_v5_04;
                                                ShapeableImageView shapeableImageView4 = (ShapeableImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                                if (shapeableImageView4 != null) {
                                                    i2 = in.swiggy.android.widget_instamart_item.e.image_container;
                                                    CardContainer cardContainer = (CardContainer) com.facebook.appevents.c.u(viewGroup, i2);
                                                    if (cardContainer != null) {
                                                        i2 = in.swiggy.android.widget_instamart_item.e.image_container_ygti_v5;
                                                        CardContainer cardContainer2 = (CardContainer) com.facebook.appevents.c.u(viewGroup, i2);
                                                        if (cardContainer2 != null) {
                                                            i2 = in.swiggy.android.widget_instamart_item.e.item_count;
                                                            DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                            if (dlsTextView != null) {
                                                                i2 = in.swiggy.android.widget_instamart_item.e.item_count_container;
                                                                CardContainer cardContainer3 = (CardContainer) com.facebook.appevents.c.u(viewGroup, i2);
                                                                if (cardContainer3 != null) {
                                                                    i2 = in.swiggy.android.widget_instamart_item.e.item_count_container_v5;
                                                                    CardContainer cardContainer4 = (CardContainer) com.facebook.appevents.c.u(viewGroup, i2);
                                                                    if (cardContainer4 != null) {
                                                                        i2 = in.swiggy.android.widget_instamart_item.e.item_count_v5;
                                                                        DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                        if (dlsTextView2 != null) {
                                                                            i2 = in.swiggy.android.widget_instamart_item.e.title;
                                                                            DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                            if (dlsTextView3 != null) {
                                                                                i2 = in.swiggy.android.widget_instamart_item.e.title_v5;
                                                                                DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                if (dlsTextView4 != null) {
                                                                                    i2 = in.swiggy.android.widget_instamart_item.e.title_v5_linear_layout;
                                                                                    if (((LinearLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                                                                                        i2 = in.swiggy.android.widget_instamart_item.e.verticalGuideline;
                                                                                        Guideline guideline2 = (Guideline) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                        if (guideline2 != null) {
                                                                                            return new in.swiggy.android.widget_instamart_item.databinding.e(viewGroup, guideline, imageCard, imageCard2, imageCard3, shapeableImageView, shapeableImageView2, shapeableImageView3, shapeableImageView4, cardContainer, cardContainer2, dlsTextView, cardContainer3, cardContainer4, dlsTextView2, dlsTextView3, dlsTextView4, guideline2);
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
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
