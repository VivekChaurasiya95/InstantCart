package com.moengage.core.internal.model.analytics;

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
    public static final KSerializer[] f24201i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24202a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f24205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f24206f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f24207g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f24208h;

    static {
        z1 z1Var = z1.f88597a;
        f24201i = new KSerializer[]{null, null, null, null, null, null, null, new r0(z1Var, z1Var)};
    }

    public /* synthetic */ c(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map) {
        if ((i2 & 1) == 0) {
            this.f24202a = null;
        } else {
            this.f24202a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f24203c = null;
        } else {
            this.f24203c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f24204d = null;
        } else {
            this.f24204d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f24205e = null;
        } else {
            this.f24205e = str5;
        }
        if ((i2 & 32) == 0) {
            this.f24206f = null;
        } else {
            this.f24206f = str6;
        }
        if ((i2 & 64) == 0) {
            this.f24207g = null;
        } else {
            this.f24207g = str7;
        }
        if ((i2 & 128) == 0) {
            this.f24208h = p0.c();
        } else {
            this.f24208h = map;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!c.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        c cVar = (c) obj;
        return Intrinsics.e(this.f24202a, cVar.f24202a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f24203c, cVar.f24203c) && Intrinsics.e(this.f24204d, cVar.f24204d) && Intrinsics.e(this.f24206f, cVar.f24206f) && Intrinsics.e(this.f24207g, cVar.f24207g) && Intrinsics.e(this.f24208h, cVar.f24208h);
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        return "TrafficSource(source=" + this.f24202a + ", medium=" + this.b + ", campaignName=" + this.f24203c + ", campaignId=" + this.f24204d + ", sourceUrl=" + this.f24205e + ", content=" + this.f24206f + ", term=" + this.f24207g + ", extras=" + this.f24208h + ')';
    }

    public c(String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map) {
        map.getClass();
        this.f24202a = str;
        this.b = str2;
        this.f24203c = str3;
        this.f24204d = str4;
        this.f24205e = str5;
        this.f24206f = str6;
        this.f24207g = str7;
        this.f24208h = map;
    }

    public /* synthetic */ c(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? null : str7, p0.c());
    }
}
