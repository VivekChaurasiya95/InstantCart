package com.moengage.campaigns.core.internal.model.ulink;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class j {

    @NotNull
    public static final i Companion = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23872a;

    public /* synthetic */ j(int i2, String str) {
        if (1 == (i2 & 1)) {
            this.f23872a = str;
        } else {
            a2.b(i2, 1, h.f23871a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && Intrinsics.e(this.f23872a, ((j) obj).f23872a);
    }

    public final int hashCode() {
        return this.f23872a.hashCode();
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.t(new StringBuilder("UniversalLinkClickMetaData(requestId="), this.f23872a, ')');
    }

    public j(String str) {
        this.f23872a = str;
    }
}
