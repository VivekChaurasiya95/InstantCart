package com.swiggy.android.dw.expression;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class s implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f25456a;

    public s(LinkedHashMap linkedHashMap) {
        this.f25456a = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && this.f25456a.equals(((s) obj).f25456a);
    }

    public final int hashCode() {
        return this.f25456a.hashCode();
    }

    public final String toString() {
        return "ObjectValue(value=" + this.f25456a + ")";
    }
}
