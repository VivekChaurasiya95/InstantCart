package in.swiggy.dls.componentkit.ticket;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.c;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.x2;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class TicketInfoCard$binding$1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, x2> {
    public static final TicketInfoCard$binding$1 b = new TicketInfoCard$binding$1(2, x2.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lin/swiggy/dls/componentkit/databinding/TicketInfoCardBinding;", 0);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        View viewU;
        View viewU2;
        View viewU3;
        View viewU4;
        View viewU5;
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        ViewGroup viewGroup = (ViewGroup) obj2;
        layoutInflater.getClass();
        viewGroup.getClass();
        layoutInflater.inflate(i.ticket_info_card, viewGroup);
        int i2 = g.ad_icon;
        ImageView imageView = (ImageView) c.u(viewGroup, i2);
        if (imageView != null) {
            i2 = g.cuisine;
            DlsTextView dlsTextView = (DlsTextView) c.u(viewGroup, i2);
            if (dlsTextView != null && (viewU = c.u(viewGroup, (i2 = g.dummy_view))) != null && (viewU2 = c.u(viewGroup, (i2 = g.dummy_view_2))) != null && (viewU3 = c.u(viewGroup, (i2 = g.dummy_view_3))) != null) {
                i2 = g.header_cta;
                DlsTextView dlsTextView2 = (DlsTextView) c.u(viewGroup, i2);
                if (dlsTextView2 != null) {
                    i2 = g.header_title;
                    DlsTextView dlsTextView3 = (DlsTextView) c.u(viewGroup, i2);
                    if (dlsTextView3 != null) {
                        i2 = g.locality;
                        DlsTextView dlsTextView4 = (DlsTextView) c.u(viewGroup, i2);
                        if (dlsTextView4 != null) {
                            i2 = g.locality_distance;
                            DlsTextView dlsTextView5 = (DlsTextView) c.u(viewGroup, i2);
                            if (dlsTextView5 != null) {
                                i2 = g.rating;
                                if (((ImageView) c.u(viewGroup, i2)) != null) {
                                    i2 = g.rating_value;
                                    DlsTextView dlsTextView6 = (DlsTextView) c.u(viewGroup, i2);
                                    if (dlsTextView6 != null && (viewU4 = c.u(viewGroup, (i2 = g.restaurant_card_background))) != null) {
                                        i2 = g.restaurant_name;
                                        DlsTextView dlsTextView7 = (DlsTextView) c.u(viewGroup, i2);
                                        if (dlsTextView7 != null) {
                                            i2 = g.seperator_1;
                                            if (((DlsTextView) c.u(viewGroup, i2)) != null) {
                                                i2 = g.seperator_2;
                                                if (((DlsTextView) c.u(viewGroup, i2)) != null && (viewU5 = c.u(viewGroup, (i2 = g.ticket_background))) != null) {
                                                    i2 = g.voucher_details_rv;
                                                    RecyclerView recyclerView = (RecyclerView) c.u(viewGroup, i2);
                                                    if (recyclerView != null) {
                                                        return new x2(viewGroup, imageView, dlsTextView, viewU, viewU2, viewU3, dlsTextView2, dlsTextView3, dlsTextView4, dlsTextView5, dlsTextView6, viewU4, dlsTextView7, viewU5, recyclerView);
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
