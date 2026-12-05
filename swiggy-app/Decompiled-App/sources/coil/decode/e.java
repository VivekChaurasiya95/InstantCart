package coil.decode;

import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BitmapDrawable f13128a;
    public final boolean b;

    public e(BitmapDrawable bitmapDrawable, boolean z) {
        this.f13128a = bitmapDrawable;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f13128a.equals(eVar.f13128a) && this.b == eVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f13128a.hashCode() * 31);
    }
}
