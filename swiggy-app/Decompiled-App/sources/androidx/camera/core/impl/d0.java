package androidx.camera.core.impl;

import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f1438a;

    public d0() {
        HashSet hashSet = new HashSet();
        v0 v0VarJ = v0.j();
        ArrayList arrayList = new ArrayList();
        x0 x0VarA = x0.a();
        ArrayList arrayList2 = new ArrayList(hashSet);
        a1 a1VarB = a1.b(v0VarJ);
        ArrayList arrayList3 = new ArrayList(arrayList);
        s1 s1Var = s1.b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = x0VarA.f1534a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        this.f1438a = new c0(arrayList2, a1VarB, -1, false, arrayList3, false, new s1(arrayMap), null);
    }
}
