package in.swiggy.dls.im.componentkit.items.productRating;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.appevents.c;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.d;
import in.swiggy.dls.im.componentkit.databinding.j;
import in.swiggy.dls.im.componentkit.e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class IMProductRating$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, j> {
    public static final IMProductRating$binding$1 b = new IMProductRating$binding$1(2, j.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/im/componentkit/databinding/ImCkProductItemRatingBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(e.im_ck_product_item_rating, viewGroup);
        int i2 = d.menu_item_rating;
        DlsTextView dlsTextView = (DlsTextView) c.u(viewGroup, i2);
        if (dlsTextView != null) {
            i2 = d.menu_item_rating_count;
            DlsTextView dlsTextView2 = (DlsTextView) c.u(viewGroup, i2);
            if (dlsTextView2 != null) {
                i2 = d.menu_rating_icon;
                AppCompatImageView appCompatImageView = (AppCompatImageView) c.u(viewGroup, i2);
                if (appCompatImageView != null) {
                    i2 = d.rating_card_container;
                    LinearLayout linearLayout = (LinearLayout) c.u(viewGroup, i2);
                    if (linearLayout != null && (viewU = c.u(viewGroup, (i2 = d.spacer_view))) != null) {
                        return new j(viewGroup, dlsTextView, dlsTextView2, appCompatImageView, linearLayout, viewU);
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
