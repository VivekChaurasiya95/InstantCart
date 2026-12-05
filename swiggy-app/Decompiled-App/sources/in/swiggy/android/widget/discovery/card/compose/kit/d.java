package in.swiggy.android.widget.discovery.card.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f70413a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f70415d;

    public d(int i2, int i3, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f70413a = i2;
        this.b = i3;
        this.f70414c = str;
        this.f70415d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f70413a == dVar.f70413a && this.b == dVar.b && Intrinsics.e(this.f70414c, dVar.f70414c) && Intrinsics.e(this.f70415d, dVar.f70415d);
    }

    public final int hashCode() {
        return this.f70415d.hashCode() + w.b(androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f70413a) * 31, 31), 31, this.f70414c);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.w(w.u("MediaPrepared(cardIndex=", ", videoIndex=", this.f70413a, this.b, ", transition="), this.f70414c, ", direction=", this.f70415d, ")");
    }
}
