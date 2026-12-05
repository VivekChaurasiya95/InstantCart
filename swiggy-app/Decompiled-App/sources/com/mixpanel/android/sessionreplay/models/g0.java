package com.mixpanel.android.sessionreplay.models;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class g0 {

    @NotNull
    public static final f0 Companion = new f0();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final KSerializer[] f23667k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23668a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f23670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f23671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f23672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f23673g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Boolean f23674h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f23675i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f23676j;

    static {
        z1 z1Var = z1.f88597a;
        f23667k = new KSerializer[]{null, null, null, null, null, new r0(z1Var, z1Var), null, null, null, null};
    }

    public /* synthetic */ g0(int i2, int i3, String str, String str2, String str3, String str4, Map map, String str5, Boolean bool, List list, int i4) {
        if (513 != (i2 & 513)) {
            a2.b(i2, 513, e0.f23662a.getDescriptor());
            throw null;
        }
        this.f23668a = i3;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i2 & 4) == 0) {
            this.f23669c = null;
        } else {
            this.f23669c = str2;
        }
        if ((i2 & 8) == 0) {
            this.f23670d = null;
        } else {
            this.f23670d = str3;
        }
        if ((i2 & 16) == 0) {
            this.f23671e = null;
        } else {
            this.f23671e = str4;
        }
        if ((i2 & 32) == 0) {
            this.f23672f = null;
        } else {
            this.f23672f = map;
        }
        if ((i2 & 64) == 0) {
            this.f23673g = null;
        } else {
            this.f23673g = str5;
        }
        if ((i2 & 128) == 0) {
            this.f23674h = null;
        } else {
            this.f23674h = bool;
        }
        if ((i2 & 256) == 0) {
            this.f23675i = null;
        } else {
            this.f23675i = list;
        }
        this.f23676j = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f23668a == g0Var.f23668a && Intrinsics.e(this.b, g0Var.b) && Intrinsics.e(this.f23669c, g0Var.f23669c) && Intrinsics.e(this.f23670d, g0Var.f23670d) && Intrinsics.e(this.f23671e, g0Var.f23671e) && Intrinsics.e(this.f23672f, g0Var.f23672f) && Intrinsics.e(this.f23673g, g0Var.f23673g) && Intrinsics.e(this.f23674h, g0Var.f23674h) && Intrinsics.e(this.f23675i, g0Var.f23675i) && this.f23676j == g0Var.f23676j;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f23668a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f23669c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f23670d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f23671e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Map map = this.f23672f;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        String str5 = this.f23673g;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.f23674h;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        List list = this.f23675i;
        return Integer.hashCode(this.f23676j) + ((iHashCode8 + (list != null ? list.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbN = androidx.compose.ui.unit.a.n(this.f23668a, "SessionNode(type=", ", name=", this.b, ", publicId=");
        androidx.compose.ui.unit.a.z(sbN, this.f23669c, ", systemId=", this.f23670d, ", tagName=");
        sbN.append(this.f23671e);
        sbN.append(", attributes=");
        sbN.append(this.f23672f);
        sbN.append(", textContent=");
        com.appsflyer.internal.k.B(sbN, this.f23673g, ", isStyle=", this.f23674h, ", childNodes=");
        sbN.append(this.f23675i);
        sbN.append(", id=");
        sbN.append(this.f23676j);
        sbN.append(")");
        return sbN.toString();
    }
}
