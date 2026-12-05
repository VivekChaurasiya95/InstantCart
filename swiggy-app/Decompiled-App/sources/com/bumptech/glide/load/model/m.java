package com.bumptech.glide.load.model;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class m implements com.bumptech.glide.load.d {
    public final n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final URL f15350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f15351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f15352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public URL f15353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile byte[] f15354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15355h;

    public m(String str, n nVar) {
        this.f15350c = null;
        if (TextUtils.isEmpty(str)) {
            com.google.gson.internal.c.t("Must not be null or empty");
            throw null;
        }
        this.f15351d = str;
        com.bumptech.glide.e.h(nVar, "Argument must not be null");
        this.b = nVar;
    }

    @Override // com.bumptech.glide.load.d
    public final void b(MessageDigest messageDigest) {
        if (this.f15354g == null) {
            this.f15354g = c().getBytes(com.bumptech.glide.load.d.f15107a);
        }
        messageDigest.update(this.f15354g);
    }

    public String c() {
        String str = this.f15351d;
        if (str != null) {
            return str;
        }
        URL url = this.f15350c;
        com.bumptech.glide.e.h(url, "Argument must not be null");
        return url.toString();
    }

    public final String d() {
        if (TextUtils.isEmpty(this.f15352e)) {
            String string = this.f15351d;
            if (TextUtils.isEmpty(string)) {
                URL url = this.f15350c;
                com.bumptech.glide.e.h(url, "Argument must not be null");
                string = url.toString();
            }
            this.f15352e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f15352e;
    }

    @Override // com.bumptech.glide.load.d
    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (c().equals(mVar.c()) && this.b.equals(mVar.b)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.d
    public final int hashCode() {
        if (this.f15355h == 0) {
            int iHashCode = c().hashCode();
            this.f15355h = iHashCode;
            this.f15355h = this.b.hashCode() + (iHashCode * 31);
        }
        return this.f15355h;
    }

    public final String toString() {
        return c();
    }

    public m(String str) {
        this(str, n.Y0);
    }

    public m(URL url) {
        q qVar = n.Y0;
        com.bumptech.glide.e.h(url, "Argument must not be null");
        this.f15350c = url;
        this.f15351d = null;
        com.bumptech.glide.e.h(qVar, "Argument must not be null");
        this.b = qVar;
    }
}
