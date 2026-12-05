package com.swiggy.app.core.deviceid.lib.info;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class l {

    @NotNull
    public static final k Companion = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f26441a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f26442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26443d;

    public /* synthetic */ l(int i2, Integer num, String str, Integer num2, String str2) {
        if ((i2 & 1) == 0) {
            this.f26441a = null;
        } else {
            this.f26441a = num;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i2 & 4) == 0) {
            this.f26442c = null;
        } else {
            this.f26442c = num2;
        }
        if ((i2 & 8) == 0) {
            this.f26443d = null;
        } else {
            this.f26443d = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f26441a, lVar.f26441a) && Intrinsics.e(this.b, lVar.b) && Intrinsics.e(this.f26442c, lVar.f26442c) && Intrinsics.e(this.f26443d, lVar.f26443d);
    }

    public final int hashCode() {
        Integer num = this.f26441a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.f26442c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.f26443d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "BatteryInfo(capacity=" + this.f26441a + ", health=" + this.b + ", level=" + this.f26442c + ", status=" + this.f26443d + ")";
    }

    public l(Integer num, String str, Integer num2, String str2) {
        this.f26441a = num;
        this.b = str;
        this.f26442c = num2;
        this.f26443d = str2;
    }
}
