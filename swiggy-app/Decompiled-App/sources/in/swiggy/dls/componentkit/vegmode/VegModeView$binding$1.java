package in.swiggy.dls.componentkit.vegmode;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.u2;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class VegModeView$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, u2> {
    public static final VegModeView$binding$1 b = new VegModeView$binding$1(2, u2.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkVegModeBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        View viewU2;
        View viewU3;
        View viewU4;
        View viewU5;
        View viewU6;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_veg_mode, viewGroup);
        int i2 = g.guideline;
        if (((Guideline) com.facebook.appevents.c.u(viewGroup, i2)) != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = g.pulseEffectView))) != null) {
            i2 = g.toggle_indicator;
            FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
            if (frameLayout != null && (viewU2 = com.facebook.appevents.c.u(viewGroup, (i2 = g.toggle_indicator_off))) != null && (viewU3 = com.facebook.appevents.c.u(viewGroup, (i2 = g.toggle_indicator_pure_veg))) != null && (viewU4 = com.facebook.appevents.c.u(viewGroup, (i2 = g.toggle_indicator_veg))) != null) {
                i2 = g.toggle_layout;
                FrameLayout frameLayout2 = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
                if (frameLayout2 != null && (viewU5 = com.facebook.appevents.c.u(viewGroup, (i2 = g.toggle_off_bg))) != null && (viewU6 = com.facebook.appevents.c.u(viewGroup, (i2 = g.toggle_on_bg))) != null) {
                    i2 = g.tv_veg_mode;
                    DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (dlsTextView != null) {
                        i2 = g.veg_mode_inner_view;
                        ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2);
                        if (constraintLayout != null) {
                            i2 = g.veg_mode_view;
                            LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i2);
                            if (linearLayout != null) {
                                return new u2(viewGroup, viewU, frameLayout, viewU2, viewU3, viewU4, frameLayout2, viewU5, viewU6, dlsTextView, constraintLayout, linearLayout);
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
