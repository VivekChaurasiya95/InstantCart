package com.swiggy.android.dw.expression;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class t implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25457a;

    public t(String str) {
        str.getClass();
        this.f25457a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && Intrinsics.e(this.f25457a, ((t) obj).f25457a);
    }

    public final int hashCode() {
        return this.f25457a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("StringValue(value=", this.f25457a, ")");
    }
}
