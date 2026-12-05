package com.moengage.pushbase.internal.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f24702a;
    public final CharSequence b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f24703c;

    public e(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        this.f24702a = charSequence;
        this.b = charSequence2;
        this.f24703c = charSequence3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f24702a, eVar.f24702a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f24703c, eVar.f24703c);
    }

    public final int hashCode() {
        return this.f24703c.hashCode() + ((this.b.hashCode() + (this.f24702a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TextContent(title=" + ((Object) this.f24702a) + ", message=" + ((Object) this.b) + ", summary=" + ((Object) this.f24703c) + ')';
    }
}
