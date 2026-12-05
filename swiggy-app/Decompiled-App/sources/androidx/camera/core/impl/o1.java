package androidx.camera.core.impl;

import android.hardware.camera2.params.InputConfiguration;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class o1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final List f1516i = Arrays.asList(1, 5, 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1517a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f1518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f1519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f1520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m1 f1521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c0 f1522g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InputConfiguration f1523h;

    public o1(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, c0 c0Var, m1 m1Var, InputConfiguration inputConfiguration, e eVar) {
        this.f1517a = arrayList;
        this.f1518c = Collections.unmodifiableList(arrayList2);
        this.f1519d = Collections.unmodifiableList(arrayList3);
        this.f1520e = Collections.unmodifiableList(arrayList4);
        this.f1521f = m1Var;
        this.f1522g = c0Var;
        this.f1523h = inputConfiguration;
        this.b = eVar;
    }

    public static o1 a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(0);
        ArrayList arrayList3 = new ArrayList(0);
        ArrayList arrayList4 = new ArrayList(0);
        HashSet hashSet = new HashSet();
        v0 v0VarJ = v0.j();
        ArrayList arrayList5 = new ArrayList();
        x0 x0VarA = x0.a();
        ArrayList arrayList6 = new ArrayList(hashSet);
        a1 a1VarB = a1.b(v0VarJ);
        ArrayList arrayList7 = new ArrayList(arrayList5);
        s1 s1Var = s1.b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = x0VarA.f1534a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        return new o1(arrayList, arrayList2, arrayList3, arrayList4, new c0(arrayList6, a1VarB, -1, false, arrayList7, false, new s1(arrayMap), null), null, null, null);
    }

    public final List b() {
        ArrayList arrayList = new ArrayList();
        for (e eVar : this.f1517a) {
            arrayList.add(eVar.f1441a);
            Iterator it = eVar.b.iterator();
            while (it.hasNext()) {
                arrayList.add((h0) it.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
