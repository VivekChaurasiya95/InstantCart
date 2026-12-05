package in.swiggy.dls.do_component_kit.offerwidget.v2;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.do_component_kit.databinding.n0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class AddonOfferItemV2$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, n0> {
    public static final AddonOfferItemV2$binding$1 b = new AddonOfferItemV2$binding$1(2, n0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/do_component_kit/databinding/DlsCkLayoutAddonOfferItemV2Binding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(in.swiggy.dls.do_component_kit.g.dls_ck_layout_addon_offer_item_v2, viewGroup);
        int i2 = in.swiggy.dls.do_component_kit.f.offer_description;
        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
        if (dlsTextView != null) {
            i2 = in.swiggy.dls.do_component_kit.f.offer_image;
            ImageView imageView = (ImageView) com.facebook.appevents.c.u(viewGroup, i2);
            if (imageView != null) {
                i2 = in.swiggy.dls.do_component_kit.f.offer_title;
                DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                if (dlsTextView2 != null) {
                    return new n0(viewGroup, dlsTextView, imageView, dlsTextView2);
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
