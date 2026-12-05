package in.swiggy.dls.componentkit.nuggets.logocard;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.appevents.c;
import in.swiggy.android.dls.onelabel.OneBanner;
import in.swiggy.dls.componentkit.databinding.n0;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import in.swiggy.dls.componentkit.overlay.Overlay;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class LogoChicletCard$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, n0> {
    public static final LogoChicletCard$binding$1 b = new LogoChicletCard$binding$1(2, n0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkLayoutLogocardBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_layout_logocard, viewGroup);
        int i2 = g.background_view;
        View viewU = c.u(viewGroup, i2);
        if (viewU != null) {
            i2 = g.logo_image;
            AppCompatImageView appCompatImageView = (AppCompatImageView) c.u(viewGroup, i2);
            if (appCompatImageView != null) {
                i2 = g.oneBanner;
                OneBanner oneBanner = (OneBanner) c.u(viewGroup, i2);
                if (oneBanner != null) {
                    i2 = g.overlay;
                    Overlay overlay = (Overlay) c.u(viewGroup, i2);
                    if (overlay != null) {
                        return new n0(viewGroup, viewU, appCompatImageView, oneBanner, overlay);
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
