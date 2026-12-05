package com.google.android.gms.common.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class s implements com.google.android.gms.common.api.e {
    public static final s b = new s(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20791a;

    public /* synthetic */ s(String str) {
        this.f20791a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s) {
            return com.facebook.appevents.j.t(this.f20791a, ((s) obj).f20791a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20791a});
    }
}
