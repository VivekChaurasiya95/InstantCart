package in.swiggy.android.instamart_widgets.infowidget;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.instamart.repository.g;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.im.infoWidget.data.InfoWidgetEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InfoWidgetEntity f54619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f54620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f54621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f54622g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f54623h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f54624i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f54625j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.a f54626k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.a f54627l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f54628m;
    public final ObservableField n;
    public final ObservableField o;
    public final ObservableField p;
    public final ObservableField q;
    public final ObservableBoolean r;
    public final ObservableField s;
    public final ObservableField t;
    public final ObservableField u;

    public a(InfoWidgetEntity infoWidgetEntity, BusinessLine businessLine, String str, AnalyticsData analyticsData, Function0 function0, HashMap map, k kVar) {
        infoWidgetEntity.getClass();
        businessLine.getClass();
        str.getClass();
        kVar.getClass();
        this.f54619d = infoWidgetEntity;
        this.f54620e = analyticsData;
        this.f54621f = function0;
        this.f54622g = map;
        this.f54628m = new ObservableField("");
        this.n = new ObservableField("");
        this.o = new ObservableField("");
        this.p = new ObservableField("");
        this.q = new ObservableField("");
        this.r = new ObservableBoolean(false);
        this.s = new ObservableField("");
        this.t = new ObservableField("");
        this.u = new ObservableField("");
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.gtm.c G1(in.swiggy.android.analytics.gtm.c cVar) {
        Map<String, String> extraData;
        cVar.getClass();
        dagger.a aVar = this.f54626k;
        LinkedHashMap linkedHashMap = null;
        linkedHashMap = null;
        if (aVar == null) {
            Intrinsics.l("instamartSearchDataRepository");
            throw null;
        }
        String str = ((g) aVar.get()).a().f53999a;
        if (str == null) {
            str = "";
        }
        cVar.f30022h = str;
        AnalyticsData analyticsData = this.f54620e;
        if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(extraData);
            HashMap map = this.f54622g;
            if (map != null) {
                linkedHashMap2.putAll(map);
            }
            Function0 function0 = this.f54621f;
            ArrayList arrayList = function0 != null ? (ArrayList) function0.invoke() : null;
            if (arrayList != null) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
            }
            linkedHashMap2.put("bl", "IM");
            linkedHashMap = linkedHashMap2;
        }
        cVar.o = linkedHashMap;
        return cVar;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f54625j;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f54620e;
    }
}
