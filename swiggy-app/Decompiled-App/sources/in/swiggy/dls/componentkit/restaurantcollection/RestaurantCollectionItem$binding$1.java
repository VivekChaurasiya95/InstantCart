package in.swiggy.dls.componentkit.restaurantcollection;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.onelabel.OneLabel;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.b2;
import in.swiggy.dls.componentkit.i;
import in.swiggy.dls.componentkit.rating.RestaurantRatingComponent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class RestaurantCollectionItem$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, b2> {
    public static final RestaurantCollectionItem$binding$1 b = new RestaurantCollectionItem$binding$1(2, b2.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkRestaurantCollectionItemBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        View viewU2;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_restaurant_collection_item, viewGroup);
        int i2 = in.swiggy.dls.componentkit.g.collection_item_fav_icon;
        FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
        if (frameLayout != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.collection_item_fav_image))) != null) {
            AppCompatImageView appCompatImageView = (AppCompatImageView) viewU;
            in.swiggy.android.blpathways.databinding.g gVar = new in.swiggy.android.blpathways.databinding.g(appCompatImageView, appCompatImageView, 3);
            i2 = in.swiggy.dls.componentkit.g.collection_item_fav_lottie_stub;
            ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
            if (viewStub != null) {
                i2 = in.swiggy.dls.componentkit.g.description;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                if (dlsTextView != null) {
                    i2 = in.swiggy.dls.componentkit.g.heading;
                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (dlsTextView2 != null) {
                        i2 = in.swiggy.dls.componentkit.g.imageCard;
                        ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
                        if (imageCard != null && (viewU2 = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.list_item_fav_icon_overlay))) != null) {
                            i2 = in.swiggy.dls.componentkit.g.list_item_rating_layout;
                            RestaurantRatingComponent restaurantRatingComponent = (RestaurantRatingComponent) com.facebook.appevents.c.u(viewGroup, i2);
                            if (restaurantRatingComponent != null) {
                                i2 = in.swiggy.dls.componentkit.g.one_label;
                                OneLabel oneLabel = (OneLabel) com.facebook.appevents.c.u(viewGroup, i2);
                                if (oneLabel != null) {
                                    i2 = in.swiggy.dls.componentkit.g.sla_icon;
                                    DlsIcon dlsIcon = (DlsIcon) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (dlsIcon != null) {
                                        i2 = in.swiggy.dls.componentkit.g.subtext1;
                                        DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (dlsTextView3 != null) {
                                            i2 = in.swiggy.dls.componentkit.g.subtext2;
                                            DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (dlsTextView4 != null) {
                                                i2 = in.swiggy.dls.componentkit.g.subtext_container;
                                                if (((ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                                                    i2 = in.swiggy.dls.componentkit.g.subtext_separator;
                                                    DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                    if (dlsTextView5 != null) {
                                                        return new b2(viewGroup, frameLayout, gVar, viewStub, dlsTextView, dlsTextView2, imageCard, viewU2, restaurantRatingComponent, oneLabel, dlsIcon, dlsTextView3, dlsTextView4, dlsTextView5);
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
