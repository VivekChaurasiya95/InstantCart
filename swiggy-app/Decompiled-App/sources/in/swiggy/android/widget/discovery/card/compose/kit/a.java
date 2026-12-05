package in.swiggy.android.widget.discovery.card.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f70408a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f70410d;

    public a(int i2, int i3, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f70408a = i2;
        this.b = i3;
        this.f70409c = str;
        this.f70410d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f70408a == aVar.f70408a && this.b == aVar.b && Intrinsics.e(this.f70409c, aVar.f70409c) && Intrinsics.e(this.f70410d, aVar.f70410d);
    }

    public final int hashCode() {
        return this.f70410d.hashCode() + w.b(androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f70408a) * 31, 31), 31, this.f70409c);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.w(w.u("CardActivated(cardIndex=", ", videoIndex=", this.f70408a, this.b, ", transition="), this.f70409c, ", direction=", this.f70410d, ")");
    }
}
