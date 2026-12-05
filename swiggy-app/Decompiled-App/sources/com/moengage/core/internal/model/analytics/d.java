package com.moengage.core.internal.model.analytics;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24209a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f24210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f24211d;

    public d(String str, String str2, c cVar, long j2) {
        str.getClass();
        str2.getClass();
        this.f24209a = str;
        this.b = str2;
        this.f24210c = cVar;
        this.f24211d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f24209a, dVar.f24209a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f24210c, dVar.f24210c) && this.f24211d == dVar.f24211d;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() + (this.f24209a.hashCode() * 31);
        c cVar = this.f24210c;
        if (cVar != null) {
            cVar.getClass();
        }
        return Long.hashCode(this.f24211d) + (iHashCode * 961);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserSession(sessionId=");
        sb.append(this.f24209a);
        sb.append(", startTime=");
        sb.append(this.b);
        sb.append(", source=");
        sb.append(this.f24210c);
        sb.append(", lastInteractionTime=");
        return androidx.activity.a.n(sb, this.f24211d, ')');
    }
}
