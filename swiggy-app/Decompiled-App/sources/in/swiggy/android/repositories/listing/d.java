package in.swiggy.android.repositories.listing;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.feature.listing.l;
import in.swiggy.android.tejas.feature.restaurant.model.i;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l f62803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f62804e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f62808i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f62810k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LinkedHashMap f62811l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public i f62812m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient io.reactivex.processors.c f62801a = new io.reactivex.processors.c();
    public final transient io.reactivex.processors.c b = new io.reactivex.processors.c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient io.reactivex.processors.c f62802c = new io.reactivex.processors.c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f62805f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f62806g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f62807h = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public BusinessLine f62809j = BusinessLine.Food;

    public final l a() {
        l lVar = this.f62803d;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.l("listResponse");
        throw null;
    }

    public final void b(List list) {
        list.getClass();
        ArrayList arrayList = this.f62806g;
        arrayList.clear();
        arrayList.addAll(list);
    }

    public final void c(BusinessLine businessLine) {
        businessLine.getClass();
        this.f62809j = businessLine;
    }

    public final void d(List list) {
        list.getClass();
        ArrayList arrayList = this.f62805f;
        arrayList.clear();
        arrayList.addAll(list);
    }

    public final void e(List list) {
        list.getClass();
        ArrayList arrayList = this.f62807h;
        arrayList.clear();
        arrayList.addAll(list);
    }
}
