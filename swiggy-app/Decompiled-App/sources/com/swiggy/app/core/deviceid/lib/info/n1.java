package com.swiggy.app.core.deviceid.lib.info;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class n1 {

    @NotNull
    public static final m1 Companion = new m1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Long f26456a;
    public final Long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f26457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f26458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f26459e;

    public /* synthetic */ n1(int i2, Long l2, Long l3, Long l4, Long l5, Long l6) {
        if ((i2 & 1) == 0) {
            this.f26456a = null;
        } else {
            this.f26456a = l2;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = l3;
        }
        if ((i2 & 4) == 0) {
            this.f26457c = null;
        } else {
            this.f26457c = l4;
        }
        if ((i2 & 8) == 0) {
            this.f26458d = null;
        } else {
            this.f26458d = l5;
        }
        if ((i2 & 16) == 0) {
            this.f26459e = null;
        } else {
            this.f26459e = l6;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n1)) {
            return false;
        }
        n1 n1Var = (n1) obj;
        return Intrinsics.e(this.f26456a, n1Var.f26456a) && Intrinsics.e(this.b, n1Var.b) && Intrinsics.e(this.f26457c, n1Var.f26457c) && Intrinsics.e(this.f26458d, n1Var.f26458d) && Intrinsics.e(this.f26459e, n1Var.f26459e);
    }

    public final int hashCode() {
        Long l2 = this.f26456a;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        Long l3 = this.b;
        int iHashCode2 = (iHashCode + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.f26457c;
        int iHashCode3 = (iHashCode2 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.f26458d;
        int iHashCode4 = (iHashCode3 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.f26459e;
        return iHashCode4 + (l6 != null ? l6.hashCode() : 0);
    }

    public final String toString() {
        return "MemoryInfo(totalExternalStorageSpace=" + this.f26456a + ", freeExternalStorageSpace=" + this.b + ", totalInternalStorageSpace=" + this.f26457c + ", freeInternalStorageSpace=" + this.f26458d + ", totalRAM=" + this.f26459e + ")";
    }

    public n1(Long l2, Long l3, Long l4, Long l5, Long l6) {
        this.f26456a = l2;
        this.b = l3;
        this.f26457c = l4;
        this.f26458d = l5;
        this.f26459e = l6;
    }
}
