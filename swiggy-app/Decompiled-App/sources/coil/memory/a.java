package coil.memory;

import android.graphics.Bitmap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f13292a;
    public final Map b;

    public a(Bitmap bitmap, Map map) {
        this.f13292a = bitmap;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f13292a.equals(aVar.f13292a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f13292a.hashCode() * 31);
    }

    public final String toString() {
        return "Value(bitmap=" + this.f13292a + ", extras=" + this.b + ')';
    }
}
