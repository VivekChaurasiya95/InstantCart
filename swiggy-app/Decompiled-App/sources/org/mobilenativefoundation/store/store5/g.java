package org.mobilenativefoundation.store.store5;

import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes8.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f90516a;

    static {
        kotlin.time.e eVar = kotlin.time.f.b;
        long jJ0 = com.google.android.play.core.appupdate.b.J0(24, DurationUnit.HOURS);
        long j2 = e.f90509h;
        if (kotlin.time.f.d(j2, j2)) {
            f90516a = new e(jJ0, j2, 100L);
        } else {
            defpackage.e.f("Cannot set expireAfterWrite with expireAfterAccess already set");
        }
    }
}
