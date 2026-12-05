package com.moengage.core.internal.model.database.entity.analytics;

import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final KSerializer[] f24303i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24304a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f24307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f24308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f24309g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f24310h;

    static {
        z1 z1Var = z1.f88597a;
        f24303i = new KSerializer[]{null, null, null, null, null, null, null, new r0(z1Var, z1Var)};
    }

    public /* synthetic */ c(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map) {
        if ((i2 & 1) == 0) {
            this.f24304a = null;
        } else {
            this.f24304a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f24305c = null;
        } else {
            this.f24305c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f24306d = null;
        } else {
            this.f24306d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f24307e = null;
        } else {
            this.f24307e = str5;
        }
        if ((i2 & 32) == 0) {
            this.f24308f = null;
        } else {
            this.f24308f = str6;
        }
        if ((i2 & 64) == 0) {
            this.f24309g = null;
        } else {
            this.f24309g = str7;
        }
        if ((i2 & 128) == 0) {
            this.f24310h = p0.c();
        } else {
            this.f24310h = map;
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
        return Intrinsics.e(this.f24304a, cVar.f24304a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f24305c, cVar.f24305c) && Intrinsics.e(this.f24306d, cVar.f24306d) && Intrinsics.e(this.f24307e, cVar.f24307e) && Intrinsics.e(this.f24308f, cVar.f24308f) && Intrinsics.e(this.f24309g, cVar.f24309g) && Intrinsics.e(this.f24310h, cVar.f24310h);
    }

    public final int hashCode() {
        String str = this.f24304a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f24305c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f24306d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f24307e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f24308f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f24309g;
        return this.f24310h.hashCode() + ((iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "TrafficSourceEntity(source=" + this.f24304a + ", medium=" + this.b + ", campaignName=" + this.f24305c + ", campaignId=" + this.f24306d + ", sourceUrl=" + this.f24307e + ", content=" + this.f24308f + ", term=" + this.f24309g + ", extras=" + this.f24310h + ')';
    }

    public c(String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map) {
        map.getClass();
        this.f24304a = str;
        this.b = str2;
        this.f24305c = str3;
        this.f24306d = str4;
        this.f24307e = str5;
        this.f24308f = str6;
        this.f24309g = str7;
        this.f24310h = map;
    }
}
