package in.swiggy.dls.componentkit.nba;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.appevents.c;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.d1;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class NBAItem$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, d1> {
    public static final NBAItem$binding$1 b = new NBAItem$binding$1(2, d1.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkNbaBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_nba, viewGroup);
        int i2 = g.card_container;
        CardContainer cardContainer = (CardContainer) c.u(viewGroup, i2);
        if (cardContainer != null) {
            i2 = g.dish_item_container;
            LinearLayout linearLayout = (LinearLayout) c.u(viewGroup, i2);
            if (linearLayout != null) {
                i2 = g.header_container;
                if (((ConstraintLayout) c.u(viewGroup, i2)) != null) {
                    i2 = g.image_logo;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) c.u(viewGroup, i2);
                    if (appCompatImageView != null) {
                        i2 = g.logo_container;
                        CardContainer cardContainer2 = (CardContainer) c.u(viewGroup, i2);
                        if (cardContainer2 != null) {
                            i2 = g.lottie_logo;
                            DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) c.u(viewGroup, i2);
                            if (dLSLottieAnimationView != null) {
                                i2 = g.nba_container;
                                LinearLayout linearLayout2 = (LinearLayout) c.u(viewGroup, i2);
                                if (linearLayout2 != null) {
                                    i2 = g.nba_cta_container;
                                    LinearLayout linearLayout3 = (LinearLayout) c.u(viewGroup, i2);
                                    if (linearLayout3 != null) {
                                        i2 = g.nba_otp_view_container;
                                        LinearLayout linearLayout4 = (LinearLayout) c.u(viewGroup, i2);
                                        if (linearLayout4 != null) {
                                            i2 = g.nba_primary_cta;
                                            ComposeView composeView = (ComposeView) c.u(viewGroup, i2);
                                            if (composeView != null) {
                                                i2 = g.nba_secondary_cta;
                                                ComposeView composeView2 = (ComposeView) c.u(viewGroup, i2);
                                                if (composeView2 != null) {
                                                    i2 = g.nba_subtitle;
                                                    DlsTextView dlsTextView = (DlsTextView) c.u(viewGroup, i2);
                                                    if (dlsTextView != null) {
                                                        i2 = g.nba_title;
                                                        DlsTextView dlsTextView2 = (DlsTextView) c.u(viewGroup, i2);
                                                        if (dlsTextView2 != null) {
                                                            return new d1(viewGroup, cardContainer, linearLayout, appCompatImageView, cardContainer2, dLSLottieAnimationView, linearLayout2, linearLayout3, linearLayout4, composeView, composeView2, dlsTextView, dlsTextView2);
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
