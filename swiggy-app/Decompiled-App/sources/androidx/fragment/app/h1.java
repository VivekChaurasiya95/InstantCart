package androidx.fragment.app;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f10719a;
    public final HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f10720c;

    public h1(ArrayList arrayList, HashMap map, HashMap map2) {
        this.f10719a = arrayList;
        this.b = map;
        this.f10720c = map2;
    }

    public final Map a() {
        return this.b;
    }

    public final Collection b() {
        return this.f10719a;
    }

    public final Map c() {
        return this.f10720c;
    }
}
