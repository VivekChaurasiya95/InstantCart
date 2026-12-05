package in.swiggy.android.commonsui.exoplayer;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32229a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f32230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f32232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f32233f;

    public d(int i2, String str, String str2, String str3, String str4, String str5) {
        this.f32229a = str;
        this.b = str2;
        this.f32230c = str3;
        this.f32231d = i2;
        this.f32232e = str4;
        this.f32233f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f32229a.equals(dVar.f32229a) && this.b.equals(dVar.b) && this.f32230c.equals(dVar.f32230c) && this.f32231d == dVar.f32231d && this.f32232e.equals(dVar.f32232e) && this.f32233f.equals(dVar.f32233f);
    }

    public final int hashCode() {
        return this.f32233f.hashCode() + w.b(l.b(this.f32231d, w.b(w.b(this.f32229a.hashCode() * 31, 31, this.b), 31, this.f32230c), 31), 31, this.f32232e);
    }

    public final String toString() {
        StringBuilder sbW = w.w("PendingFallback(videoId=", this.f32229a, ", webmUrl=", this.b, ", mp4Url=");
        androidx.compose.ui.unit.a.y(sbW, this.f32230c, ", errorCode=", this.f32231d, ", errorName=");
        return l.w(sbW, this.f32232e, ", errorMessage=", this.f32233f, ")");
    }
}
