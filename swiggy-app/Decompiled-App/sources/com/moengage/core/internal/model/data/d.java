package com.moengage.core.internal.model.data;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class d {

    @NotNull
    public static final c Companion = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final KSerializer[] f24229f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24230a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f24231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f24233e;

    static {
        z1 z1Var = z1.f88597a;
        f24229f = new KSerializer[]{null, new r0(z1Var, z1Var), new r0(z1Var, z1Var), null, null};
    }

    public /* synthetic */ d(int i2, String str, Map map, Map map2, String str2, String str3) {
        if ((i2 & 1) == 0) {
            this.f24230a = null;
        } else {
            this.f24230a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = map;
        }
        if ((i2 & 4) == 0) {
            this.f24231c = null;
        } else {
            this.f24231c = map2;
        }
        if ((i2 & 8) == 0) {
            this.f24232d = null;
        } else {
            this.f24232d = str2;
        }
        if ((i2 & 16) == 0) {
            this.f24233e = null;
        } else {
            this.f24233e = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f24230a, dVar.f24230a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f24231c, dVar.f24231c) && Intrinsics.e(this.f24232d, dVar.f24232d) && Intrinsics.e(this.f24233e, dVar.f24233e);
    }

    public final int hashCode() {
        String str = this.f24230a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map map = this.b;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map map2 = this.f24231c;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str2 = this.f24232d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f24233e;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BatchIdentifiers(moeUserId=");
        sb.append(this.f24230a);
        sb.append(", userIdentities=");
        sb.append(this.b);
        sb.append(", previousIdentities=");
        sb.append(this.f24231c);
        sb.append(", segmentAnonymousId=");
        sb.append(this.f24232d);
        sb.append(", mParticleAnonymousId=");
        return androidx.camera.camera2.internal.l.t(sb, this.f24233e, ')');
    }

    public d(String str, Map map, Map map2, String str2, String str3) {
        this.f24230a = str;
        this.b = map;
        this.f24231c = map2;
        this.f24232d = str2;
        this.f24233e = str3;
    }
}
