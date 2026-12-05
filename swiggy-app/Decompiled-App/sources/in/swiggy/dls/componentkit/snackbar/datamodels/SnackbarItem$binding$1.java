package in.swiggy.dls.componentkit.snackbar.datamodels;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.l2;
import in.swiggy.dls.componentkit.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class SnackbarItem$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, l2> {
    public static final SnackbarItem$binding$1 b = new SnackbarItem$binding$1(2, l2.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkSnackbarBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_snackbar, viewGroup);
        int i2 = in.swiggy.dls.componentkit.g.cl_snackbar;
        ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2);
        if (constraintLayout != null) {
            i2 = in.swiggy.dls.componentkit.g.fl_lhs_layout;
            FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
            if (frameLayout != null) {
                i2 = in.swiggy.dls.componentkit.g.fl_rhs_layout;
                FrameLayout frameLayout2 = (FrameLayout) com.facebook.appevents.c.u(viewGroup, i2);
                if (frameLayout2 != null) {
                    i2 = in.swiggy.dls.componentkit.g.lhs_cta;
                    DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (dlsTextView != null) {
                        i2 = in.swiggy.dls.componentkit.g.lhs_icon;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                        if (appCompatImageView != null) {
                            i2 = in.swiggy.dls.componentkit.g.lhs_lottie;
                            DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) com.facebook.appevents.c.u(viewGroup, i2);
                            if (dLSLottieAnimationView != null) {
                                i2 = in.swiggy.dls.componentkit.g.rhs_cta;
                                DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                if (dlsTextView2 != null) {
                                    i2 = in.swiggy.dls.componentkit.g.rhs_icon;
                                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (appCompatImageView2 != null) {
                                        i2 = in.swiggy.dls.componentkit.g.rhs_lottie;
                                        DLSLottieAnimationView dLSLottieAnimationView2 = (DLSLottieAnimationView) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (dLSLottieAnimationView2 != null) {
                                            i2 = in.swiggy.dls.componentkit.g.snackbar_text;
                                            DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (dlsTextView3 != null) {
                                                return new l2(viewGroup, constraintLayout, frameLayout, frameLayout2, dlsTextView, appCompatImageView, dLSLottieAnimationView, dlsTextView2, appCompatImageView2, dLSLottieAnimationView2, dlsTextView3);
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
