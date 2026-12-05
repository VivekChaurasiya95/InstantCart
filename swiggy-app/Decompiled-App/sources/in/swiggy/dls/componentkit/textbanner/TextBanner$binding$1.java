package in.swiggy.dls.componentkit.textbanner;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.Group;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.p2;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class TextBanner$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, p2> {
    public static final TextBanner$binding$1 b = new TextBanner$binding$1(2, p2.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkTextBannerBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        View viewU2;
        View viewU3;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_text_banner, viewGroup);
        int i2 = g.action_icon;
        DlsIcon dlsIcon = (DlsIcon) com.facebook.appevents.c.u(viewGroup, i2);
        if (dlsIcon != null) {
            i2 = g.bottom_barrier;
            if (((Barrier) com.facebook.appevents.c.u(viewGroup, i2)) != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = g.dummy_view))) != null && (viewU2 = com.facebook.appevents.c.u(viewGroup, (i2 = g.dummy_view_2))) != null) {
                i2 = g.subtext_text;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                if (dlsTextView != null) {
                    i2 = g.subtitle_color_background;
                    CardContainer cardContainer = (CardContainer) com.facebook.appevents.c.u(viewGroup, i2);
                    if (cardContainer != null) {
                        i2 = g.subtitle_group;
                        Group group = (Group) com.facebook.appevents.c.u(viewGroup, i2);
                        if (group != null && (viewU3 = com.facebook.appevents.c.u(viewGroup, (i2 = g.text_banner_background))) != null) {
                            i2 = g.text_banner_image;
                            ImageView imageView = (ImageView) com.facebook.appevents.c.u(viewGroup, i2);
                            if (imageView != null) {
                                i2 = g.text_banner_text;
                                DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                if (dlsTextView2 != null) {
                                    return new p2(viewGroup, dlsIcon, viewU, viewU2, dlsTextView, cardContainer, group, viewU3, imageView, dlsTextView2);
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
