package com.swiggy.lynx.webinterface;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27020a;
    public final CharSequence b;

    public e(int i2, CharSequence charSequence) {
        charSequence.getClass();
        this.f27020a = i2;
        this.b = charSequence;
    }

    public final int a() {
        return this.f27020a;
    }

    public final CharSequence b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f27020a == eVar.f27020a && Intrinsics.e(this.b, eVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f27020a) * 31);
    }

    public final String toString() {
        return "LynxResourceError(errorCode=" + this.f27020a + ", errorDescription=" + ((Object) this.b) + ')';
    }
}
