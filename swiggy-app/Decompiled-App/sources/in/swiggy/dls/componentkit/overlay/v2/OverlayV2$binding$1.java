package in.swiggy.dls.componentkit.overlay.v2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Guideline;
import in.swiggy.android.dls.textview.SpannableTextView;
import in.swiggy.dls.componentkit.databinding.p0;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class OverlayV2$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, p0> {
    public static final OverlayV2$binding$1 b = new OverlayV2$binding$1(2, p0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkLayoutOverlayV2Binding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_layout_overlay_v2, viewGroup);
        int i2 = g.ad_icon;
        AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewGroup, i2);
        if (appCompatImageView != null) {
            i2 = g.bottomGuideline;
            Guideline guideline = (Guideline) com.facebook.appevents.c.u(viewGroup, i2);
            if (guideline != null) {
                i2 = g.description;
                SpannableTextView spannableTextView = (SpannableTextView) com.facebook.appevents.c.u(viewGroup, i2);
                if (spannableTextView != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = g.divider))) != null) {
                    i2 = g.end_guideline;
                    Guideline guideline2 = (Guideline) com.facebook.appevents.c.u(viewGroup, i2);
                    if (guideline2 != null) {
                        i2 = g.offerSpan;
                        SpannableTextView spannableTextView2 = (SpannableTextView) com.facebook.appevents.c.u(viewGroup, i2);
                        if (spannableTextView2 != null) {
                            i2 = g.overline;
                            SpannableTextView spannableTextView3 = (SpannableTextView) com.facebook.appevents.c.u(viewGroup, i2);
                            if (spannableTextView3 != null) {
                                i2 = g.start_guideline;
                                Guideline guideline3 = (Guideline) com.facebook.appevents.c.u(viewGroup, i2);
                                if (guideline3 != null) {
                                    i2 = g.title;
                                    SpannableTextView spannableTextView4 = (SpannableTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (spannableTextView4 != null) {
                                        return new p0(viewGroup, appCompatImageView, guideline, spannableTextView, viewU, guideline2, spannableTextView2, spannableTextView3, guideline3, spannableTextView4);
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
