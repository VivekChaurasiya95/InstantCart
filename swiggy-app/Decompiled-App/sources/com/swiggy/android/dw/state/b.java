package com.swiggy.android.dw.state;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f26320a;

    public b(Map map) {
        this.f26320a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f26320a.equals(((b) obj).f26320a);
    }

    public final int hashCode() {
        return this.f26320a.hashCode();
    }

    public final String toString() {
        return "EffectiveThemeProperties(colors=" + this.f26320a + ")";
    }
}
