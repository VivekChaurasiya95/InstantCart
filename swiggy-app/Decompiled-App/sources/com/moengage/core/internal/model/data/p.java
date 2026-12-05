package com.moengage.core.internal.model.data;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class p {

    @NotNull
    public static final o Companion = new o();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final KSerializer[] f24272i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24273a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f24276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f24277f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f24278g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f24279h;

    static {
        z1 z1Var = z1.f88597a;
        f24272i = new KSerializer[]{null, null, null, null, null, null, null, new r0(z1Var, z1Var)};
    }

    public /* synthetic */ p(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map) {
        if ((i2 & 1) == 0) {
            this.f24273a = null;
        } else {
            this.f24273a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f24274c = null;
        } else {
            this.f24274c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f24275d = null;
        } else {
            this.f24275d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f24276e = null;
        } else {
            this.f24276e = str5;
        }
        if ((i2 & 32) == 0) {
            this.f24277f = null;
        } else {
            this.f24277f = str6;
        }
        if ((i2 & 64) == 0) {
            this.f24278g = null;
        } else {
            this.f24278g = str7;
        }
        if ((i2 & 128) == 0) {
            this.f24279h = null;
        } else {
            this.f24279h = map;
        }
    }

    public static final /* synthetic */ void b(p pVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        if (bVar.o(serialDescriptor) || pVar.f24273a != null) {
            bVar.i(serialDescriptor, 0, z1.f88597a, pVar.f24273a);
        }
        if (bVar.o(serialDescriptor) || pVar.b != null) {
            bVar.i(serialDescriptor, 1, z1.f88597a, pVar.b);
        }
        if (bVar.o(serialDescriptor) || pVar.f24274c != null) {
            bVar.i(serialDescriptor, 2, z1.f88597a, pVar.f24274c);
        }
        if (bVar.o(serialDescriptor) || pVar.f24275d != null) {
            bVar.i(serialDescriptor, 3, z1.f88597a, pVar.f24275d);
        }
        if (bVar.o(serialDescriptor) || pVar.f24276e != null) {
            bVar.i(serialDescriptor, 4, z1.f88597a, pVar.f24276e);
        }
        if (bVar.o(serialDescriptor) || pVar.f24277f != null) {
            bVar.i(serialDescriptor, 5, z1.f88597a, pVar.f24277f);
        }
        if (bVar.o(serialDescriptor) || pVar.f24278g != null) {
            bVar.i(serialDescriptor, 6, z1.f88597a, pVar.f24278g);
        }
        if (!bVar.o(serialDescriptor) && pVar.f24279h == null) {
            return;
        }
        bVar.i(serialDescriptor, 7, f24272i[7], pVar.f24279h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f24273a, pVar.f24273a) && Intrinsics.e(this.b, pVar.b) && Intrinsics.e(this.f24274c, pVar.f24274c) && Intrinsics.e(this.f24275d, pVar.f24275d) && Intrinsics.e(this.f24276e, pVar.f24276e) && Intrinsics.e(this.f24277f, pVar.f24277f) && Intrinsics.e(this.f24278g, pVar.f24278g) && Intrinsics.e(this.f24279h, pVar.f24279h);
    }

    public final int hashCode() {
        String str = this.f24273a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f24274c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f24275d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f24276e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f24277f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f24278g;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Map map = this.f24279h;
        return iHashCode7 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "BatchSource(source=" + this.f24273a + ", medium=" + this.b + ", campaignName=" + this.f24274c + ", campaignId=" + this.f24275d + ", sourceUrl=" + this.f24276e + ", content=" + this.f24277f + ", term=" + this.f24278g + ", extras=" + this.f24279h + ')';
    }

    public p(String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map) {
        this.f24273a = str;
        this.b = str2;
        this.f24274c = str3;
        this.f24275d = str4;
        this.f24276e = str5;
        this.f24277f = str6;
        this.f24278g = str7;
        this.f24279h = map;
    }
}
