package com.moengage.core.internal.rest;

import android.net.Uri;
import com.bumptech.glide.manager.q;
import defpackage.w;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RequestType f24528a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f24529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri f24531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f24532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f24533g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f24534h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q f24535i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f24536j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f24537k;

    public h(RequestType requestType, LinkedHashMap linkedHashMap, z zVar, String str, Uri uri, int i2, boolean z, ArrayList arrayList, q qVar, boolean z2, boolean z3) {
        requestType.getClass();
        linkedHashMap.getClass();
        str.getClass();
        uri.getClass();
        arrayList.getClass();
        qVar.getClass();
        this.f24528a = requestType;
        this.b = linkedHashMap;
        this.f24529c = zVar;
        this.f24530d = str;
        this.f24531e = uri;
        this.f24532f = i2;
        this.f24533g = z;
        this.f24534h = arrayList;
        this.f24535i = qVar;
        this.f24536j = z2;
        this.f24537k = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f24528a == hVar.f24528a && Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f24529c, hVar.f24529c) && Intrinsics.e(this.f24530d, hVar.f24530d) && Intrinsics.e(this.f24531e, hVar.f24531e) && this.f24532f == hVar.f24532f && this.f24533g == hVar.f24533g && Intrinsics.e(this.f24534h, hVar.f24534h) && Intrinsics.e(this.f24535i, hVar.f24535i) && this.f24536j == hVar.f24536j && this.f24537k == hVar.f24537k;
    }

    public final int hashCode() {
        int iD = androidx.activity.a.d(this.b, this.f24528a.hashCode() * 31, 31);
        z zVar = this.f24529c;
        return Boolean.hashCode(this.f24537k) + w.c((this.f24535i.hashCode() + androidx.camera.camera2.internal.l.d(w.c(androidx.camera.camera2.internal.l.b(this.f24532f, (this.f24531e.hashCode() + w.b((iD + (zVar == null ? 0 : zVar.f88705a.hashCode())) * 31, 31, this.f24530d)) * 31, 31), 31, this.f24533g), 31, this.f24534h)) * 31, 31, this.f24536j);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request(requestType=");
        sb.append(this.f24528a);
        sb.append(", headers=");
        sb.append(this.b);
        sb.append(", requestBody=");
        sb.append(this.f24529c);
        sb.append(", contentType=");
        sb.append(this.f24530d);
        sb.append(", uri=");
        sb.append(this.f24531e);
        sb.append(", timeOut=");
        sb.append(this.f24532f);
        sb.append(", shouldLogRequest=");
        sb.append(this.f24533g);
        sb.append(", interceptors=");
        sb.append(this.f24534h);
        sb.append(", networkDataEncryptionKey=");
        sb.append(this.f24535i);
        sb.append(", shouldCloseConnectionAfterRequest=");
        sb.append(this.f24536j);
        sb.append(", shouldAuthenticateRequest=");
        return androidx.camera.camera2.internal.l.x(sb, this.f24537k, ')');
    }
}
