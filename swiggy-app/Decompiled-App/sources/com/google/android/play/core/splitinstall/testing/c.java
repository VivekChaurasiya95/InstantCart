package com.google.android.play.core.splitinstall.testing;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f22851c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f22852a;
    public final Map b;

    static {
        Map mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap());
        if (mapUnmodifiableMap != null) {
            f22851c = new c(null, mapUnmodifiableMap);
        } else {
            com.google.gson.internal.c.s("Null splitInstallErrorCodeByModule");
        }
    }

    public c(Integer num, Map map) {
        this.f22852a = num;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            Integer num = cVar.f22852a;
            Integer num2 = this.f22852a;
            if (num2 != null ? num2.equals(num) : num == null) {
                if (this.b.equals(cVar.b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Integer num = this.f22852a;
        return this.b.hashCode() ^ (((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "LocalTestingConfig{defaultSplitInstallErrorCode=" + this.f22852a + ", splitInstallErrorCodeByModule=" + String.valueOf(this.b) + "}";
    }
}
