package com.moengage.core.internal.model.logging;

import androidx.camera.camera2.internal.l;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24352a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24353c;

    public f(String str, List list, String str2) {
        str.getClass();
        list.getClass();
        this.f24352a = str;
        this.b = list;
        this.f24353c = str2;
    }

    public final String a() {
        return this.f24353c;
    }

    public final List b() {
        return this.b;
    }

    public final String c() {
        return this.f24352a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f24352a, fVar.f24352a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f24353c, fVar.f24353c);
    }

    public final int hashCode() {
        int iD = l.d(this.f24352a.hashCode() * 31, 31, this.b);
        String str = this.f24353c;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RemoteMessage(message=");
        sb.append(this.f24352a);
        sb.append(", logData=");
        sb.append(this.b);
        sb.append(", errorString=");
        return l.t(sb, this.f24353c, ')');
    }
}
