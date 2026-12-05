package in.swiggy.dls.componentkit.addressSelector;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.e0;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class ImAddressSelectorItem$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, e0> {
    public static final ImAddressSelectorItem$binding$1 b = new ImAddressSelectorItem$binding$1(2, e0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkImAddressBarBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        View viewU2;
        View viewU3;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_im_address_bar, viewGroup);
        int i2 = g.address_icon;
        DlsIcon dlsIcon = (DlsIcon) com.facebook.appevents.c.u(viewGroup, i2);
        if (dlsIcon != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = g.address_selector_area))) != null) {
            i2 = g.address_text;
            if (((ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                i2 = g.dls_ck_constraintlayout;
                if (((ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                    i2 = g.dls_ck_linearlayout;
                    if (((LinearLayout) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                        i2 = g.drop_down_iv;
                        DlsIcon dlsIcon2 = (DlsIcon) com.facebook.appevents.c.u(viewGroup, i2);
                        if (dlsIcon2 != null) {
                            i2 = g.profile_iv;
                            AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                            if (appCompatImageView != null && (viewU2 = com.facebook.appevents.c.u(viewGroup, (i2 = g.profile_notfication_iv))) != null && (viewU3 = com.facebook.appevents.c.u(viewGroup, (i2 = g.pulseEffectView))) != null) {
                                i2 = g.selector_iv;
                                DlsIcon dlsIcon3 = (DlsIcon) com.facebook.appevents.c.u(viewGroup, i2);
                                if (dlsIcon3 != null) {
                                    i2 = g.sla;
                                    LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (linearLayout != null) {
                                        i2 = g.sla_time;
                                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (dlsTextView != null) {
                                            i2 = g.sla_unit;
                                            DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (dlsTextView2 != null) {
                                                i2 = g.subtitle_tv;
                                                DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                if (dlsTextView3 != null) {
                                                    i2 = g.swiggy_one_iv;
                                                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
                                                    if (appCompatImageView2 != null) {
                                                        i2 = g.swiggy_one_lottie_stub;
                                                        ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(viewGroup, i2);
                                                        if (viewStub != null) {
                                                            i2 = g.title_tv;
                                                            DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                            if (dlsTextView4 != null) {
                                                                i2 = g.unserviceable_drop_down_iv;
                                                                DlsIcon dlsIcon4 = (DlsIcon) com.facebook.appevents.c.u(viewGroup, i2);
                                                                if (dlsIcon4 != null) {
                                                                    i2 = g.unserviceable_tv;
                                                                    DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                                                    if (dlsTextView5 != null) {
                                                                        return new e0(viewGroup, dlsIcon, viewU, dlsIcon2, appCompatImageView, viewU2, viewU3, dlsIcon3, linearLayout, dlsTextView, dlsTextView2, dlsTextView3, appCompatImageView2, viewStub, dlsTextView4, dlsIcon4, dlsTextView5);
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
