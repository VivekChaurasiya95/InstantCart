package in.swiggy.android.widget.stackedDiscovery.viewmodels;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends f {
    public final int n;
    public final Lazy o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, String str2, ObservableInt observableInt, int i2, BusinessLine businessLine, AnalyticsData analyticsData, int i3) {
        super(str, str2, observableInt, i2, businessLine, analyticsData);
        observableInt.getClass();
        businessLine.getClass();
        this.n = i3;
        this.o = LazyKt.lazy(new in.swiggy.android.widget.instamart.item.component.reels.b(this, 22));
    }

    @Override // in.swiggy.android.widget.stackedDiscovery.viewmodels.f
    public final void b() {
        super.b();
        ((ObservableField) this.o.getF87262a()).f(c());
    }

    public final in.swiggy.android.dls.cardcontainer.a c() {
        return new in.swiggy.android.dls.cardcontainer.a(new in.swiggy.android.dls.cardcontainer.k(this.f78636j.b ? CardThemeColor.COLOR_PRIMARY : CardThemeColor.COLOR_BACKGROUND_SECONDARY_ALPHA), in.swiggy.android.dls.cardcontainer.f.p, in.swiggy.android.dls.cardcontainer.h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56);
    }

    @Override // in.swiggy.android.widget.stackedDiscovery.viewmodels.f, in.swiggy.android.mvvm.base.a
    public final void init() {
        b();
        ObservableInt observableInt = this.f78629c;
        in.swiggy.android.mvvm.viewmodels.j jVar = this.f78639m;
        observableInt.y3(jVar);
        observableInt.z(jVar);
    }
}
