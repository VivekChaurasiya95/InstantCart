package in.swiggy.dls.componentkit.nuggets.imagechicletcard;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.textview.MaterialTextView;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.onelabel.OneBanner;
import in.swiggy.dls.componentkit.databinding.l0;
import in.swiggy.dls.componentkit.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class ImageChicletCard$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, l0> {
    public static final ImageChicletCard$binding$1 b = new ImageChicletCard$binding$1(2, l0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkLayoutImageChicletCardBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_layout_image_chiclet_card, viewGroup);
        int i2 = in.swiggy.dls.componentkit.g.ad_tag_secondary;
        MaterialTextView materialTextView = (MaterialTextView) com.facebook.appevents.c.u(viewGroup, i2);
        if (materialTextView != null) {
            i2 = in.swiggy.dls.componentkit.g.chiclet_image_card;
            ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
            if (imageCard != null) {
                i2 = in.swiggy.dls.componentkit.g.list_item_fav_icon;
                if (((FrameLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.list_item_fav_image))) != null) {
                    AppCompatImageView appCompatImageView = (AppCompatImageView) viewU;
                    in.swiggy.android.blpathways.databinding.g gVar = new in.swiggy.android.blpathways.databinding.g(appCompatImageView, appCompatImageView, 1);
                    i2 = in.swiggy.dls.componentkit.g.list_item_fav_lottie_stub;
                    ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                    if (viewStub != null) {
                        i2 = in.swiggy.dls.componentkit.g.oneBanner;
                        OneBanner oneBanner = (OneBanner) com.facebook.appevents.c.u(viewGroup, i2);
                        if (oneBanner != null) {
                            return new l0(viewGroup, materialTextView, imageCard, gVar, viewStub, oneBanner);
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
