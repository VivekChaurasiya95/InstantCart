package androidx.activity;

import android.os.Bundle;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.s0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements androidx.savedstate.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f169a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(Object obj, int i2) {
        this.f169a = i2;
        this.b = obj;
    }

    @Override // androidx.savedstate.e
    public final Bundle saveState() {
        Bundle bundleG;
        int i2 = this.f169a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ComponentActivity.p0((ComponentActivity) obj);
            case 1:
                Map mapC = ((androidx.compose.runtime.saveable.g) obj).c();
                Bundle bundle = new Bundle();
                for (Map.Entry entry : mapC.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    bundle.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
                }
                return bundle;
            case 2:
                androidx.navigation.e0 e0Var = (androidx.navigation.e0) obj;
                androidx.navigation.internal.h hVar = e0Var.b;
                LinkedHashMap linkedHashMap = hVar.f11035l;
                kotlin.collections.r rVar = hVar.f11029f;
                LinkedHashMap linkedHashMap2 = hVar.f11034k;
                ArrayList arrayList = new ArrayList();
                p0.c();
                Bundle bundleG2 = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
                for (Map.Entry entry2 : p0.o(hVar.r.f11091a).entrySet()) {
                    String str2 = (String) entry2.getKey();
                    Bundle bundleH = ((s0) entry2.getValue()).h();
                    if (bundleH != null) {
                        arrayList.add(str2);
                        com.facebook.internal.x.v0(bundleG2, str2, bundleH);
                    }
                }
                if (arrayList.isEmpty()) {
                    bundleG = null;
                } else {
                    p0.c();
                    bundleG = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    com.facebook.internal.x.w0(bundleG2, "android-support-nav:controller:navigatorState:names", arrayList);
                    bundleG.putBundle("android-support-nav:controller:navigatorState", bundleG2);
                }
                if (!rVar.isEmpty()) {
                    if (bundleG == null) {
                        p0.c();
                        bundleG = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<E> it = rVar.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(new androidx.navigation.m((androidx.navigation.l) it.next()).d());
                    }
                    com.facebook.internal.x.u0(bundleG, "android-support-nav:controller:backStack", arrayList2);
                }
                if (!linkedHashMap2.isEmpty()) {
                    if (bundleG == null) {
                        p0.c();
                        bundleG = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    }
                    int[] iArr = new int[linkedHashMap2.size()];
                    ArrayList arrayList3 = new ArrayList();
                    int i3 = 0;
                    for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                        int iIntValue = ((Number) entry3.getKey()).intValue();
                        String str3 = (String) entry3.getValue();
                        int i4 = i3 + 1;
                        iArr[i3] = iIntValue;
                        if (str3 == null) {
                            str3 = "";
                        }
                        arrayList3.add(str3);
                        i3 = i4;
                    }
                    bundleG.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
                    com.facebook.internal.x.w0(bundleG, "android-support-nav:controller:backStackIds", arrayList3);
                }
                if (!linkedHashMap.isEmpty()) {
                    if (bundleG == null) {
                        p0.c();
                        bundleG = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (Map.Entry entry4 : linkedHashMap.entrySet()) {
                        String str4 = (String) entry4.getKey();
                        kotlin.collections.r rVar2 = (kotlin.collections.r) entry4.getValue();
                        arrayList4.add(str4);
                        ArrayList arrayList5 = new ArrayList();
                        Iterator it2 = rVar2.iterator();
                        while (it2.hasNext()) {
                            arrayList5.add(((androidx.navigation.m) it2.next()).d());
                        }
                        com.facebook.internal.x.u0(bundleG, "android-support-nav:controller:backStackStates:" + str4, arrayList5);
                    }
                    com.facebook.internal.x.w0(bundleG, "android-support-nav:controller:backStackStates", arrayList4);
                }
                if (e0Var.f11083e) {
                    if (bundleG == null) {
                        p0.c();
                        bundleG = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    }
                    bundleG.putBoolean("android-support-nav:controller:deepLinkHandled", e0Var.f11083e);
                }
                if (bundleG != null) {
                    return bundleG;
                }
                Bundle bundle2 = Bundle.EMPTY;
                bundle2.getClass();
                return bundle2;
            default:
                int i5 = ((NavHostFragment) obj).P;
                if (i5 != 0) {
                    return com.facebook.appevents.cloudbridge.c.g(new Pair("android-support-nav:fragment:graphId", Integer.valueOf(i5)));
                }
                Bundle bundle3 = Bundle.EMPTY;
                bundle3.getClass();
                return bundle3;
        }
    }
}
