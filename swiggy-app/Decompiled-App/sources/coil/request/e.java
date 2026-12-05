package coil.request;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f13335a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f13336c;

    public e(Drawable drawable, k kVar, Throwable th) {
        this.f13335a = drawable;
        this.b = kVar;
        this.f13336c = th;
    }

    @Override // coil.request.l
    public final Drawable a() {
        return this.f13335a;
    }

    @Override // coil.request.l
    public final k b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f13335a, eVar.f13335a) && Intrinsics.e(this.b, eVar.b) && this.f13336c.equals(eVar.f13336c);
    }

    public final int hashCode() {
        Drawable drawable = this.f13335a;
        int iHashCode = drawable == null ? 0 : drawable.hashCode();
        return this.f13336c.hashCode() + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }
}
