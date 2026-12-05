package com.moengage.core.internal.model.network.config;

import androidx.camera.camera2.internal.l;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class k {

    @NotNull
    public static final j Companion = new j();
    public static final KSerializer[] O;
    public final long A;
    public final int B;
    public final String C;
    public final long D;
    public final Set E;
    public final String F;
    public final String G;
    public final long H;
    public final Map I;
    public final String J;
    public final Set K;
    public final String L;
    public final long M;
    public final Set N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24370a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f24373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f24374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f24375g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f24376h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f24377i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f24378j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f24379k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Set f24380l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Set f24381m;
    public final long n;
    public final Set o;
    public final long p;
    public final long q;
    public final Set r;
    public final String s;
    public final Set t;
    public final String u;
    public final String v;
    public final Set w;
    public final Set x;
    public final long y;
    public final String z;

    static {
        z1 z1Var = z1.f88597a;
        O = new KSerializer[]{null, null, null, null, null, null, null, null, null, null, null, new kotlinx.serialization.internal.e(z1Var, 1), new kotlinx.serialization.internal.e(z1Var, 1), null, new kotlinx.serialization.internal.e(z1Var, 1), null, null, new kotlinx.serialization.internal.e(z1Var, 1), null, new kotlinx.serialization.internal.e(z1Var, 1), null, null, new kotlinx.serialization.internal.e(z1Var, 1), new kotlinx.serialization.internal.e(z1Var, 1), null, null, null, null, null, null, new kotlinx.serialization.internal.e(z1Var, 1), null, null, null, new r0(z1Var, o0.f88561a), null, new kotlinx.serialization.internal.e(z1Var, 1), null, null, new kotlinx.serialization.internal.e(z1Var, 1)};
    }

    public k(int i2, int i3, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j2, long j3, int i4, long j4, Set set, Set set2, long j5, Set set3, long j6, long j7, Set set4, String str8, Set set5, String str9, String str10, Set set6, Set set7, long j8, String str11, long j9, int i5, String str12, long j10, Set set8, String str13, String str14, long j11, Map map, String str15, Set set9, String str16, long j12, Set set10) {
        if ((i2 & 1) == 0) {
            this.f24370a = "allowed";
        } else {
            this.f24370a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = "allowed";
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f24371c = "allowed";
        } else {
            this.f24371c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f24372d = "blocked";
        } else {
            this.f24372d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f24373e = "blocked";
        } else {
            this.f24373e = str5;
        }
        if ((i2 & 32) == 0) {
            this.f24374f = "allowed";
        } else {
            this.f24374f = str6;
        }
        if ((i2 & 64) == 0) {
            this.f24375g = "blocked";
        } else {
            this.f24375g = str7;
        }
        if ((i2 & 128) == 0) {
            this.f24376h = 1800L;
        } else {
            this.f24376h = j2;
        }
        this.f24377i = (i2 & 256) == 0 ? 60L : j3;
        this.f24378j = (i2 & 512) == 0 ? 30 : i4;
        if ((i2 & 1024) == 0) {
            this.f24379k = 10800L;
        } else {
            this.f24379k = j4;
        }
        this.f24380l = (i2 & Barcode.FORMAT_PDF417) == 0 ? EmptySet.f87282a : set;
        this.f24381m = (i2 & 4096) == 0 ? EmptySet.f87282a : set2;
        if ((i2 & 8192) == 0) {
            this.n = 43200L;
        } else {
            this.n = j5;
        }
        this.o = (i2 & 16384) == 0 ? EmptySet.f87282a : set3;
        this.p = (32768 & i2) != 0 ? j6 : 10800L;
        this.q = (65536 & i2) != 0 ? j7 : 1800L;
        this.r = (131072 & i2) == 0 ? EmptySet.f87282a : set4;
        this.s = (262144 & i2) == 0 ? "no_log" : str8;
        this.t = (524288 & i2) == 0 ? EmptySet.f87282a : set5;
        if ((1048576 & i2) == 0) {
            this.u = "blocked";
        } else {
            this.u = str9;
        }
        if ((2097152 & i2) == 0) {
            this.v = "allowed";
        } else {
            this.v = str10;
        }
        this.w = (4194304 & i2) == 0 ? EmptySet.f87282a : set6;
        this.x = (8388608 & i2) == 0 ? EmptySet.f87282a : set7;
        if ((16777216 & i2) == 0) {
            this.y = 43200L;
        } else {
            this.y = j8;
        }
        if ((33554432 & i2) == 0) {
            this.z = "blocked";
        } else {
            this.z = str11;
        }
        this.A = (67108864 & i2) == 0 ? 604800L : j9;
        this.B = (134217728 & i2) == 0 ? 1000 : i5;
        if ((268435456 & i2) == 0) {
            this.C = "blocked";
        } else {
            this.C = str12;
        }
        this.D = (536870912 & i2) == 0 ? 3L : j10;
        this.E = (1073741824 & i2) == 0 ? EmptySet.f87282a : set8;
        if ((i2 & Integer.MIN_VALUE) == 0) {
            this.F = "blocked";
        } else {
            this.F = str13;
        }
        if ((i3 & 1) == 0) {
            this.G = "allowed";
        } else {
            this.G = str14;
        }
        this.H = (i3 & 2) == 0 ? 5184000L : j11;
        this.I = (i3 & 4) == 0 ? com.moengage.core.internal.remoteconfig.d.f24507c : map;
        if ((i3 & 8) == 0) {
            this.J = "blocked";
        } else {
            this.J = str15;
        }
        this.K = (i3 & 16) == 0 ? EmptySet.f87282a : set9;
        this.L = (i3 & 32) == 0 ? null : str16;
        if ((i3 & 64) == 0) {
            this.M = 43200L;
        } else {
            this.M = j12;
        }
        this.N = (i3 & 128) == 0 ? EmptySet.f87282a : set10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f24370a, kVar.f24370a) && Intrinsics.e(this.b, kVar.b) && Intrinsics.e(this.f24371c, kVar.f24371c) && Intrinsics.e(this.f24372d, kVar.f24372d) && Intrinsics.e(this.f24373e, kVar.f24373e) && Intrinsics.e(this.f24374f, kVar.f24374f) && Intrinsics.e(this.f24375g, kVar.f24375g) && this.f24376h == kVar.f24376h && this.f24377i == kVar.f24377i && this.f24378j == kVar.f24378j && this.f24379k == kVar.f24379k && Intrinsics.e(this.f24380l, kVar.f24380l) && Intrinsics.e(this.f24381m, kVar.f24381m) && this.n == kVar.n && Intrinsics.e(this.o, kVar.o) && this.p == kVar.p && this.q == kVar.q && Intrinsics.e(this.r, kVar.r) && Intrinsics.e(this.s, kVar.s) && Intrinsics.e(this.t, kVar.t) && Intrinsics.e(this.u, kVar.u) && Intrinsics.e(this.v, kVar.v) && Intrinsics.e(this.w, kVar.w) && Intrinsics.e(this.x, kVar.x) && this.y == kVar.y && Intrinsics.e(this.z, kVar.z) && this.A == kVar.A && this.B == kVar.B && Intrinsics.e(this.C, kVar.C) && this.D == kVar.D && Intrinsics.e(this.E, kVar.E) && Intrinsics.e(this.F, kVar.F) && Intrinsics.e(this.G, kVar.G) && this.H == kVar.H && Intrinsics.e(this.I, kVar.I) && Intrinsics.e(this.J, kVar.J) && Intrinsics.e(this.K, kVar.K) && Intrinsics.e(this.L, kVar.L) && this.M == kVar.M && Intrinsics.e(this.N, kVar.N);
    }

    public final int hashCode() {
        int iC = androidx.compose.ui.unit.a.c(this.K, w.b(androidx.activity.a.d(this.I, l.c(w.b(w.b(androidx.compose.ui.unit.a.c(this.E, l.c(w.b(l.b(this.B, l.c(w.b(l.c(androidx.compose.ui.unit.a.c(this.x, androidx.compose.ui.unit.a.c(this.w, w.b(w.b(androidx.compose.ui.unit.a.c(this.t, w.b(androidx.compose.ui.unit.a.c(this.r, l.c(l.c(androidx.compose.ui.unit.a.c(this.o, l.c(androidx.compose.ui.unit.a.c(this.f24381m, androidx.compose.ui.unit.a.c(this.f24380l, l.c(l.b(this.f24378j, l.c(l.c(w.b(w.b(w.b(w.b(w.b(w.b(this.f24370a.hashCode() * 31, 31, this.b), 31, this.f24371c), 31, this.f24372d), 31, this.f24373e), 31, this.f24374f), 31, this.f24375g), 31, this.f24376h), 31, this.f24377i), 31), 31, this.f24379k), 31), 31), 31, this.n), 31), 31, this.p), 31, this.q), 31), 31, this.s), 31), 31, this.u), 31, this.v), 31), 31), 31, this.y), 31, this.z), 31, this.A), 31), 31, this.C), 31, this.D), 31), 31, this.F), 31, this.G), 31, this.H), 31), 31, this.J), 31);
        String str = this.L;
        return this.N.hashCode() + l.c((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.M);
    }

    public final String toString() {
        return "ConfigResponse(appState=" + this.f24370a + ", inAppState=" + this.b + ", geofenceState=" + this.f24371c + ", pushAmpState=" + this.f24372d + ", rttState=" + this.f24373e + ", periodicFlushState=" + this.f24374f + ", remoteLoggingState=" + this.f24375g + ", dataSyncRetryInterval=" + this.f24376h + ", periodicFlushTime=" + this.f24377i + ", eventBatchCount=" + this.f24378j + ", pushAmpSyncDelay=" + this.f24379k + ", blackListedEvents=" + this.f24380l + ", flushEvents=" + this.f24381m + ", userAttributeCacheTime=" + this.n + ", blockUniqueIdRegex=" + this.o + ", rttSyncTime=" + this.p + ", sessionInActiveDuration=" + this.q + ", sourceIdentifiers=" + this.r + ", logLevel=" + this.s + ", blackListedUserAttributes=" + this.t + ", cardState=" + this.u + ", inAppsStatsLoggingState=" + this.v + ", whitelistedOEMs=" + this.w + ", whitelistedEvents=" + this.x + ", backgroundModeDataSyncInterval=" + this.y + ", gzipState=" + this.z + ", syncInterval=" + this.A + ", reportAddMaxRetryCount=" + this.B + ", isInstantAppCloseSyncEnabled=" + this.C + ", delayedAppCloseSyncInterval=" + this.D + ", userIdentifiers=" + this.E + ", conditionEvaluatorKmmState=" + this.F + ", crashTrackerStatus=" + this.G + ", crashTrackerCacheInterval=" + this.H + ", gifBlackListedOEMs=" + this.I + ", accessibilityStatus=" + this.J + ", blackListedDeviceAttributes=" + this.K + ", dataCenter=" + this.L + ", portfolioUserAttributeCacheTime=" + this.M + ", portfolioBlacklistedUserAttribute=" + this.N + ')';
    }
}
