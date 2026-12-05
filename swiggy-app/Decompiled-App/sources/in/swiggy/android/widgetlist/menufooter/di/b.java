package in.swiggy.android.widgetlist.menufooter.di;

import in.swiggy.android.gridsectionfactory.annotations.LayoutFor;
import in.swiggy.android.widgetitem.menufooter.e;
import in.swiggy.android.widgetitem.menufooter.h;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f79554a = LazyKt.lazy(new in.swiggy.android.widget.stackedDiscovery.utils.b(10));

    public static List a() {
        in.swiggy.android.mvvm.recyclerview.adapter.a aVar = new in.swiggy.android.mvvm.recyclerview.adapter.a(225, e.menu_disclaimer_item_layout);
        LayoutFor layoutFor = LayoutFor.LIST;
        return a0.j(new in.swiggy.android.gridsectionfactory.annotations.a(in.swiggy.android.menucommons.viewmodel.e.class, aVar, layoutFor), new in.swiggy.android.gridsectionfactory.annotations.a(h.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, e.menu_outlet_address_v4), layoutFor));
    }
}
