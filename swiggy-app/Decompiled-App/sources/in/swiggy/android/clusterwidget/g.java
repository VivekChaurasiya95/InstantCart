package in.swiggy.android.clusterwidget;

import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31189a;
    public final /* synthetic */ k b;

    public /* synthetic */ g(k kVar, int i2) {
        this.f31189a = i2;
        this.b = kVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Integer num;
        int i2 = this.f31189a;
        int i3 = 0;
        k kVar = this.b;
        switch (i2) {
            case 0:
                return (in.swiggy.android.clusterwidget.masthead.b) kVar.f31196e.get();
            case 1:
                in.swiggy.android.listingkit.handlers.c cVar = kVar.f31200i;
                if (cVar != null) {
                    cVar.l0(kVar.o);
                }
                kVar.U = true;
                kVar.a();
                kVar.q1();
                if (kVar.q2) {
                    int iC = ((in.swiggy.android.commons.utils.contextservice.b) kVar.f31195d).b.c();
                    int i4 = kVar.V.b;
                    if (i4 > iC / 2) {
                        kVar.q2 = false;
                        kVar.f31202k.a("masthead_widget", p0.i(new Pair("masthead_widget_height", String.valueOf(i4))));
                    }
                }
                return Unit.f87273a;
            case 2:
                String value = kVar.n.getValue("im_home_bg_white_flag");
                if (value != null && com.facebook.appevents.j.O(value, true) && kVar.f31201j == BusinessLine.Instamart && (kVar.T1 != 0 || kVar.V1 != 0 || kVar.C1 != 0 || (num = (Integer) kVar.U1.b) == null || num.intValue() != 0)) {
                    i3 = -1;
                }
                return Integer.valueOf(i3);
            case 3:
                return Integer.valueOf((((in.swiggy.android.commons.utils.contextservice.b) kVar.f31195d).b.d() - kVar.T1) - kVar.V1);
            case 4:
                Pair pair = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARENT_WIDGET_TYPE, kVar.i2);
                String str = kVar.x1;
                return p0.e(pair, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARENT_WIDGET_ID, str), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CLUSTER_WIDGET_ID, str));
            case 5:
                kVar.K.f(false);
                kVar.s1();
                return Unit.f87273a;
            case 6:
                kVar.O.f(false);
                ObservableField observableField = kVar.Q;
                in.swiggy.android.mxn.grid.viewmodels.itemcollection.b bVar = (in.swiggy.android.mxn.grid.viewmodels.itemcollection.b) observableField.b;
                if (bVar != null) {
                    bVar.M0();
                }
                in.swiggy.android.mxn.grid.viewmodels.itemcollection.b bVar2 = (in.swiggy.android.mxn.grid.viewmodels.itemcollection.b) observableField.b;
                if (bVar2 != null) {
                    bVar2.r0();
                }
                kVar.s1();
                return Unit.f87273a;
            case 7:
                return new in.swiggy.android.clusterwidget.datamodel.h(o.retry_error_drawable, kVar.f31203l.getString(r.retry_widget_error_text), new g(kVar, 5));
            case 8:
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String str2 = kVar.e1;
                String str3 = kVar.x1;
                aVar.getClass();
                return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str2, str3);
            case 9:
                return new j(kVar);
            case 10:
                kVar.r0();
                kVar.f2.clear();
                kVar.g2.clear();
                kVar.h2.clear();
                in.swiggy.android.listingkit.handlers.c cVar2 = kVar.f31200i;
                if (cVar2 != null) {
                    cVar2.B();
                }
                return Unit.f87273a;
            case 11:
                String value2 = kVar.n.getValue("grid_item_rive_use_swiggy_file_v2");
                if (value2 == null) {
                    value2 = "true";
                }
                return Boolean.valueOf(com.facebook.appevents.j.O(value2, true));
            default:
                String value3 = kVar.n.getValue("cluster_widget_theme_inflater_cache_kill_switch");
                if (value3 == null) {
                    value3 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                }
                return Boolean.valueOf(!com.facebook.appevents.j.O(value3, false));
        }
    }
}
