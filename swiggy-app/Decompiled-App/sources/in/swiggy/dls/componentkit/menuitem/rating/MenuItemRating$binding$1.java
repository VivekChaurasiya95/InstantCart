package in.swiggy.dls.componentkit.menuitem.rating;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.z0;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class MenuItemRating$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, z0> {
    public static final MenuItemRating$binding$1 b = new MenuItemRating$binding$1(2, z0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkMenuItemRatingBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_menu_item_rating, viewGroup);
        int i2 = g.menu_item_rating;
        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
        if (dlsTextView != null) {
            i2 = g.menu_item_rating_count;
            DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
            if (dlsTextView2 != null) {
                i2 = g.menu_rating_icon;
                AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                if (appCompatImageView != null) {
                    i2 = g.rating_card_container;
                    ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2);
                    if (constraintLayout != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = g.spacer_view))) != null) {
                        return new z0(viewGroup, dlsTextView, dlsTextView2, appCompatImageView, constraintLayout, viewU);
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
