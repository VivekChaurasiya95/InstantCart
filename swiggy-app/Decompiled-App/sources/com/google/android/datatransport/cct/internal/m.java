package com.google.android.datatransport.cct.internal;

/* JADX INFO: loaded from: classes.dex */
public final class m extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f16664a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f16666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f16667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f16668f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f16669g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f16670h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f16671i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f16672j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f16673k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f16674l;

    public m(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f16664a = num;
        this.b = str;
        this.f16665c = str2;
        this.f16666d = str3;
        this.f16667e = str4;
        this.f16668f = str5;
        this.f16669g = str6;
        this.f16670h = str7;
        this.f16671i = str8;
        this.f16672j = str9;
        this.f16673k = str10;
        this.f16674l = str11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!this.f16664a.equals(((m) aVar).f16664a)) {
            return false;
        }
        if (!this.b.equals(((m) aVar).b)) {
            return false;
        }
        if (!this.f16665c.equals(((m) aVar).f16665c)) {
            return false;
        }
        if (!this.f16666d.equals(((m) aVar).f16666d)) {
            return false;
        }
        if (!this.f16667e.equals(((m) aVar).f16667e)) {
            return false;
        }
        if (!this.f16668f.equals(((m) aVar).f16668f)) {
            return false;
        }
        if (!this.f16669g.equals(((m) aVar).f16669g)) {
            return false;
        }
        if (!this.f16670h.equals(((m) aVar).f16670h)) {
            return false;
        }
        if (!this.f16671i.equals(((m) aVar).f16671i)) {
            return false;
        }
        if (!this.f16672j.equals(((m) aVar).f16672j)) {
            return false;
        }
        if (this.f16673k.equals(((m) aVar).f16673k)) {
            return this.f16674l.equals(((m) aVar).f16674l);
        }
        return false;
    }

    public final int hashCode() {
        return this.f16674l.hashCode() ^ ((((((((((((((((((((((this.f16664a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.f16665c.hashCode()) * 1000003) ^ this.f16666d.hashCode()) * 1000003) ^ this.f16667e.hashCode()) * 1000003) ^ this.f16668f.hashCode()) * 1000003) ^ this.f16669g.hashCode()) * 1000003) ^ this.f16670h.hashCode()) * 1000003) ^ this.f16671i.hashCode()) * 1000003) ^ this.f16672j.hashCode()) * 1000003) ^ this.f16673k.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidClientInfo{sdkVersion=");
        sb.append(this.f16664a);
        sb.append(", model=");
        sb.append(this.b);
        sb.append(", hardware=");
        sb.append(this.f16665c);
        sb.append(", device=");
        sb.append(this.f16666d);
        sb.append(", product=");
        sb.append(this.f16667e);
        sb.append(", osBuild=");
        sb.append(this.f16668f);
        sb.append(", manufacturer=");
        sb.append(this.f16669g);
        sb.append(", fingerprint=");
        sb.append(this.f16670h);
        sb.append(", locale=");
        sb.append(this.f16671i);
        sb.append(", country=");
        sb.append(this.f16672j);
        sb.append(", mccMnc=");
        sb.append(this.f16673k);
        sb.append(", applicationBuild=");
        return androidx.camera.camera2.internal.l.v(sb, this.f16674l, "}");
    }
}
