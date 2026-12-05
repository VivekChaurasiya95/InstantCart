package in.swiggy.android.track.v4.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import com.swiggy.gandalf.widgets.v2.TrackOrderItemsSummary;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ kotlin.reflect.k[] f67448m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f67449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.track.v4.repository.e f67450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.track.v4.data.orderdetailssummarywidget.transformer.a f67451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.e f67452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f67453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f67454i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f67455j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableArrayList f67456k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f67457l;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(a.class, "orderItemSummary", "getOrderItemSummary()Lcom/swiggy/gandalf/widgets/v2/TrackOrderItemsSummary;", 0);
        kotlin.jvm.internal.q.f87457a.getClass();
        f67448m = new kotlin.reflect.k[]{mutablePropertyReference1Impl};
    }

    public a(in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.track.v4.repository.e eVar) {
        kVar.getClass();
        eVar.getClass();
        this.f67449d = kVar;
        this.f67450e = eVar;
        this.f67452g = new in.swiggy.android.commonapp.navigator.e(28);
        this.f67455j = new ObservableField(0);
        this.f67456k = new ObservableArrayList();
        new MutableLiveData(Boolean.FALSE);
        this.f67457l = new MutableLiveData("");
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        ObservableArrayList observableArrayList = this.f67456k;
        observableArrayList.clear();
        TrackOrderItemsSummary trackOrderItemsSummary = (TrackOrderItemsSummary) this.f67452g.getValue(this, f67448m[0]);
        if (trackOrderItemsSummary != null) {
            this.f67457l.setValue(trackOrderItemsSummary.getTitle());
            if (this.f67451f == null) {
                Intrinsics.l("orderItemSummaryTransformer");
                throw null;
            }
            in.swiggy.android.track.v4.data.orderdetailssummarywidget.model.d dVarA = in.swiggy.android.track.v4.data.orderdetailssummarywidget.transformer.a.a(trackOrderItemsSummary);
            if (dVarA != null) {
                for (in.swiggy.android.track.v4.data.orderdetailssummarywidget.model.b bVar : dVarA.f66542a.b) {
                    observableArrayList.add(new in.swiggy.android.track.v4.viewmodels.widgetvm.h(in.swiggy.dls.componentkit.f.dls_ck_rounded_top_corner_16dp, bVar.f66533a, bVar.b, bVar.f66534c, bVar.f66535d, bVar.f66536e, bVar.f66537f));
                    Iterator it = bVar.f66538g.iterator();
                    while (it.hasNext()) {
                        observableArrayList.add(new in.swiggy.android.track.v4.viewmodels.widgetvm.j((in.swiggy.android.track.v4.data.orderdetailssummarywidget.model.a) it.next(), in.swiggy.android.commonsui.ui.f.white));
                    }
                    int i2 = in.swiggy.android.track.i.rounded_corner_bottom_16dp_white;
                    int i3 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                    int i4 = in.swiggy.android.commonsui.ui.f.white;
                    in.swiggy.android.mvvm.services.k kVar = this.f67449d;
                    kVar.getClass();
                    in.swiggy.android.track.viewmodels.a aVar = new in.swiggy.android.track.viewmodels.a();
                    aVar.f67835e = new ObservableInt(0);
                    aVar.f67836f = new ObservableInt(-2);
                    aVar.f67837g = new ObservableInt(in.swiggy.android.track.i.rectangle_transparent);
                    aVar.f67840j = "";
                    aVar.f67842l = true;
                    aVar.f67841k = i3;
                    aVar.f67839i = i4;
                    aVar.f67838h = i2;
                    aVar.f67834d = kVar;
                    observableArrayList.add(aVar);
                    observableArrayList.add(new in.swiggy.android.track.viewmodels.a(in.swiggy.android.commonsui.ui.g.dimen_12dp, kVar));
                }
            }
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f67454i;
        if (aVar2 == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        if (aVar2 == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        String str = this.f67453h;
        if (str == null) {
            Intrinsics.l("screenName");
            throw null;
        }
        aVar2.a(aVar2.f(9999, str, "impression-item-half-card", this.f67450e.f66964a, "-"));
    }
}
