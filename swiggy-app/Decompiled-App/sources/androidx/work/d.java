package androidx.work;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f12365a;
    public final boolean b;

    public d(boolean z, Uri uri) {
        uri.getClass();
        this.f12365a = uri;
        this.b = z;
    }

    public final Uri a() {
        return this.f12365a;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!d.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        d dVar = (d) obj;
        return Intrinsics.e(this.f12365a, dVar.f12365a) && this.b == dVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f12365a.hashCode() * 31);
    }
}
