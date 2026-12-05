package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v1 f10784a = new v1();
    public static final x1 b;

    static {
        x1 x1Var = null;
        try {
            x1Var = (x1) androidx.transition.l.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = x1Var;
    }

    public static final void a(Fragment fragment, Fragment fragment2, boolean z, androidx.collection.g gVar) {
        fragment.getClass();
        fragment2.getClass();
        if ((z ? fragment2.getEnterTransitionCallback() : fragment.getEnterTransitionCallback()) != null) {
            ArrayList arrayList = new ArrayList(gVar.f2218c);
            Iterator it = ((androidx.collection.a) gVar.entrySet()).iterator();
            while (it.hasNext()) {
                arrayList.add((View) ((Map.Entry) it.next()).getValue());
            }
            ArrayList arrayList2 = new ArrayList(gVar.f2218c);
            Iterator it2 = ((androidx.collection.a) gVar.entrySet()).iterator();
            while (it2.hasNext()) {
                arrayList2.add((String) ((Map.Entry) it2.next()).getKey());
            }
        }
    }

    public static final String b(androidx.collection.g gVar, String str) {
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : (androidx.collection.a) gVar.entrySet()) {
            if (Intrinsics.e(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Map.Entry) it.next()).getKey());
        }
        return (String) CollectionsKt.firstOrNull(arrayList);
    }

    public static final void c(androidx.collection.g gVar, androidx.collection.g gVar2) {
        int i2 = gVar.f2218c;
        while (true) {
            i2--;
            if (-1 >= i2) {
                return;
            }
            if (!gVar2.containsKey((String) gVar.k(i2))) {
                gVar.i(i2);
            }
        }
    }

    public static final void d(int i2, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i2);
        }
    }
}
