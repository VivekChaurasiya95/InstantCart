package com.swiggy.lynx.plugin.core.common;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26956a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26957c;

    public c(int i2, String str, String str2, String str3) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, a.b);
            throw null;
        }
        this.f26956a = str;
        this.b = str2;
        this.f26957c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f26956a, cVar.f26956a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f26957c, cVar.f26957c);
    }

    public final int hashCode() {
        return this.f26957c.hashCode() + w.b(this.f26956a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ButtonMeta(id=");
        sb.append(this.f26956a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", type=");
        return l.t(sb, this.f26957c, ')');
    }
}
