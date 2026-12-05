package com.moengage.core.internal.model.data;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class m {

    @NotNull
    public static final l Companion = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24270a;
    public final String b;

    public /* synthetic */ m(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, k.f24269a.getDescriptor());
            throw null;
        }
        this.f24270a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f24270a, mVar.f24270a) && Intrinsics.e(this.b, mVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f24270a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BatchSession(sessionId=");
        sb.append(this.f24270a);
        sb.append(", startTime=");
        return androidx.camera.camera2.internal.l.t(sb, this.b, ')');
    }

    public m(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f24270a = str;
        this.b = str2;
    }
}
