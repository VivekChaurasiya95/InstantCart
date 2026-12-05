package com.moengage.core.internal.collection.impl;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f24003a;

    public a() {
        Map mapC = p0.c();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f24003a = linkedHashMap;
        linkedHashMap.putAll(mapC);
    }

    public final Boolean a() {
        Object obj = this.f24003a.get("shouldDeInitialiseGlobalInstance");
        if (obj == null) {
            return null;
        }
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        throw new ClassCastException("shouldDeInitialiseGlobalInstance is not of type Boolean");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        return Intrinsics.e(this.f24003a, ((a) obj).f24003a);
    }

    public final String toString() {
        return this.f24003a.toString();
    }
}
