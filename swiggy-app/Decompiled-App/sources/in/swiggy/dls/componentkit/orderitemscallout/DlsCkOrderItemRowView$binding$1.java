package in.swiggy.dls.componentkit.orderitemscallout;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Barrier;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.p1;
import in.swiggy.dls.componentkit.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DlsCkOrderItemRowView$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, p1> {
    public static final DlsCkOrderItemRowView$binding$1 b = new DlsCkOrderItemRowView$binding$1(2, p1.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/DlsCkOrderItemRowViewBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.dls_ck_order_item_row_view, viewGroup);
        int i2 = in.swiggy.dls.componentkit.g.badge_bg;
        CardContainer cardContainer = (CardContainer) com.facebook.appevents.c.u(viewGroup, i2);
        if (cardContainer != null) {
            i2 = in.swiggy.dls.componentkit.g.badge_tv;
            DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
            if (dlsTextView != null) {
                i2 = in.swiggy.dls.componentkit.g.item_label_tv;
                DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                if (dlsTextView2 != null) {
                    i2 = in.swiggy.dls.componentkit.g.item_subtitle_tv;
                    DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                    if (dlsTextView3 != null && (viewU = com.facebook.appevents.c.u(viewGroup, (i2 = in.swiggy.dls.componentkit.g.row_divider))) != null) {
                        i2 = in.swiggy.dls.componentkit.g.row_top_bottom_barrier;
                        if (((Barrier) com.facebook.appevents.c.u(viewGroup, i2)) != null) {
                            i2 = in.swiggy.dls.componentkit.g.trailing_icon_iv;
                            DlsIcon dlsIcon = (DlsIcon) com.facebook.appevents.c.u(viewGroup, i2);
                            if (dlsIcon != null) {
                                i2 = in.swiggy.dls.componentkit.g.trailing_text_tv;
                                DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(viewGroup, i2);
                                if (dlsTextView4 != null) {
                                    return new p1(viewGroup, cardContainer, dlsTextView, dlsTextView2, dlsTextView3, viewU, dlsIcon, dlsTextView4);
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
