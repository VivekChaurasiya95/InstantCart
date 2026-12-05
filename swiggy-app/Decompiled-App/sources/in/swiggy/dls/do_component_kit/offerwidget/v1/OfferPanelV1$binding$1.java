package in.swiggy.dls.do_component_kit.offerwidget.v1;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.do_component_kit.databinding.v0;
import in.swiggy.dls.do_component_kit.f;
import in.swiggy.dls.do_component_kit.g;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class OfferPanelV1$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, v0> {
    public static final OfferPanelV1$binding$1 b = new OfferPanelV1$binding$1(2, v0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/do_component_kit/databinding/DlsCkLayoutOfferPanelV1Binding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(g.dls_ck_layout_offer_panel_v1, viewGroup);
        int i2 = f.addon_offer_container;
        ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(viewGroup, i2);
        if (constraintLayout != null) {
            i2 = f.addon_pager;
            ViewPager2 viewPager2 = (ViewPager2) com.facebook.appevents.c.u(viewGroup, i2);
            if (viewPager2 != null) {
                i2 = f.addon_pager_indicator;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                if (dlsTextView != null) {
                    i2 = f.addon_title;
                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (dlsTextView2 != null) {
                        i2 = f.main_container;
                        LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i2);
                        if (linearLayout != null) {
                            i2 = f.offer_card;
                            CardContainer cardContainer = (CardContainer) com.facebook.appevents.c.u(viewGroup, i2);
                            if (cardContainer != null) {
                                i2 = f.offer_pager;
                                ViewPager2 viewPager3 = (ViewPager2) com.facebook.appevents.c.u(viewGroup, i2);
                                if (viewPager3 != null) {
                                    i2 = f.offer_panel_title;
                                    DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (dlsTextView3 != null) {
                                        i2 = f.tab_layout;
                                        OfferTabLayoutV1 offerTabLayoutV1 = (OfferTabLayoutV1) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (offerTabLayoutV1 != null) {
                                            return new v0(viewGroup, constraintLayout, viewPager2, dlsTextView, dlsTextView2, linearLayout, cardContainer, viewPager3, dlsTextView3, offerTabLayoutV1);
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
