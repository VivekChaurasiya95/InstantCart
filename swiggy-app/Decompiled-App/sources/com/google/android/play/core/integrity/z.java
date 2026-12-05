package com.google.android.play.core.integrity;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22721a;
    public final Set b;

    public z(String str, Set set) {
        this.f22721a = str;
        this.b = set;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        String str = zVar.f22721a;
        String str2 = this.f22721a;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        return this.b.equals(zVar.b);
    }

    public final int hashCode() {
        String str = this.f22721a;
        return ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.w(new StringBuilder("StandardIntegrityTokenRequest{requestHash="), this.f22721a, ", verdictOptOut=", this.b.toString(), "}");
    }
}
