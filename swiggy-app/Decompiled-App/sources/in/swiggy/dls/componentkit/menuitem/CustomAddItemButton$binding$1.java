package in.swiggy.dls.componentkit.menuitem;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.a11y.UntouchableView;
import in.swiggy.android.dls.addbutton.QuantityTextSwitcher;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class CustomAddItemButton$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, in.swiggy.dls.componentkit.databinding.i> {
    public static final CustomAddItemButton$binding$1 b = new CustomAddItemButton$binding$1(2, in.swiggy.dls.componentkit.databinding.i.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkCustomAddItemButtonBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        View viewU2;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.dls.componentkit.i.dls_ck_custom_add_item_button, viewGroup);
        int i2 = in.swiggy.dls.componentkit.g.button_container;
        ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2);
        if (constraintLayout != null) {
            i2 = in.swiggy.dls.componentkit.g.button_text;
            QuantityTextSwitcher quantityTextSwitcher = (QuantityTextSwitcher) com.facebook.appevents.c.u(viewGroup, i2);
            if (quantityTextSwitcher != null) {
                i2 = in.swiggy.dls.componentkit.g.cart_button;
                UntouchableView untouchableView = (UntouchableView) com.facebook.appevents.c.u(viewGroup, i2);
                if (untouchableView != null) {
                    i2 = in.swiggy.dls.componentkit.g.decrement_button;
                    ImageView imageView = (ImageView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (imageView != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.decrement_button_touch_target))) != null) {
                        i2 = in.swiggy.dls.componentkit.g.helper_text;
                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                        if (dlsTextView != null) {
                            i2 = in.swiggy.dls.componentkit.g.increment_button;
                            ImageView imageView2 = (ImageView) com.facebook.appevents.c.u(viewGroup, i2);
                            if (imageView2 != null && (viewU2 = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.increment_button_touch_target))) != null) {
                                return new in.swiggy.dls.componentkit.databinding.i(viewGroup, constraintLayout, quantityTextSwitcher, untouchableView, imageView, viewU, dlsTextView, imageView2, viewU2);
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
