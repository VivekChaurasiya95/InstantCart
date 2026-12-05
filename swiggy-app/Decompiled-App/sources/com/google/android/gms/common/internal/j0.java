package com.google.android.gms.common.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20769a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f20770c;

    public j0(String str, String str2, boolean z) {
        c0.f(str);
        this.f20769a = str;
        c0.f(str2);
        this.b = str2;
        this.f20770c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return com.facebook.appevents.j.t(this.f20769a, j0Var.f20769a) && com.facebook.appevents.j.t(this.b, j0Var.b) && com.facebook.appevents.j.t(null, null) && this.f20770c == j0Var.f20770c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20769a, this.b, null, 4225, Boolean.valueOf(this.f20770c)});
    }

    public final String toString() {
        String str = this.f20769a;
        if (str != null) {
            return str;
        }
        c0.i(null);
        throw null;
    }
}
