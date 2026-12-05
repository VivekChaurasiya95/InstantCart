package com.moengage.core.internal.model.data;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.moengage.core.internal.data.reports.ReportSyncTriggerPoint;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class d0 {

    @NotNull
    public static final c0 Companion = new c0();
    public static final KSerializer[] o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f24234a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f24235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f24236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f24237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.moengage.core.internal.model.network.data.k f24238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f24239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f24240h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Map f24241i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f24242j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ReportSyncTriggerPoint f24243k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Integer f24244l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f24245m;
    public kotlinx.serialization.json.z n;

    static {
        kotlinx.serialization.internal.e eVar = new kotlinx.serialization.internal.e(n.f24271a, 0);
        z1 z1Var = z1.f88597a;
        o = new KSerializer[]{null, null, null, eVar, null, null, new r0(z1Var, z1Var), new kotlinx.serialization.internal.e(com.moengage.core.internal.model.k.f24345a, 0), new r0(z1Var, z1Var), null, ReportSyncTriggerPoint.Companion.serializer(), null, null, null};
    }

    public d0(int i2, String str, String str2, long j2, List list, m mVar, com.moengage.core.internal.model.network.data.k kVar, Map map, List list2, Map map2, String str3, ReportSyncTriggerPoint reportSyncTriggerPoint, Integer num, String str4, kotlinx.serialization.json.z zVar) {
        if ((i2 & 1) == 0) {
            this.f24234a = null;
        } else {
            this.f24234a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f24235c = -1L;
        } else {
            this.f24235c = j2;
        }
        if ((i2 & 8) == 0) {
            this.f24236d = EmptyList.f87280a;
        } else {
            this.f24236d = list;
        }
        if ((i2 & 16) == 0) {
            this.f24237e = null;
        } else {
            this.f24237e = mVar;
        }
        if ((i2 & 32) == 0) {
            this.f24238f = null;
        } else {
            this.f24238f = kVar;
        }
        if ((i2 & 64) == 0) {
            this.f24239g = null;
        } else {
            this.f24239g = map;
        }
        if ((i2 & 128) == 0) {
            this.f24240h = null;
        } else {
            this.f24240h = list2;
        }
        if ((i2 & 256) == 0) {
            this.f24241i = null;
        } else {
            this.f24241i = map2;
        }
        if ((i2 & 512) == 0) {
            this.f24242j = null;
        } else {
            this.f24242j = str3;
        }
        if ((i2 & 1024) == 0) {
            this.f24243k = null;
        } else {
            this.f24243k = reportSyncTriggerPoint;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.f24244l = null;
        } else {
            this.f24244l = num;
        }
        if ((i2 & 4096) == 0) {
            this.f24245m = null;
        } else {
            this.f24245m = str4;
        }
        if ((i2 & 8192) == 0) {
            this.n = null;
        } else {
            this.n = zVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return Intrinsics.e(this.f24234a, d0Var.f24234a) && Intrinsics.e(this.b, d0Var.b) && this.f24235c == d0Var.f24235c && Intrinsics.e(this.f24236d, d0Var.f24236d) && Intrinsics.e(this.f24237e, d0Var.f24237e) && Intrinsics.e(this.f24238f, d0Var.f24238f) && Intrinsics.e(this.f24239g, d0Var.f24239g) && Intrinsics.e(this.f24240h, d0Var.f24240h) && Intrinsics.e(this.f24241i, d0Var.f24241i) && Intrinsics.e(this.f24242j, d0Var.f24242j) && this.f24243k == d0Var.f24243k && Intrinsics.e(this.f24244l, d0Var.f24244l) && Intrinsics.e(this.f24245m, d0Var.f24245m) && Intrinsics.e(this.n, d0Var.n);
    }

    public final int hashCode() {
        String str = this.f24234a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.c((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f24235c), 31, this.f24236d);
        m mVar = this.f24237e;
        int iHashCode2 = (iD + (mVar == null ? 0 : mVar.hashCode())) * 31;
        com.moengage.core.internal.model.network.data.k kVar = this.f24238f;
        int iHashCode3 = (iHashCode2 + (kVar == null ? 0 : Boolean.hashCode(kVar.f24404a))) * 31;
        Map map = this.f24239g;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        List list = this.f24240h;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Map map2 = this.f24241i;
        int iHashCode6 = (iHashCode5 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str3 = this.f24242j;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ReportSyncTriggerPoint reportSyncTriggerPoint = this.f24243k;
        int iHashCode8 = (iHashCode7 + (reportSyncTriggerPoint == null ? 0 : reportSyncTriggerPoint.hashCode())) * 31;
        Integer num = this.f24244l;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.f24245m;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        kotlinx.serialization.json.z zVar = this.n;
        return iHashCode10 + (zVar != null ? zVar.f88705a.hashCode() : 0);
    }

    public final String toString() {
        return "ReportSyncMeta(bid=" + this.f24234a + ", requestTime=" + this.b + ", batchNumber=" + this.f24235c + ", source=" + this.f24236d + ", session=" + this.f24237e + ", devicePreferences=" + this.f24238f + ", integratedModules=" + this.f24239g + ", integrations=" + this.f24240h + ", featureUsage=" + this.f24241i + ", applicationState=" + this.f24242j + ", triggerPoint=" + this.f24243k + ", retryCount=" + this.f24244l + ", retryReason=" + this.f24245m + ", lastFailedBatch=" + this.n + ')';
    }

    public d0(String str, String str2, ArrayList arrayList) {
        EmptyList emptyList = EmptyList.f87280a;
        emptyList.getClass();
        this.f24234a = str;
        this.b = str2;
        this.f24235c = -1L;
        this.f24236d = emptyList;
        this.f24237e = null;
        this.f24238f = null;
        this.f24239g = null;
        this.f24240h = arrayList;
        this.f24241i = null;
        this.f24242j = null;
        this.f24243k = null;
        this.f24244l = null;
        this.f24245m = null;
        this.n = null;
    }
}
