package in.swiggy.android.compose.mrocart;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f33829a;
    public final in.swiggy.dls.componentkit.basecrouton.models.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.animation.core.b f33830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f33831d;

    public y(Object obj, in.swiggy.dls.componentkit.basecrouton.models.i iVar, androidx.compose.animation.core.b bVar, boolean z) {
        this.f33829a = obj;
        this.b = iVar;
        this.f33830c = bVar;
        this.f33831d = z;
    }

    public static y a(y yVar, in.swiggy.dls.componentkit.basecrouton.models.i iVar, androidx.compose.animation.core.b bVar, int i2) {
        Object obj = yVar.f33829a;
        if ((i2 & 2) != 0) {
            iVar = yVar.b;
        }
        if ((i2 & 4) != 0) {
            bVar = yVar.f33830c;
        }
        boolean z = (i2 & 8) != 0 ? yVar.f33831d : true;
        obj.getClass();
        iVar.getClass();
        bVar.getClass();
        return new y(obj, iVar, bVar, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Intrinsics.e(this.f33829a, yVar.f33829a) && Intrinsics.e(this.b, yVar.b) && Intrinsics.e(this.f33830c, yVar.f33830c) && this.f33831d == yVar.f33831d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f33831d) + ((this.f33830c.hashCode() + ((this.b.hashCode() + (this.f33829a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RenderedRow(key=" + this.f33829a + ", item=" + this.b + ", removal=" + this.f33830c + ", isRemoving=" + this.f33831d + ")";
    }

    public /* synthetic */ y(Object obj, in.swiggy.dls.componentkit.basecrouton.models.i iVar) {
        this(obj, iVar, androidx.compose.animation.core.c.a(1.0f), false);
    }
}
