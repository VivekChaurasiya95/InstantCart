package com.moengage.pushbase.model;

import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24755a;
    public final HashMap b;

    public c(long j2, HashMap map) {
        this.f24755a = j2;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f24755a == cVar.f24755a && this.b.equals(cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.f24755a) * 31);
    }

    public final String toString() {
        return "CampaignAttributes(sentTime=" + this.f24755a + ", attributes=" + this.b + ')';
    }
}
