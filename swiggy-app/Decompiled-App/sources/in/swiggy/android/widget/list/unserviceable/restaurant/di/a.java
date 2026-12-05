package in.swiggy.android.widget.list.unserviceable.restaurant.di;

import dagger.internal.e;
import in.swiggy.android.gridsectionfactory.annotations.LayoutFor;
import in.swiggy.android.gridsectionfactory.prefetch.PreFetchMapKey;
import in.swiggy.android.widget.item.unserviceable.restaurant.c;
import in.swiggy.android.widget.item.unserviceable.restaurant.d;
import in.swiggy.android.widget_item_dinersone_restaurant.f;
import in.swiggy.android.widget_item_dinersone_restaurant.j;
import in.swiggy.android.widget_item_dinersone_restaurant.n;
import in.swiggy.android.widget_item_dinersone_restaurant.q;
import in.swiggy.android.widget_item_dinersone_restaurant.r;
import in.swiggy.android.widget_item_dinersone_restaurant.t;
import in.swiggy.android.widget_item_dinersone_restaurant.u;
import in.swiggy.android.widget_item_dinersone_restaurant.x;
import java.util.List;
import kotlin.collections.a0;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a implements e {
    public static in.swiggy.android.gridsectionfactory.di.prefetch.b a() {
        return new in.swiggy.android.gridsectionfactory.di.prefetch.b(PreFetchMapKey.DINEOUT_SCROLL, z.c(new in.swiggy.android.gridsectionfactory.di.prefetch.a(x.item_generic_dinersone_rx_large_v2, new in.swiggy.android.commonsui.model.a(0, 4))));
    }

    public static List b() {
        List listJ = a0.j(new in.swiggy.android.gridsectionfactory.annotations.a(n.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, x.item_generic_dinersone_rx_large_v2), LayoutFor.GRID), new in.swiggy.android.gridsectionfactory.annotations.a(r.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, x.item_generic_dinersone_rx_nearby_with_paybill_cta)), new in.swiggy.android.gridsectionfactory.annotations.a(t.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, x.item_nearby_rx_card_multiple)), new in.swiggy.android.gridsectionfactory.annotations.a(u.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, x.item_nearby_rx_card_single)), new in.swiggy.android.gridsectionfactory.annotations.a(j.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, x.grid_dineout_featured_restaurant_item)), new in.swiggy.android.gridsectionfactory.annotations.a(f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, x.grid_bot_restaurant_card_item)), new in.swiggy.android.gridsectionfactory.annotations.a(q.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, x.item_generic_dinersone_rx_mini)));
        com.facebook.appevents.internal.e.i(listJ);
        return listJ;
    }

    public static List c() {
        List listA = in.swiggy.android.widgetlist.menufooter.di.b.a();
        com.facebook.appevents.internal.e.i(listA);
        return listA;
    }

    public static List d() {
        List listC = z.c(new in.swiggy.android.gridsectionfactory.annotations.a(d.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, c.item_unserviceable_layout), LayoutFor.LIST));
        com.facebook.appevents.internal.e.i(listC);
        return listC;
    }
}
