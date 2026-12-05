package in.swiggy.dls.componentkit.menuitem;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class MenuHeaderRatingViewV2$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, in.swiggy.dls.componentkit.databinding.y> {
    public static final MenuHeaderRatingViewV2$binding$1 b = new MenuHeaderRatingViewV2$binding$1(2, in.swiggy.dls.componentkit.databinding.y.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkHorizontalMenuHeaderRatingLeftBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.dls.componentkit.i.dls_ck_horizontal_menu_header_rating_left, viewGroup);
        int i2 = in.swiggy.dls.componentkit.g.horizontal_item_rating;
        MaterialTextView materialTextView = (MaterialTextView) com.facebook.appevents.c.u(viewGroup, i2);
        if (materialTextView != null) {
            i2 = in.swiggy.dls.componentkit.g.horizontal_rating_icon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
            if (appCompatImageView != null) {
                i2 = in.swiggy.dls.componentkit.g.rating_card_container;
                if (((ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                    return new in.swiggy.dls.componentkit.databinding.y(viewGroup, materialTextView, appCompatImageView);
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
