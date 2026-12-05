package com.moengage.core.internal.cache;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f23997a;

    public b(int i2) {
        switch (i2) {
            case 1:
                this.f23997a = new ConcurrentHashMap();
                break;
            default:
                this.f23997a = new ConcurrentHashMap(2, 1.0f);
                break;
        }
    }

    public ArrayList a() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.f23997a.entrySet()) {
            String str = (String) entry.getKey();
            Activity activity = (Activity) ((WeakReference) entry.getValue()).get();
            Pair pair = activity != null ? new Pair(str, activity) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return arrayList;
    }
}
