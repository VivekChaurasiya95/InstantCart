package com.moengage.core.internal.model.reports;

import com.moengage.core.internal.data.reports.ReportSyncTriggerPoint;
import defpackage.w;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24457a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReportSyncTriggerPoint f24458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f24459d;

    public c(long j2, String str, ReportSyncTriggerPoint reportSyncTriggerPoint, Map map) {
        reportSyncTriggerPoint.getClass();
        map.getClass();
        this.f24457a = j2;
        this.b = str;
        this.f24458c = reportSyncTriggerPoint;
        this.f24459d = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f24457a == cVar.f24457a && Intrinsics.e(this.b, cVar.b) && this.f24458c == cVar.f24458c && Intrinsics.e(this.f24459d, cVar.f24459d);
    }

    public final int hashCode() {
        return this.f24459d.hashCode() + ((this.f24458c.hashCode() + w.b(Long.hashCode(this.f24457a) * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "SyncMeta(syncInterval=" + this.f24457a + ", syncType=" + this.b + ", triggerPoint=" + this.f24458c + ", extras=" + this.f24459d + ')';
    }

    public /* synthetic */ c(long j2, String str, ReportSyncTriggerPoint reportSyncTriggerPoint) {
        this(j2, str, reportSyncTriggerPoint, p0.c());
    }
}
