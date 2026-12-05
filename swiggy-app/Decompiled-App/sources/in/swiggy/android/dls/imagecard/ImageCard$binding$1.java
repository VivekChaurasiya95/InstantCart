package in.swiggy.android.dls.imagecard;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.facebook.appevents.c;
import in.swiggy.android.dls.databinding.i;
import in.swiggy.android.dls.k;
import in.swiggy.android.dls.m;
import in.swiggy.android.dls.utils.AsyncViewStub;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public /* synthetic */ class ImageCard$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, i> {
    public static final ImageCard$binding$1 b = new ImageCard$binding$1(2, i.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/android/dls/databinding/LayoutImagecardBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(m.layout_imagecard, viewGroup);
        int i2 = k.imageView;
        ImageView imageView = (ImageView) c.u(viewGroup, i2);
        if (imageView != null) {
            i2 = k.overlayHolder;
            LinearLayout linearLayout = (LinearLayout) c.u(viewGroup, i2);
            if (linearLayout != null) {
                i2 = k.overlayStub;
                ViewStub viewStub = (ViewStub) c.u(viewGroup, i2);
                if (viewStub != null) {
                    i2 = k.overlayStubAsync;
                    AsyncViewStub asyncViewStub = (AsyncViewStub) c.u(viewGroup, i2);
                    if (asyncViewStub != null) {
                        return new i(viewGroup, imageView, linearLayout, viewStub, asyncViewStub);
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
