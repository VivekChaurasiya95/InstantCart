package com.google.android.datatransport.runtime.util;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.camera.camera2.internal.l;
import com.facebook.appevents.h;
import com.google.android.datatransport.Priority;
import com.google.gson.internal.c;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseArray f16834a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap map = new HashMap();
        b = map;
        map.put(Priority.DEFAULT, 0);
        map.put(Priority.VERY_LOW, 1);
        map.put(Priority.HIGHEST, 2);
        for (Priority priority : map.keySet()) {
            f16834a.append(((Integer) b.get(priority)).intValue(), priority);
        }
    }

    public static int a(Priority priority) {
        Integer num = (Integer) b.get(priority);
        if (num != null) {
            return num.intValue();
        }
        h.j(priority, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    @NonNull
    public static Priority valueOf(int i2) {
        Priority priority = (Priority) f16834a.get(i2);
        if (priority != null) {
            return priority;
        }
        c.t(l.i(i2, "Unknown Priority for value "));
        return null;
    }
}
