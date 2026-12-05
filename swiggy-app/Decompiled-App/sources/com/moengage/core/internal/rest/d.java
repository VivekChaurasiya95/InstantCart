package com.moengage.core.internal.rest;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class d extends e {

    @NotNull
    public static final c Companion = new c();
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24525c;

    public /* synthetic */ d(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, b.f24524a.getDescriptor());
            throw null;
        }
        this.b = str;
        this.f24525c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f24525c, dVar.f24525c);
    }

    public final int hashCode() {
        return this.f24525c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Jwt(token=");
        sb.append(this.b);
        sb.append(", identifier=");
        return androidx.camera.camera2.internal.l.t(sb, this.f24525c, ')');
    }

    public d(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.b = str;
        this.f24525c = str2;
    }
}
