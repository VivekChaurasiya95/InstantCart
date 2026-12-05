package com.swiggy.app.core.deviceid.lib.info;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class j0 {

    @NotNull
    public static final i0 Companion = new i0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final KSerializer[] f26430f = {new kotlinx.serialization.internal.e(kotlinx.serialization.internal.z1.f88597a, 0), null, null, null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f26431a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f26434e;

    public /* synthetic */ j0(int i2, String str, String str2, String str3, String str4, List list) {
        if (1 != (i2 & 1)) {
            kotlinx.serialization.internal.a2.b(i2, 1, h0.f26411a.getDescriptor());
            throw null;
        }
        this.f26431a = list;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i2 & 4) == 0) {
            this.f26432c = null;
        } else {
            this.f26432c = str2;
        }
        if ((i2 & 8) == 0) {
            this.f26433d = null;
        } else {
            this.f26433d = str3;
        }
        if ((i2 & 16) == 0) {
            this.f26434e = null;
        } else {
            this.f26434e = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return Intrinsics.e(this.f26431a, j0Var.f26431a) && Intrinsics.e(this.b, j0Var.b) && Intrinsics.e(this.f26432c, j0Var.f26432c) && Intrinsics.e(this.f26433d, j0Var.f26433d) && Intrinsics.e(this.f26434e, j0Var.f26434e);
    }

    public final int hashCode() {
        int iHashCode = this.f26431a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f26432c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f26433d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f26434e;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbK = com.google.android.gms.internal.ads.a.k("DevicePersonalizationInfo(availableLocales=", ", defaultLanguage=", this.b, this.f26431a, ", regionOrCountry=");
        androidx.compose.ui.unit.a.z(sbK, this.f26432c, ", ringtoneSource=", this.f26433d, ", timeZone=");
        return androidx.camera.camera2.internal.l.v(sbK, this.f26434e, ")");
    }

    public j0(List list, String str, String str2, String str3, String str4) {
        list.getClass();
        this.f26431a = list;
        this.b = str;
        this.f26432c = str2;
        this.f26433d = str3;
        this.f26434e = str4;
    }
}
