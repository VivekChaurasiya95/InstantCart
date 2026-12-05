package in.swiggy.dls.componentkit.overlay;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.o0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class Overlay$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, o0> {
    public static final Overlay$binding$1 b = new Overlay$binding$1(2, o0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkLayoutOverlayBinding;", 0);

    /* JADX WARN: Code duplicated, block: B:50:0x0120 A[ADDED_TO_REGION, PHI: r0
  0x0120: PHI (r0v10 int) = (r0v9 int), (r0v11 int), (r0v12 int), (r0v13 int), (r0v14 int), (r0v15 int), (r0v16 int) binds: [B:7:0x0031, B:9:0x003b, B:11:0x0045, B:13:0x004f, B:15:0x0059, B:17:0x0063, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE], REMOVE] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        Object obj3;
        View viewU;
        View viewU2;
        View viewU3;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.dls.componentkit.i.dls_ck_layout_overlay, viewGroup);
        int i2 = in.swiggy.dls.componentkit.g.ad_icon;
        AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
        if (appCompatImageView != null) {
            i2 = in.swiggy.dls.componentkit.g.ad_icon_barrier;
            if (((Barrier) com.facebook.appevents.c.u(viewGroup, i2)) == null || (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.ad_icon_shadow))) == null) {
                str = "Missing required view with ID: ";
                obj3 = null;
            } else {
                i2 = in.swiggy.dls.componentkit.g.description;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                if (dlsTextView != null) {
                    i2 = in.swiggy.dls.componentkit.g.description2;
                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (dlsTextView2 != null) {
                        i2 = in.swiggy.dls.componentkit.g.description_icon;
                        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) com.facebook.appevents.c.u(viewGroup, i2);
                        if (dLSLottieAnimationView != null) {
                            i2 = in.swiggy.dls.componentkit.g.description_icon2;
                            DLSLottieAnimationView dLSLottieAnimationView2 = (DLSLottieAnimationView) com.facebook.appevents.c.u(viewGroup, i2);
                            if (dLSLottieAnimationView2 != null) {
                                i2 = in.swiggy.dls.componentkit.g.fade_text;
                                DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                if (dlsTextView3 != null) {
                                    i2 = in.swiggy.dls.componentkit.g.icon;
                                    DLSLottieAnimationView dLSLottieAnimationView3 = (DLSLottieAnimationView) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (dLSLottieAnimationView3 != null && (viewU2 = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.menu_icon_angular_gradient))) != null && (viewU3 = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.offer_layout))) != null) {
                                        int i3 = in.swiggy.dls.componentkit.g.divider;
                                        View viewU4 = com.facebook.appevents.c.u(viewU3, i3);
                                        if (viewU4 != null) {
                                            ConstraintLayout constraintLayout = (ConstraintLayout) viewU3;
                                            i3 = in.swiggy.dls.componentkit.g.offer_text;
                                            DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(viewU3, i3);
                                            if (dlsTextView4 != null) {
                                                i3 = in.swiggy.dls.componentkit.g.offers_image;
                                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(viewU3, i3);
                                                if (appCompatImageView2 != null) {
                                                    in.swiggy.android.dls.databinding.e eVar = new in.swiggy.android.dls.databinding.e(constraintLayout, viewU4, constraintLayout, dlsTextView4, appCompatImageView2, 4);
                                                    i2 = in.swiggy.dls.componentkit.g.overlay_container;
                                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                                    if (constraintLayout2 != null) {
                                                        i2 = in.swiggy.dls.componentkit.g.overline;
                                                        DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                        if (dlsTextView5 != null) {
                                                            i2 = in.swiggy.dls.componentkit.g.plus_seperator;
                                                            DlsTextView dlsTextView6 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                            if (dlsTextView6 != null) {
                                                                i2 = in.swiggy.dls.componentkit.g.plus_text;
                                                                DlsTextView dlsTextView7 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                if (dlsTextView7 != null) {
                                                                    i2 = in.swiggy.dls.componentkit.g.title;
                                                                    DlsTextView dlsTextView8 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                    if (dlsTextView8 != null) {
                                                                        i2 = in.swiggy.dls.componentkit.g.title_icon;
                                                                        DLSLottieAnimationView dLSLottieAnimationView4 = (DLSLottieAnimationView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                        if (dLSLottieAnimationView4 != null) {
                                                                            i2 = in.swiggy.dls.componentkit.g.underline;
                                                                            str = "Missing required view with ID: ";
                                                                            obj3 = null;
                                                                            View viewU5 = com.facebook.appevents.c.u(viewGroup, i2);
                                                                            if (viewU5 != null) {
                                                                                return new o0(viewGroup, appCompatImageView, viewU, dlsTextView, dlsTextView2, dLSLottieAnimationView, dLSLottieAnimationView2, dlsTextView3, dLSLottieAnimationView3, viewU2, eVar, constraintLayout2, dlsTextView5, dlsTextView6, dlsTextView7, dlsTextView8, dLSLottieAnimationView4, viewU5);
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
                                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewU3.getResources().getResourceName(i3)));
                                        return null;
                                    }
                                    str = "Missing required view with ID: ";
                                    obj3 = null;
                                } else {
                                    str = "Missing required view with ID: ";
                                    obj3 = null;
                                }
                            } else {
                                str = "Missing required view with ID: ";
                                obj3 = null;
                            }
                        } else {
                            str = "Missing required view with ID: ";
                            obj3 = null;
                        }
                    } else {
                        str = "Missing required view with ID: ";
                        obj3 = null;
                    }
                } else {
                    str = "Missing required view with ID: ";
                    obj3 = null;
                }
            }
        } else {
            str = "Missing required view with ID: ";
            obj3 = null;
        }
        com.google.gson.internal.c.s(str.concat(viewGroup.getResources().getResourceName(i2)));
        return obj3;
    }
}
