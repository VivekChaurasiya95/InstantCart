package in.swiggy.android.widget.instamart.item.component;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class ThreeColumnCardItemComponent$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, in.swiggy.android.widget_instamart_item.databinding.c> {
    public static final ThreeColumnCardItemComponent$binding$1 b = new ThreeColumnCardItemComponent$binding$1(2, in.swiggy.android.widget_instamart_item.databinding.c.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/android/widget_instamart_item/databinding/ImCkBasicItemBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.android.widget_instamart_item.f.im_ck_basic_item, viewGroup);
        int i2 = in.swiggy.android.widget_instamart_item.e.description;
        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
        if (dlsTextView != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.image_card;
            ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(viewGroup, i2);
            if (imageCard != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.image_container;
                CardView cardView = (CardView) com.facebook.appevents.c.u(viewGroup, i2);
                if (cardView != null) {
                    i2 = in.swiggy.android.widget_instamart_item.e.title;
                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (dlsTextView2 != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.android.widget_instamart_item.e.view_similar_container))) != null) {
                        DlsTextView dlsTextView3 = (DlsTextView) viewU;
                        return new in.swiggy.android.widget_instamart_item.databinding.c(viewGroup, dlsTextView, imageCard, cardView, dlsTextView2, new in.swiggy.android.blpathways.databinding.h(dlsTextView3, dlsTextView3, 2));
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
