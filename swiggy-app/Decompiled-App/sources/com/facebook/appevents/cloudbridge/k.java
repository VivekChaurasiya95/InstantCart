package com.facebook.appevents.cloudbridge;

import defpackage.w;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15960a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15961c;

    public k(String str, String str2, String str3) {
        this.f15960a = str;
        this.b = str2;
        this.f15961c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f15960a.equals(kVar.f15960a) && this.b.equals(kVar.b) && this.f15961c.equals(kVar.f15961c);
    }

    public final int hashCode() {
        return this.f15961c.hashCode() + w.b(this.f15960a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CloudBridgeCredentials(datasetID=");
        sb.append(this.f15960a);
        sb.append(", cloudBridgeURL=");
        sb.append(this.b);
        sb.append(", accessKey=");
        return androidx.camera.camera2.internal.l.t(sb, this.f15961c, ')');
    }
}
