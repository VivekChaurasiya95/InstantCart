package in.swiggy.android.widget.instamart.item.component;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class MultiCategoryYmallItemComponent$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, in.swiggy.android.widget_instamart_item.databinding.f0> {
    public static final MultiCategoryYmallItemComponent$binding$1 b = new MultiCategoryYmallItemComponent$binding$1(2, in.swiggy.android.widget_instamart_item.databinding.f0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/android/widget_instamart_item/databinding/ImCkYmalCollectionItemBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        View viewU2;
        View viewU3;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.android.widget_instamart_item.f.im_ck_ymal_collection_item, viewGroup);
        int i2 = in.swiggy.android.widget_instamart_item.e.card_container;
        CardView cardView = (CardView) com.facebook.appevents.c.u(viewGroup, i2);
        if (cardView != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.image_card_primary;
            ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
            if (imageCard != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.image_card_primary_frame;
                FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
                if (frameLayout != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.android.widget_instamart_item.e.image_card_primary_gradient))) != null) {
                    i2 = in.swiggy.android.widget_instamart_item.e.image_card_primary_number;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (appCompatImageView != null) {
                        i2 = in.swiggy.android.widget_instamart_item.e.image_card_secondary;
                        ImageCard imageCard2 = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                        if (imageCard2 != null) {
                            i2 = in.swiggy.android.widget_instamart_item.e.image_card_secondary_frame;
                            FrameLayout frameLayout2 = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
                            if (frameLayout2 != null && (viewU2 = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.android.widget_instamart_item.e.image_card_secondary_gradient))) != null) {
                                i2 = in.swiggy.android.widget_instamart_item.e.image_card_secondary_number;
                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                if (appCompatImageView2 != null) {
                                    i2 = in.swiggy.android.widget_instamart_item.e.image_card_tertiary;
                                    ImageCard imageCard3 = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (imageCard3 != null) {
                                        i2 = in.swiggy.android.widget_instamart_item.e.image_card_tertiary_frame;
                                        FrameLayout frameLayout3 = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (frameLayout3 != null && (viewU3 = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.android.widget_instamart_item.e.image_card_tertiary_gradient))) != null) {
                                            i2 = in.swiggy.android.widget_instamart_item.e.image_card_tertiary_number;
                                            AppCompatImageView appCompatImageView3 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (appCompatImageView3 != null) {
                                                i2 = in.swiggy.android.widget_instamart_item.e.primary_image_container;
                                                LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                                if (linearLayout != null) {
                                                    i2 = in.swiggy.android.widget_instamart_item.e.secondary_image_container;
                                                    LinearLayout linearLayout2 = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                                    if (linearLayout2 != null) {
                                                        i2 = in.swiggy.android.widget_instamart_item.e.subtitle;
                                                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                        if (dlsTextView != null) {
                                                            i2 = in.swiggy.android.widget_instamart_item.e.tertiary_image_container;
                                                            LinearLayout linearLayout3 = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                                            if (linearLayout3 != null) {
                                                                i2 = in.swiggy.android.widget_instamart_item.e.theme_image;
                                                                ImageCard imageCard4 = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                                                                if (imageCard4 != null) {
                                                                    i2 = in.swiggy.android.widget_instamart_item.e.title;
                                                                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                    if (dlsTextView2 != null) {
                                                                        i2 = in.swiggy.android.widget_instamart_item.e.titleContainer;
                                                                        LinearLayout linearLayout4 = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                                                        if (linearLayout4 != null) {
                                                                            i2 = in.swiggy.android.widget_instamart_item.e.title_primary;
                                                                            DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                            if (dlsTextView3 != null) {
                                                                                i2 = in.swiggy.android.widget_instamart_item.e.title_secondary;
                                                                                DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                if (dlsTextView4 != null) {
                                                                                    i2 = in.swiggy.android.widget_instamart_item.e.title_tertiary;
                                                                                    DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                                    if (dlsTextView5 != null) {
                                                                                        return new in.swiggy.android.widget_instamart_item.databinding.f0(viewGroup, cardView, imageCard, frameLayout, viewU, appCompatImageView, imageCard2, frameLayout2, viewU2, appCompatImageView2, imageCard3, frameLayout3, viewU3, appCompatImageView3, linearLayout, linearLayout2, dlsTextView, linearLayout3, imageCard4, dlsTextView2, linearLayout4, dlsTextView3, dlsTextView4, dlsTextView5);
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
