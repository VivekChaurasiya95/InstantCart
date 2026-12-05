package in.swiggy.android.mxn.feature.home.stores;

import in.swiggy.android.dagger.w1;
import in.swiggy.android.mvvm.e;
import in.swiggy.android.mxn.grid.basevm.c;
import in.swiggy.android.tejas.feature.home.grid.model.stores.h;
import in.swiggy.android.widget.commons.d;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f59013a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f59014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f59015d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f59016e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f59017f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f59018g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f59019h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f59020i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f59021j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f59022k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f59023l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f59024m;

    public b(List list, String str, int i2, int i3, e eVar, c cVar, String str2, String str3) {
        list.getClass();
        str.getClass();
        eVar.getClass();
        str2.getClass();
        this.f59013a = list;
        this.b = str;
        this.f59014c = i2;
        this.f59015d = i3;
        this.f59016e = eVar;
        this.f59017f = cVar;
        this.f59018g = str2;
        this.f59019h = str3;
        this.f59024m = new ArrayList();
        w1 w1Var = (w1) eVar.f57536a;
        this.f59023l = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        int i4 = 0;
        int i5 = 0;
        for (Object obj : list) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                a0.p();
                throw null;
            }
            h hVar = (h) obj;
            ArrayList arrayList = this.f59024m;
            String str4 = this.b;
            in.swiggy.android.analytics.interfaces.a aVar = this.f59023l;
            if (aVar == null) {
                Intrinsics.l("eventHandler");
                throw null;
            }
            arrayList.add(new a(hVar, str4, i5, aVar, this.f59014c, this.f59015d, this.f59017f, this.f59016e, this.f59018g, this.f59019h));
            i5 = i6;
        }
        int iMax = 0;
        for (d dVar : this.f59024m) {
            dVar.getClass();
            iMax = Math.max(iMax, ((a) dVar).y);
        }
        this.f59021j = iMax;
        Object obj2 = this.f59024m.get(0);
        obj2.getClass();
        this.f59020i = ((a) obj2).x;
        ArrayList<d> arrayList2 = this.f59024m;
        if (this.f59015d == 1) {
            for (d dVar2 : arrayList2) {
                dVar2.getClass();
                i4 += ((a) dVar2).y;
            }
        } else {
            i4 = iMax * this.f59014c;
        }
        this.f59022k = i4;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return this.f59020i;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.f59021j;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.f59024m;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final GridLayoutOrientation m() {
        return this.f59015d == 1 ? GridLayoutOrientation.LINEAR : GridLayoutOrientation.DEFAULT;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.f59022k;
    }
}
