package in.swiggy.android.dls.addbutton;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.a11y.UntouchableView;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public /* synthetic */ class AddItemButtonV2$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, in.swiggy.android.dls.databinding.b> {
    public static final AddItemButtonV2$binding$1 b = new AddItemButtonV2$binding$1(2, in.swiggy.android.dls.databinding.b.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/android/dls/databinding/AddButtonV2Binding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        View viewU2;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.android.dls.m.add_button_v2, viewGroup);
        int i2 = in.swiggy.android.dls.k.button_container;
        ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2);
        if (constraintLayout != null) {
            i2 = in.swiggy.android.dls.k.cart_button;
            UntouchableView untouchableView = (UntouchableView) com.facebook.appevents.c.u(viewGroup, i2);
            if (untouchableView != null) {
                i2 = in.swiggy.android.dls.k.decrement_button;
                ImageView imageView = (ImageView) com.facebook.appevents.c.u(viewGroup, i2);
                if (imageView != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.android.dls.k.decrement_button_touch_target))) != null) {
                    i2 = in.swiggy.android.dls.k.helper_text;
                    DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (dlsTextView != null) {
                        i2 = in.swiggy.android.dls.k.increment_button;
                        ImageView imageView2 = (ImageView) com.facebook.appevents.c.u(viewGroup, i2);
                        if (imageView2 != null && (viewU2 = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.android.dls.k.increment_button_touch_target))) != null) {
                            i2 = in.swiggy.android.dls.k.lottie_view_stub;
                            ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                            if (viewStub != null) {
                                i2 = in.swiggy.android.dls.k.options_group_stub;
                                ViewStub viewStub2 = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                                if (viewStub2 != null) {
                                    i2 = in.swiggy.android.dls.k.quantity_text_stub;
                                    ViewStub viewStub3 = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (viewStub3 != null) {
                                        return new in.swiggy.android.dls.databinding.b(viewGroup, constraintLayout, untouchableView, imageView, viewU, dlsTextView, imageView2, viewU2, viewStub, viewStub2, viewStub3);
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
