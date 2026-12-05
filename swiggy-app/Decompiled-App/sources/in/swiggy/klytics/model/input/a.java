package in.swiggy.klytics.model.input;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84622a;
    public final boolean b;

    public a(String str, boolean z) {
        this.f84622a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f84622a.equals(aVar.f84622a) && this.b == aVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f84622a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Advertisement(advertisingId=");
        sb.append(this.f84622a);
        sb.append(", isAdvertisingOptIn=");
        return l.x(sb, this.b, ')');
    }
}
