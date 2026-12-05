package in.swiggy.android.screenshotcapture.internal.store.db;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63196a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f63197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f63198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f63199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f63200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f63201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f63202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f63203i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f63204j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f63205k;

    public d(String str, String str2, long j2, String str3, String str4, int i2, long j3, long j4, long j5, String str5, String str6) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        str6.getClass();
        this.f63196a = str;
        this.b = str2;
        this.f63197c = j2;
        this.f63198d = str3;
        this.f63199e = str4;
        this.f63200f = i2;
        this.f63201g = j3;
        this.f63202h = j4;
        this.f63203i = j5;
        this.f63204j = str5;
        this.f63205k = str6;
    }

    public final int a() {
        return this.f63200f;
    }

    public final long b() {
        return this.f63201g;
    }

    public final long c() {
        return this.f63203i;
    }

    public final String d() {
        return this.b;
    }

    public final long e() {
        return this.f63197c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f63196a, dVar.f63196a) && Intrinsics.e(this.b, dVar.b) && this.f63197c == dVar.f63197c && Intrinsics.e(this.f63198d, dVar.f63198d) && Intrinsics.e(this.f63199e, dVar.f63199e) && this.f63200f == dVar.f63200f && this.f63201g == dVar.f63201g && this.f63202h == dVar.f63202h && this.f63203i == dVar.f63203i && Intrinsics.e(this.f63204j, dVar.f63204j) && Intrinsics.e(this.f63205k, dVar.f63205k);
    }

    public final String f() {
        return this.f63196a;
    }

    public final String g() {
        return this.f63205k;
    }

    public final String h() {
        return this.f63198d;
    }

    public final int hashCode() {
        return this.f63205k.hashCode() + w.b(l.c(l.c(l.c(l.b(this.f63200f, w.b(w.b(l.c(w.b(this.f63196a.hashCode() * 31, 31, this.b), 31, this.f63197c), 31, this.f63198d), 31, this.f63199e), 31), 31, this.f63201g), 31, this.f63202h), 31, this.f63203i), 31, this.f63204j);
    }

    public final String i() {
        return this.f63204j;
    }

    public final String j() {
        return this.f63199e;
    }

    public final long k() {
        return this.f63202h;
    }

    public final String toString() {
        StringBuilder sbW = w.w("ScreenshotEntity(id=", this.f63196a, ", filePath=", this.b, ", fileSizeBytes=");
        sbW.append(this.f63197c);
        sbW.append(", mimeType=");
        sbW.append(this.f63198d);
        sbW.append(", state=");
        sbW.append(this.f63199e);
        sbW.append(", attemptCount=");
        sbW.append(this.f63200f);
        l.C(this.f63201g, ", createdAtMs=", ", updatedAtMs=", sbW);
        sbW.append(this.f63202h);
        l.C(this.f63203i, ", expiresAtMs=", ", sessionId=", sbW);
        return l.w(sbW, this.f63204j, ", metadataJson=", this.f63205k, ")");
    }
}
