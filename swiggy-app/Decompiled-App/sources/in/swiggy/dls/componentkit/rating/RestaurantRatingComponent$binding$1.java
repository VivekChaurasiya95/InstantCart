package in.swiggy.dls.componentkit.rating;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.appevents.c;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.d2;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class RestaurantRatingComponent$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, d2> {
    public static final RestaurantRatingComponent$binding$1 b = new RestaurantRatingComponent$binding$1(2, d2.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkRestaurantRatingItemBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_restaurant_rating_item, viewGroup);
        int i2 = g.list_item_rating_background;
        View viewU = c.u(viewGroup, i2);
        if (viewU != null) {
            i2 = g.list_item_rating_icon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) c.u(viewGroup, i2);
            if (appCompatImageView != null) {
                i2 = g.list_item_rating_layout;
                FrameLayout frameLayout = (FrameLayout) c.u(viewGroup, i2);
                if (frameLayout != null) {
                    i2 = g.list_item_rating_v2;
                    DlsTextView dlsTextView = (DlsTextView) c.u(viewGroup, i2);
                    if (dlsTextView != null) {
                        return new d2(viewGroup, viewU, appCompatImageView, frameLayout, dlsTextView);
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
