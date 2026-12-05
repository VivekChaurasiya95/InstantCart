package in.swiggy.dls.componentkit.ads.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.appevents.c;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAdView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.dls.componentkit.databinding.c1;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class NativeAdsView$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, c1> {
    public static final NativeAdsView$binding$1 b = new NativeAdsView$binding$1(2, c1.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkNativeAdBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_native_ad, viewGroup);
        int i2 = g.ad_icon;
        AppCompatImageView appCompatImageView = (AppCompatImageView) c.u(viewGroup, i2);
        if (appCompatImageView != null) {
            i2 = g.ad_root;
            CardContainer cardContainer = (CardContainer) c.u(viewGroup, i2);
            if (cardContainer != null) {
                i2 = g.media_view;
                MediaView mediaView = (MediaView) c.u(viewGroup, i2);
                if (mediaView != null) {
                    i2 = g.native_ad_view;
                    NativeAdView nativeAdView = (NativeAdView) c.u(viewGroup, i2);
                    if (nativeAdView != null) {
                        i2 = g.shimmer_layout;
                        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) c.u(viewGroup, i2);
                        if (shimmerFrameLayout != null) {
                            return new c1(viewGroup, appCompatImageView, cardContainer, mediaView, nativeAdView, shimmerFrameLayout);
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
