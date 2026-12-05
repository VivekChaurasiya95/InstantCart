package com.moengage.campaigns.core.internal.model.ulink;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.json.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f23863a;
    public final m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f23864c;

    public /* synthetic */ c(int i2, p pVar, m mVar, z zVar) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, a.f23862a.getDescriptor());
            throw null;
        }
        this.f23863a = pVar;
        this.b = mVar;
        if ((i2 & 4) == 0) {
            this.f23864c = null;
        } else {
            this.f23864c = zVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f23863a, cVar.f23863a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f23864c, cVar.f23864c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f23863a.hashCode() * 31)) * 31;
        z zVar = this.f23864c;
        return iHashCode + (zVar == null ? 0 : zVar.f88705a.hashCode());
    }

    public final String toString() {
        return "UniversalClickTrackPayload(metaData=" + this.f23863a + ", trackingData=" + this.b + ", debugMeta=" + this.f23864c + ')';
    }

    public c(p pVar, m mVar, z zVar) {
        this.f23863a = pVar;
        this.b = mVar;
        this.f23864c = zVar;
    }
}
