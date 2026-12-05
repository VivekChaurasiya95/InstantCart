package com.moengage.core.internal.model.network.data;

import com.google.mlkit.vision.barcode.common.Barcode;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.json.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class e {

    @NotNull
    public static final d Companion = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24386a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f24389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f24390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f24391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f24392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f24393i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Integer f24394j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f24395k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Integer f24396l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f24397m;
    public final h n;
    public final z o;

    public /* synthetic */ e(int i2, String str, Integer num, String str2, String str3, String str4, String str5, String str6, Integer num2, Integer num3, Integer num4, String str7, Integer num5, String str8, h hVar, z zVar) {
        if (24639 != (i2 & 24639)) {
            a2.b(i2, 24639, c.f24385a.getDescriptor());
            throw null;
        }
        this.f24386a = str;
        this.b = num;
        this.f24387c = str2;
        this.f24388d = str3;
        this.f24389e = str4;
        this.f24390f = str5;
        if ((i2 & 64) == 0) {
            this.f24391g = null;
        } else {
            this.f24391g = str6;
        }
        if ((i2 & 128) == 0) {
            this.f24392h = null;
        } else {
            this.f24392h = num2;
        }
        if ((i2 & 256) == 0) {
            this.f24393i = null;
        } else {
            this.f24393i = num3;
        }
        if ((i2 & 512) == 0) {
            this.f24394j = null;
        } else {
            this.f24394j = num4;
        }
        if ((i2 & 1024) == 0) {
            this.f24395k = null;
        } else {
            this.f24395k = str7;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.f24396l = null;
        } else {
            this.f24396l = num5;
        }
        if ((i2 & 4096) == 0) {
            this.f24397m = null;
        } else {
            this.f24397m = str8;
        }
        this.n = hVar;
        this.o = zVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f24386a, eVar.f24386a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f24387c, eVar.f24387c) && Intrinsics.e(this.f24388d, eVar.f24388d) && Intrinsics.e(this.f24389e, eVar.f24389e) && Intrinsics.e(this.f24390f, eVar.f24390f) && Intrinsics.e(this.f24391g, eVar.f24391g) && Intrinsics.e(this.f24392h, eVar.f24392h) && Intrinsics.e(this.f24393i, eVar.f24393i) && Intrinsics.e(this.f24394j, eVar.f24394j) && Intrinsics.e(this.f24395k, eVar.f24395k) && Intrinsics.e(this.f24396l, eVar.f24396l) && Intrinsics.e(this.f24397m, eVar.f24397m) && Intrinsics.e(this.n, eVar.n) && Intrinsics.e(this.o, eVar.o);
    }

    public final int hashCode() {
        String str = this.f24386a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.f24387c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f24388d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f24389e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f24390f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f24391g;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num2 = this.f24392h;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f24393i;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.f24394j;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str7 = this.f24395k;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num5 = this.f24396l;
        int iHashCode12 = (iHashCode11 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str8 = this.f24397m;
        return this.o.f88705a.hashCode() + ((this.n.hashCode() + ((iHashCode12 + (str8 != null ? str8.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "DeviceDataPayload(osVersion=" + this.f24386a + ", osApiLevel=" + this.b + ", deviceName=" + this.f24387c + ", modelName=" + this.f24388d + ", productName=" + this.f24389e + ", manufacturerName=" + this.f24390f + ", carrierName=" + this.f24391g + ", deviceDensityDpi=" + this.f24392h + ", deviceWidth=" + this.f24393i + ", deviceHeight=" + this.f24394j + ", gaid=" + this.f24395k + ", isLimitedAdTracking=" + this.f24396l + ", androidId=" + this.f24397m + ", meta=" + this.n + ", queryParams=" + this.o + ')';
    }

    public e(String str, Integer num, String str2, String str3, String str4, String str5, String str6, Integer num2, Integer num3, Integer num4, String str7, Integer num5, String str8, h hVar, z zVar) {
        this.f24386a = str;
        this.b = num;
        this.f24387c = str2;
        this.f24388d = str3;
        this.f24389e = str4;
        this.f24390f = str5;
        this.f24391g = str6;
        this.f24392h = num2;
        this.f24393i = num3;
        this.f24394j = num4;
        this.f24395k = str7;
        this.f24396l = num5;
        this.f24397m = str8;
        this.n = hVar;
        this.o = zVar;
    }
}
