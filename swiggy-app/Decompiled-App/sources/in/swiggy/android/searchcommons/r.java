package in.swiggy.android.searchcommons;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f63511a;
    public final in.swiggy.android.tejas.feature.listing.facets.model.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.b f63512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.facets.model.b f63513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f63514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f63515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map f63516g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Map f63517h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f63518i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f63519j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.navigation.model.d f63520k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f63521l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f63522m;
    public int n;
    public Integer o;

    public r(List list, in.swiggy.android.tejas.feature.listing.facets.model.b bVar, in.swiggy.android.tejas.feature.listing.navigation.model.d dVar, in.swiggy.android.tejas.feature.home.model.b bVar2, in.swiggy.android.tejas.feature.listing.facets.model.b bVar3, u uVar, String str, int i2) {
        bVar2 = (i2 & 16) != 0 ? null : bVar2;
        uVar = (i2 & 64) != 0 ? null : uVar;
        str = (i2 & 128) != 0 ? null : str;
        list.getClass();
        this.f63511a = list;
        this.b = bVar;
        this.f63512c = bVar2;
        this.f63513d = bVar3;
        this.f63514e = uVar;
        this.f63515f = str;
        ArrayList arrayList = new ArrayList();
        this.f63519j = arrayList;
        arrayList.addAll(list);
        this.f63520k = dVar;
        this.f63521l = 0;
    }
}
