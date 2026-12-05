package in.swiggy.dls.do_component_kit.offerwidget.v1;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import in.swiggy.dls.do_component_kit.databinding.b1;
import in.swiggy.dls.do_component_kit.f;
import in.swiggy.dls.do_component_kit.g;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class OfferTabbedPageV1$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, b1> {
    public static final OfferTabbedPageV1$binding$1 b = new OfferTabbedPageV1$binding$1(2, b1.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/do_component_kit/databinding/DlsCkLayoutTabbedOfferPageBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(g.dls_ck_layout_tabbed_offer_page, viewGroup);
        int i2 = f.dot_indicator;
        DotIndicator dotIndicator = (DotIndicator) com.facebook.appevents.c.u(viewGroup, i2);
        if (dotIndicator != null) {
            i2 = f.pager;
            ViewPager2 viewPager2 = (ViewPager2) com.facebook.appevents.c.u(viewGroup, i2);
            if (viewPager2 != null) {
                return new b1(viewGroup, dotIndicator, viewPager2);
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i2)));
        return null;
    }
}
