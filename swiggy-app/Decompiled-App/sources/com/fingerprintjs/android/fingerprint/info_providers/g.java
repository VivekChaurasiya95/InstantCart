package com.fingerprintjs.android.fingerprint.info_providers;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f16445c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f16446a;
    public final List b;

    static {
        EmptyList emptyList = EmptyList.f87280a;
        f16445c = new g(emptyList, emptyList);
    }

    public g(List list, List list2) {
        list.getClass();
        list2.getClass();
        this.f16446a = list;
        this.b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f16446a, gVar.f16446a) && Intrinsics.e(this.b, gVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f16446a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CpuInfo(commonInfo=");
        sb.append(this.f16446a);
        sb.append(", perProcessorInfo=");
        return androidx.activity.a.p(sb, this.b, ')');
    }
}
