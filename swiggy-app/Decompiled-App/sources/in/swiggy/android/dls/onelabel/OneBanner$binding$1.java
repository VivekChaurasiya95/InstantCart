package in.swiggy.android.dls.onelabel;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import in.swiggy.android.dls.databinding.k;
import in.swiggy.android.dls.m;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public /* synthetic */ class OneBanner$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, k> {
    public static final OneBanner$binding$1 b = new OneBanner$binding$1(2, k.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/android/dls/databinding/LayoutOneBannerBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(m.layout_one_banner, viewGroup);
        int i2 = in.swiggy.android.dls.k.one_banner_component_logo;
        ImageView imageView = (ImageView) com.facebook.appevents.c.u(viewGroup, i2);
        if (imageView != null) {
            i2 = in.swiggy.android.dls.k.one_banner_component_text;
            DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
            if (dlsTextView != null) {
                return new k(viewGroup, imageView, dlsTextView);
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
