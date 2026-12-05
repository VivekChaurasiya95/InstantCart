package com.moengage.campaigns.core.internal.model.ulink;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class m {

    @NotNull
    public static final l Companion = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23874a;
    public final long b;

    public /* synthetic */ m(int i2, String str, long j2) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, k.f23873a.getDescriptor());
            throw null;
        }
        this.f23874a = str;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f23874a, mVar.f23874a) && this.b == mVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f23874a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UniversalLinkClickTrackData(campaignInfo=");
        sb.append(this.f23874a);
        sb.append(", clickTimestamp=");
        return androidx.activity.a.n(sb, this.b, ')');
    }

    public m(String str, long j2) {
        str.getClass();
        this.f23874a = str;
        this.b = j2;
    }
}
