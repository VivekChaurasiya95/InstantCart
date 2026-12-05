package in.swiggy.dls.componentkit.orderitemscallout;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.Barrier;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.q1;
import in.swiggy.dls.componentkit.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class DlsCkOrderItemsCalloutView$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, q1> {
    public static final DlsCkOrderItemsCalloutView$binding$1 b = new DlsCkOrderItemsCalloutView$binding$1(2, q1.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkOrderItemsCalloutViewBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_order_items_callout_view, viewGroup);
        int i2 = in.swiggy.dls.componentkit.g.content_bottom_barrier;
        if (((Barrier) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
            i2 = in.swiggy.dls.componentkit.g.footer_btn;
            ComposeView composeView = (ComposeView) com.facebook.appevents.c.u(viewGroup, i2);
            if (composeView != null) {
                i2 = in.swiggy.dls.componentkit.g.footer_message_tv;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                if (dlsTextView != null) {
                    i2 = in.swiggy.dls.componentkit.g.header_subtitle_tv;
                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (dlsTextView2 != null) {
                        i2 = in.swiggy.dls.componentkit.g.header_title_tv;
                        DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                        if (dlsTextView3 != null) {
                            i2 = in.swiggy.dls.componentkit.g.item_groups_container;
                            LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(viewGroup, i2);
                            if (linearLayout != null) {
                                i2 = in.swiggy.dls.componentkit.g.main_container;
                                CardContainer cardContainer = (CardContainer) com.facebook.appevents.c.u(viewGroup, i2);
                                if (cardContainer != null) {
                                    i2 = in.swiggy.dls.componentkit.g.summary_description_tv;
                                    DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                    if (dlsTextView4 != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.summary_divider))) != null) {
                                        i2 = in.swiggy.dls.componentkit.g.summary_label_tv;
                                        DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                        if (dlsTextView5 != null) {
                                            i2 = in.swiggy.dls.componentkit.g.summary_value_tv;
                                            DlsTextView dlsTextView6 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                            if (dlsTextView6 != null) {
                                                return new q1(viewGroup, composeView, dlsTextView, dlsTextView2, dlsTextView3, linearLayout, cardContainer, dlsTextView4, viewU, dlsTextView5, dlsTextView6);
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
