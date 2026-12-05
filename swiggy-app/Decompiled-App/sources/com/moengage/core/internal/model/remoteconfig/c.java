package com.moengage.core.internal.model.remoteconfig;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24431a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f24433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f24434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f24435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Set f24436g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Set f24437h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f24438i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashSet f24439j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f24440k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f24441l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f24442m;
    public final long n;
    public final Set o;
    public final Set p;
    public final long q;
    public final Set r;

    public c(long j2, long j3, int i2, Set set, HashSet hashSet, long j4, Set set2, Set set3, boolean z, HashSet hashSet2, long j5, int i3, boolean z2, long j6, Set set4, Set set5, long j7, Set set6) {
        set.getClass();
        set2.getClass();
        set3.getClass();
        set4.getClass();
        set5.getClass();
        set6.getClass();
        this.f24431a = j2;
        this.b = j3;
        this.f24432c = i2;
        this.f24433d = set;
        this.f24434e = hashSet;
        this.f24435f = j4;
        this.f24436g = set2;
        this.f24437h = set3;
        this.f24438i = z;
        this.f24439j = hashSet2;
        this.f24440k = j5;
        this.f24441l = i3;
        this.f24442m = z2;
        this.n = j6;
        this.o = set4;
        this.p = set5;
        this.q = j7;
        this.r = set6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f24431a == cVar.f24431a && this.b == cVar.b && this.f24432c == cVar.f24432c && Intrinsics.e(this.f24433d, cVar.f24433d) && this.f24434e.equals(cVar.f24434e) && this.f24435f == cVar.f24435f && Intrinsics.e(this.f24436g, cVar.f24436g) && Intrinsics.e(this.f24437h, cVar.f24437h) && this.f24438i == cVar.f24438i && this.f24439j.equals(cVar.f24439j) && this.f24440k == cVar.f24440k && this.f24441l == cVar.f24441l && this.f24442m == cVar.f24442m && this.n == cVar.n && Intrinsics.e(this.o, cVar.o) && Intrinsics.e(this.p, cVar.p) && this.q == cVar.q && Intrinsics.e(this.r, cVar.r);
    }

    public final int hashCode() {
        return this.r.hashCode() + l.c(androidx.compose.ui.unit.a.c(this.p, androidx.compose.ui.unit.a.c(this.o, l.c(w.c(l.b(this.f24441l, l.c((this.f24439j.hashCode() + w.c(androidx.compose.ui.unit.a.c(this.f24437h, androidx.compose.ui.unit.a.c(this.f24436g, l.c((this.f24434e.hashCode() + androidx.compose.ui.unit.a.c(this.f24433d, l.b(this.f24432c, l.c(Long.hashCode(this.f24431a) * 31, 31, this.b), 31), 31)) * 31, 31, this.f24435f), 31), 31), 31, this.f24438i)) * 31, 31, this.f24440k), 31), 31, this.f24442m), 31, this.n), 31), 31), 31, this.q);
    }

    public final String toString() {
        return "RemoteDataTrackingConfig(dataSyncRetryInterval=" + this.f24431a + ", periodicFlushTime=" + this.b + ", eventBatchCount=" + this.f24432c + ", blackListedEvents=" + this.f24433d + ", flushEvents=" + this.f24434e + ", userAttributeCacheTime=" + this.f24435f + ", blockUniqueIdRegex=" + this.f24436g + ", blackListedUserAttributes=" + this.f24437h + ", isPeriodicFlushEnabled=" + this.f24438i + ", whitelistedEvents=" + this.f24439j + ", backgroundModeDataSyncInterval=" + this.f24440k + ", maxReportAddBatchRetry=" + this.f24441l + ", isInstantAppCloseSyncEnabled=" + this.f24442m + ", delayedAppCloseSyncInterval=" + this.n + ", identities=" + this.o + ", blackListedDeviceAttributes=" + this.p + ", portfolioUserAttributeCacheTime=" + this.q + ", portfolioBlacklistedUserAttribute=" + this.r + ')';
    }
}
