package com.mixpanel.android.sessionreplay.network;

import com.appsflyer.internal.k;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23725a;
    public final String b;

    public /* synthetic */ f(int i2, String str, boolean z) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, d.f23724a.getDescriptor());
            throw null;
        }
        this.f23725a = z;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f23725a == fVar.f23725a && Intrinsics.e(this.b, fVar.b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f23725a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return k.h("RecordingSettings(isEnabled=", ", error=", this.b, this.f23725a, ")");
    }
}
