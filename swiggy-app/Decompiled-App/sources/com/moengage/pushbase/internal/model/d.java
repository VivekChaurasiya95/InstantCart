package com.moengage.pushbase.internal.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24699a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f24700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24701d;

    public d(long j2, long j3, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f24699a = j2;
        this.b = str;
        this.f24700c = j3;
        this.f24701d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f24699a == dVar.f24699a && Intrinsics.e(this.b, dVar.b) && this.f24700c == dVar.f24700c && Intrinsics.e(this.f24701d, dVar.f24701d);
    }

    public final int hashCode() {
        return this.f24701d.hashCode() + l.c(w.b(Long.hashCode(this.f24699a) * 31, 31, this.b), 31, this.f24700c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TemplateCampaignEntity(id=");
        sb.append(this.f24699a);
        sb.append(", campaignId=");
        sb.append(this.b);
        sb.append(", expiry=");
        sb.append(this.f24700c);
        sb.append(", payload=");
        return l.t(sb, this.f24701d, ')');
    }
}
