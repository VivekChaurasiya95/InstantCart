package com.moengage.core.internal.model.data;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class g {

    @NotNull
    public static final f Companion = new f();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final KSerializer[] f24248j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24249a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f24250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f24251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f24252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.moengage.core.internal.model.network.data.k f24253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f24254g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f24255h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Map f24256i;

    static {
        kotlinx.serialization.internal.e eVar = new kotlinx.serialization.internal.e(n.f24271a, 0);
        z1 z1Var = z1.f88597a;
        f24248j = new KSerializer[]{null, null, null, eVar, null, null, new r0(z1Var, z1Var), new kotlinx.serialization.internal.e(com.moengage.core.internal.model.k.f24345a, 0), new r0(z1Var, z1Var)};
    }

    public g(int i2, String str, String str2, long j2, List list, m mVar, com.moengage.core.internal.model.network.data.k kVar, Map map, List list2, Map map2) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, e.f24246a.getDescriptor());
            throw null;
        }
        this.f24249a = str;
        this.b = str2;
        this.f24250c = j2;
        if ((i2 & 8) == 0) {
            this.f24251d = EmptyList.f87280a;
        } else {
            this.f24251d = list;
        }
        if ((i2 & 16) == 0) {
            this.f24252e = null;
        } else {
            this.f24252e = mVar;
        }
        if ((i2 & 32) == 0) {
            this.f24253f = null;
        } else {
            this.f24253f = kVar;
        }
        if ((i2 & 64) == 0) {
            this.f24254g = null;
        } else {
            this.f24254g = map;
        }
        if ((i2 & 128) == 0) {
            this.f24255h = null;
        } else {
            this.f24255h = list2;
        }
        if ((i2 & 256) == 0) {
            this.f24256i = null;
        } else {
            this.f24256i = map2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f24249a, gVar.f24249a) && Intrinsics.e(this.b, gVar.b) && this.f24250c == gVar.f24250c && Intrinsics.e(this.f24251d, gVar.f24251d) && Intrinsics.e(this.f24252e, gVar.f24252e) && Intrinsics.e(this.f24253f, gVar.f24253f) && Intrinsics.e(this.f24254g, gVar.f24254g) && Intrinsics.e(this.f24255h, gVar.f24255h) && Intrinsics.e(this.f24256i, gVar.f24256i);
    }

    public final int hashCode() {
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.c(defpackage.w.b(this.f24249a.hashCode() * 31, 31, this.b), 31, this.f24250c), 31, this.f24251d);
        m mVar = this.f24252e;
        int iHashCode = (iD + (mVar == null ? 0 : mVar.hashCode())) * 31;
        com.moengage.core.internal.model.network.data.k kVar = this.f24253f;
        int iHashCode2 = (iHashCode + (kVar == null ? 0 : Boolean.hashCode(kVar.f24404a))) * 31;
        Map map = this.f24254g;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        List list = this.f24255h;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Map map2 = this.f24256i;
        return iHashCode4 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        return "BatchMetaData(bid=" + this.f24249a + ", requestTime=" + this.b + ", batchNumber=" + this.f24250c + ", source=" + this.f24251d + ", session=" + this.f24252e + ", devicePreferences=" + this.f24253f + ", integratedModules=" + this.f24254g + ", integrations=" + this.f24255h + ", featureUsage=" + this.f24256i + ')';
    }

    public g(String str, String str2, long j2, List list, m mVar, com.moengage.core.internal.model.network.data.k kVar, LinkedHashMap linkedHashMap, ArrayList arrayList, Map map) {
        list.getClass();
        this.f24249a = str;
        this.b = str2;
        this.f24250c = j2;
        this.f24251d = list;
        this.f24252e = mVar;
        this.f24253f = kVar;
        this.f24254g = linkedHashMap;
        this.f24255h = arrayList;
        this.f24256i = map;
    }
}
