package in.swiggy.dls.do_component_kit.offerwidget.v2;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.databinding.h;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83108a;
    public final /* synthetic */ Context b;

    public /* synthetic */ d(Context context, int i2) {
        this.f83108a = i2;
        this.b = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f83108a;
        Context context = this.b;
        switch (i2) {
            case 0:
                int i3 = OfferPanelV2.q;
                return (in.swiggy.dls.do_component_kit.databinding.d) h.d(LayoutInflater.from(context), in.swiggy.dls.do_component_kit.g.dls_ck_bottom_tooltip, null, false, null);
            case 1:
                int i4 = OfferTabLayoutV2.e1;
                return Integer.valueOf(context.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_3dp));
            case 2:
                int i5 = OfferTabLayoutV2.e1;
                return Integer.valueOf(context.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_4dp));
            case 3:
                return Integer.valueOf(context.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_offer_panel_tab_top_padding));
            default:
                return Integer.valueOf(context.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_offer_panel_tab_horizontal_padding));
        }
    }
}
