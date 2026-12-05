package in.swiggy.dls.componentkit.restaurantlist.datamodels;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import in.swiggy.dls.componentkit.databinding.x0;
import in.swiggy.dls.componentkit.tabs.TabsComponent;
import in.swiggy.dls.componentkit.tabs.TabsComponentV2;
import in.swiggy.dls.im.componentkit.croutons.cart.InstamartCartCroutonV2;
import in.swiggy.matchhours.ui.MatchHourFloatyView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class o implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81900a;
    public final /* synthetic */ Context b;

    public /* synthetic */ o(Context context, int i2) {
        this.f81900a = i2;
        this.b = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f81900a;
        Context context = this.b;
        switch (i2) {
            case 0:
                int i3 = RestaurantListItem.t;
                return (x0) androidx.databinding.h.d(LayoutInflater.from(context), in.swiggy.dls.componentkit.i.dls_ck_left_tooltip, null, false, null);
            case 1:
                int i4 = TabsComponent.f82112j;
                return new in.swiggy.dls.componentkit.tabs.a(context);
            case 2:
                int i5 = TabsComponentV2.f82121k;
                return new in.swiggy.dls.componentkit.tabs.a(context);
            case 3:
                return Integer.valueOf(context.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_page_section_navigator_v2_tab_horizontal_padding));
            case 4:
                return context.getDrawable(in.swiggy.dls.im.componentkit.c.im_ck_glow);
            case 5:
                int i6 = InstamartCartCroutonV2.M;
                return context.getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_crouton_default_text);
            default:
                int i7 = MatchHourFloatyView.f85148l;
                Resources resources = context.getResources();
                resources.getClass();
                return resources;
        }
    }
}
