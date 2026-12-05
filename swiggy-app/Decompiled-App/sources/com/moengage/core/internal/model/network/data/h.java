package com.moengage.core.internal.model.network.data;

import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class h {

    @NotNull
    public static final g Companion = new g();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final KSerializer[] f24399e = {null, null, null, new kotlinx.serialization.internal.e(com.moengage.core.internal.model.k.f24345a, 0)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24400a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f24401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f24402d;

    public /* synthetic */ h(int i2, String str, String str2, k kVar, List list) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, f.f24398a.getDescriptor());
            throw null;
        }
        this.f24400a = str;
        this.b = str2;
        this.f24401c = kVar;
        this.f24402d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f24400a, hVar.f24400a) && Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f24401c, hVar.f24401c) && Intrinsics.e(this.f24402d, hVar.f24402d);
    }

    public final int hashCode() {
        int iC = w.c(w.b(this.f24400a.hashCode() * 31, 31, this.b), 31, this.f24401c.f24404a);
        List list = this.f24402d;
        return iC + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceMeta(batchId=");
        sb.append(this.f24400a);
        sb.append(", requestTime=");
        sb.append(this.b);
        sb.append(", deviceTrackingPreferences=");
        sb.append(this.f24401c);
        sb.append(", integrations=");
        return androidx.activity.a.p(sb, this.f24402d, ')');
    }

    public h(String str, String str2, k kVar, ArrayList arrayList) {
        this.f24400a = str;
        this.b = str2;
        this.f24401c = kVar;
        this.f24402d = arrayList;
    }
}
