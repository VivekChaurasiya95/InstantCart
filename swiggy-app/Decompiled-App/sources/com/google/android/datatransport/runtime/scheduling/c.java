package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig$Flag;
import com.google.android.material.shape.e;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c implements com.google.android.datatransport.runtime.dagger.internal.b {
    @Override // javax.inject.a
    public final Object get() {
        e eVar = new e(22);
        HashMap map = new HashMap();
        Priority priority = Priority.DEFAULT;
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            com.google.gson.internal.c.s("Null flags");
            return null;
        }
        map.put(priority, new com.google.android.datatransport.runtime.scheduling.jobscheduling.b(30000L, 86400000L, set));
        Priority priority2 = Priority.HIGHEST;
        if (set == null) {
            com.google.gson.internal.c.s("Null flags");
            return null;
        }
        map.put(priority2, new com.google.android.datatransport.runtime.scheduling.jobscheduling.b(1000L, 86400000L, set));
        Priority priority3 = Priority.VERY_LOW;
        if (set == null) {
            com.google.gson.internal.c.s("Null flags");
            return null;
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(SchedulerConfig$Flag.DEVICE_IDLE)));
        if (setUnmodifiableSet == null) {
            com.google.gson.internal.c.s("Null flags");
            return null;
        }
        map.put(priority3, new com.google.android.datatransport.runtime.scheduling.jobscheduling.b(86400000L, 86400000L, setUnmodifiableSet));
        if (map.keySet().size() >= Priority.values().length) {
            new HashMap();
            return new com.google.android.datatransport.runtime.scheduling.jobscheduling.a(eVar, map);
        }
        defpackage.e.f("Not all priorities have been configured");
        return null;
    }
}
