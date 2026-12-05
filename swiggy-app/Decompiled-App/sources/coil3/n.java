package coil3;

import android.content.Context;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13691a;
    public final coil3.request.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f13692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f13693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f13694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f13695f;

    public n(Context context, coil3.request.d dVar, Lazy lazy, Lazy lazy2, Lazy lazy3, d dVar2) {
        this.f13691a = context;
        this.b = dVar;
        this.f13692c = lazy;
        this.f13693d = lazy2;
        this.f13694e = lazy3;
        this.f13695f = dVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            return Intrinsics.e(this.f13691a, nVar.f13691a) && this.b.equals(nVar.b) && Intrinsics.e(this.f13692c, nVar.f13692c) && Intrinsics.e(this.f13693d, nVar.f13693d) && Intrinsics.e(this.f13694e, nVar.f13694e) && this.f13695f == nVar.f13695f;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f13695f.hashCode() + ((g.f13606a.hashCode() + ((this.f13694e.hashCode() + ((this.f13693d.hashCode() + ((this.f13692c.hashCode() + ((this.b.hashCode() + (this.f13691a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
    }

    public final String toString() {
        return "Options(application=" + this.f13691a + ", defaults=" + this.b + ", mainCoroutineContextLazy=" + this.f13692c + ", memoryCacheLazy=" + this.f13693d + ", diskCacheLazy=" + this.f13694e + ", eventListenerFactory=" + g.f13606a + ", componentRegistry=" + this.f13695f + ", logger=null)";
    }
}
