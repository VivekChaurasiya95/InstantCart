package in.swiggy.android.mxn.instamart.grid.viewModel.marker;

import android.os.Build;
import android.os.Bundle;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.grid.nativemxn.i;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.marker.model.MarkerInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f59831d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f59836i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f59838k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f59839l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public AnalyticsData f59840m;
    public ArrayList n;
    public dagger.b p;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f59832e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f59833f = new ObservableInt();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableArrayList f59834g = new ObservableArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableInt f59835h = new ObservableInt(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f59837j = LazyKt.lazy(new i(8));
    public final Lazy o = LazyKt.lazy(new a(this, 1));

    public final void R3(int i2) {
        for (in.swiggy.android.widget.commons.d dVar : this.f59832e) {
            dVar.getClass();
            d dVar2 = (d) dVar;
            ObservableBoolean observableBoolean = dVar2.u;
            int i3 = dVar2.f59844d;
            boolean z = false;
            observableBoolean.f(i2 == i3);
            ObservableBoolean observableBoolean2 = dVar2.t;
            if (i2 == i3) {
                z = true;
            }
            observableBoolean2.f(z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    /* JADX WARN: Code duplicated, block: B:29:0x005e  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        Serializable serializable;
        Serializable serializable2;
        Bundle bundle = this.f57508a;
        if (bundle == null) {
            serializable = null;
        } else if (Build.VERSION.SDK_INT >= 33) {
            serializable = bundle.getSerializable("parentData", ArrayList.class);
        } else {
            serializable = bundle.getSerializable("parentData");
            if (!(serializable instanceof Serializable)) {
                serializable = null;
            }
        }
        this.n = serializable instanceof ArrayList ? (ArrayList) serializable : null;
        Bundle bundle2 = this.f57508a;
        int i2 = 0;
        int i3 = bundle2 != null ? bundle2.getInt("grid_marker_position") : 0;
        this.f59836i = i3;
        this.f59833f.f(i3);
        ArrayList arrayList = new ArrayList();
        Bundle bundle3 = this.f57508a;
        if (bundle3 == null) {
            serializable2 = null;
        } else if (Build.VERSION.SDK_INT >= 33) {
            serializable2 = bundle3.getSerializable("grid_marker_data", GridMarkerCollection.class);
        } else {
            serializable2 = bundle3.getSerializable("grid_marker_data");
            if (!(serializable2 instanceof Serializable)) {
                serializable2 = null;
            }
        }
        GridMarkerCollection gridMarkerCollection = (GridMarkerCollection) serializable2;
        if (gridMarkerCollection != null) {
            List list = gridMarkerCollection.f59829a;
            this.f59840m = gridMarkerCollection.b;
            int size = list.size();
            in.swiggy.android.commons.utils.contextservice.c cVar = this.f59838k;
            if (cVar == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            int iD = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d() / size;
            int i4 = 0;
            for (Object obj : list) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    a0.p();
                    throw null;
                }
                MarkerInfo markerInfo = (MarkerInfo) obj;
                AnalyticsData analyticsData = gridMarkerCollection.b;
                a aVar = new a(this, i2);
                boolean z = i4 == size + (-1) ? 1 : i2;
                androidx.compose.animation.graphics.res.e eVar = new androidx.compose.animation.graphics.res.e(11);
                in.swiggy.android.menupage.service.a aVar2 = new in.swiggy.android.menupage.service.a(this, 19);
                ObservableInt observableInt = this.f59835h;
                int i6 = i2;
                ObservableArrayList observableArrayList = this.f59834g;
                d dVar = new d(markerInfo, analyticsData, aVar, iD, i4, 0, z, observableInt, observableArrayList, eVar, aVar2, true);
                arrayList.add(markerInfo.getText());
                if (i4 == this.f59836i) {
                    ArrayList arrayListF0 = dVar.F0();
                    observableArrayList.clear();
                    observableArrayList.addAll(arrayListF0);
                }
                this.f59832e.add(dVar);
                dagger.b bVar = this.p;
                if (bVar == null) {
                    Intrinsics.l("gridMarkerViewModelInjector");
                    throw null;
                }
                bVar.injectMembers(dVar);
                i4 = i5;
                i2 = i6;
            }
            int i7 = i2;
            R3(this.f59836i);
            AnalyticsData analyticsData2 = this.f59840m;
            if (analyticsData2 != null) {
                HashMap map = new HashMap();
                Map<String, String> extraData = analyticsData2.getExtraData();
                if (extraData == null) {
                    extraData = p0.c();
                }
                map.putAll(extraData);
                map.remove(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
                map.put("badgeArray", CollectionsKt.E0(arrayList).toString());
                map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_ITEM_POS, String.valueOf(i7));
                ArrayList arrayList2 = this.n;
                if (arrayList2 != null) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((HashMap) it.next()).remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
                    }
                    map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.utils.a.a().c(arrayList2));
                }
                in.swiggy.android.analytics.interfaces.a aVar3 = this.f59839l;
                if (aVar3 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                in.swiggy.android.analytics.gtm.c cVarL = aVar3.l(analyticsData2.getScreenName(), "impression-badge-halfcard", "", "", map);
                in.swiggy.android.analytics.interfaces.a aVar4 = this.f59839l;
                if (aVar4 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                aVar4.a(cVarL);
            }
        }
    }
}
