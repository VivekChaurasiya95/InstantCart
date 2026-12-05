package io.ktor.http;

import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t f86215d = new t("HTTP", 3, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t f86216e = new t("HTTP", 2, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t f86217f = new t("HTTP", 1, 1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final t f86218g = new t("HTTP", 1, 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final t f86219h = new t("SPDY", 3, 0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final t f86220i = new t("QUIC", 1, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f86221a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86222c;

    public t(String str, int i2, int i3) {
        this.f86221a = str;
        this.b = i2;
        this.f86222c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f86221a.equals(tVar.f86221a) && this.b == tVar.b && this.f86222c == tVar.f86222c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f86222c) + androidx.camera.camera2.internal.l.b(this.b, this.f86221a.hashCode() * 31, 31);
    }

    public final String toString() {
        return this.f86221a + IOUtils.DIR_SEPARATOR_UNIX + this.b + FilenameUtils.EXTENSION_SEPARATOR + this.f86222c;
    }
}
