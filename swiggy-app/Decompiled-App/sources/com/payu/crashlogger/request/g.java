package com.payu.crashlogger.request;

import java.util.UUID;
import kotlin.text.x;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f25129a;

    static {
        new g(new UUID(0L, 0L));
    }

    public g(UUID uuid) {
        uuid = uuid == null ? UUID.randomUUID() : uuid;
        uuid.getClass();
        this.f25129a = uuid;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && g.class.equals(obj.getClass()) && this.f25129a.compareTo(((g) obj).f25129a) == 0;
    }

    public final int hashCode() {
        return this.f25129a.hashCode();
    }

    public final String toString() {
        String string = this.f25129a.toString();
        string.getClass();
        return x.t(string, "-", "", false);
    }
}
