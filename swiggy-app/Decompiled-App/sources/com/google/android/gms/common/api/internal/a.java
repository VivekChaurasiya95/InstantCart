package com.google.android.gms.common.api.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20597a;
    public final com.google.android.gms.common.api.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.common.api.e f20598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f20599d;

    public a(com.google.android.gms.common.api.i iVar, com.google.android.gms.common.api.e eVar, String str) {
        this.b = iVar;
        this.f20598c = eVar;
        this.f20599d = str;
        this.f20597a = Arrays.hashCode(new Object[]{iVar, eVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return com.facebook.appevents.j.t(this.b, aVar.b) && com.facebook.appevents.j.t(this.f20598c, aVar.f20598c) && com.facebook.appevents.j.t(this.f20599d, aVar.f20599d);
    }

    public final int hashCode() {
        return this.f20597a;
    }
}
