package in.swiggy.android.track.v4.viewmodels.widgetvm;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.track.v4.data.orderdetailssummarywidget.model.c f67713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f67714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f67715f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f67716g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f67717h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f67718i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f67719j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableArrayList f67720k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f67721l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f67722m;
    public final ObservableField n;
    public final ObservableBoolean o;
    public final in.swiggy.android.dls.cardcontainer.a p;

    public i(in.swiggy.android.track.v4.data.orderdetailssummarywidget.model.c cVar, String str, String str2, int i2, in.swiggy.android.analytics.interfaces.a aVar) {
        cVar.getClass();
        str.getClass();
        aVar.getClass();
        this.f67713d = cVar;
        this.f67714e = str;
        this.f67715f = str2;
        this.f67716g = i2;
        this.f67717h = aVar;
        this.f67720k = new ObservableArrayList();
        in.swiggy.android.track.v4.data.orderdetailssummarywidget.model.c cVar2 = this.f67713d;
        this.f67721l = new ObservableField(cVar2.f66539a);
        String str3 = cVar2.f66540c;
        this.f67722m = new ObservableField(str3);
        String str4 = cVar2.f66541d;
        this.n = new ObservableField(str4);
        this.o = new ObservableBoolean(((str3 == null || str3.length() == 0) && (str4 == null || str4.length() == 0)) ? false : true);
        this.p = new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.dls.cardcontainer.n.b, new in.swiggy.android.dls.cardcontainer.d(in.swiggy.android.dls.h.corner_radius_large), in.swiggy.android.dls.cardcontainer.h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56);
    }

    public final void R3() {
        String str;
        ObservableArrayList observableArrayList = this.f67720k;
        observableArrayList.clear();
        boolean z = false;
        in.swiggy.android.track.v4.data.orderdetailssummarywidget.model.b bVar = (in.swiggy.android.track.v4.data.orderdetailssummarywidget.model.b) CollectionsKt.W(0, this.f67713d.b);
        if (bVar == null) {
            return;
        }
        observableArrayList.add(new h(in.swiggy.android.track.i.rectangle_transparent, bVar.f66533a, bVar.b, bVar.f66534c, bVar.f66535d, bVar.f66536e, bVar.f66537f));
        Iterator it = bVar.f66538g.iterator();
        while (it.hasNext()) {
            observableArrayList.add(new j((in.swiggy.android.track.v4.data.orderdetailssummarywidget.model.a) it.next(), in.swiggy.android.track.i.rectangle_transparent));
        }
        this.f67721l.f(this.f67713d.f66539a);
        this.f67722m.f(this.f67713d.f66540c);
        this.n.f(this.f67713d.f66541d);
        in.swiggy.android.track.v4.data.orderdetailssummarywidget.model.c cVar = this.f67713d;
        String str2 = cVar.f66540c;
        if ((str2 != null && str2.length() != 0) || ((str = cVar.f66541d) != null && str.length() != 0)) {
            z = true;
        }
        this.o.f(z);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        R3();
        if (this.f67719j) {
            return;
        }
        String str = this.f67718i;
        if (str == null) {
            Intrinsics.l("screenName");
            throw null;
        }
        HashMap mapF = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, this.f67715f, null, 2);
        in.swiggy.android.analytics.interfaces.a aVar = this.f67717h;
        aVar.a(aVar.s(str, "impression-order-details", this.f67714e, this.f67716g, "-", mapF));
        this.f67719j = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.q
    public final void v2(Object obj) {
        if (obj instanceof in.swiggy.android.track.v4.data.orderdetailssummarywidget.model.c) {
            in.swiggy.android.track.v4.data.orderdetailssummarywidget.model.c cVar = (in.swiggy.android.track.v4.data.orderdetailssummarywidget.model.c) obj;
            if (cVar.equals(this.f67713d)) {
                return;
            }
            this.f67713d = cVar;
            R3();
        }
    }
}
