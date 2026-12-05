package in.swiggy.android.apputils.relevance.interfaces;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.RelevanceType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import io.reactivex.internal.observers.ConsumerSingleObserver;

/* JADX INFO: loaded from: classes3.dex */
public interface b {
    static /* synthetic */ void f(b bVar, RelevanceType relevanceType, WidgetType widgetType, int i2) {
        if ((i2 & 4) != 0) {
            widgetType = null;
        }
        bVar.d(relevanceType, widgetType);
    }

    void a(in.swiggy.android.mxn.feature.landing.b bVar, String str);

    void b(in.swiggy.android.mxn.feature.landing.b bVar, String str);

    void c(WidgetType widgetType);

    void d(RelevanceType relevanceType, WidgetType widgetType);

    boolean e(String str);

    boolean g(in.swiggy.android.mvvm.base.a aVar);

    void h(in.swiggy.android.mvvm.base.a aVar);

    int i(in.swiggy.android.mvvm.base.a aVar);

    void j(in.swiggy.android.mvvm.base.a aVar, in.swiggy.android.mvvm.base.a aVar2, RelevanceType relevanceType, WidgetType widgetType, String str);

    in.swiggy.android.mvvm.base.a k(int i2, ListingCardEntity listingCardEntity);

    void l(int i2, int i3);

    void m();

    void n(ConsumerSingleObserver consumerSingleObserver);
}
