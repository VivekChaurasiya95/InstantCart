package com.moengage.core.internal.model.network.logger;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class d {

    @NotNull
    public static final c Companion = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24418a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f24419c;

    public /* synthetic */ d(int i2, String str, String str2, g gVar) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, b.f24417a.getDescriptor());
            throw null;
        }
        this.f24418a = str;
        this.b = str2;
        this.f24419c = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f24418a, dVar.f24418a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f24419c, dVar.f24419c);
    }

    public final int hashCode() {
        return this.f24419c.hashCode() + w.b(this.f24418a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "LogRequestField(logType=" + this.f24418a + ", sentTime=" + this.b + ", lakeFields=" + this.f24419c + ')';
    }

    public d(String str, String str2, g gVar) {
        str.getClass();
        str2.getClass();
        this.f24418a = str;
        this.b = str2;
        this.f24419c = gVar;
    }
}
