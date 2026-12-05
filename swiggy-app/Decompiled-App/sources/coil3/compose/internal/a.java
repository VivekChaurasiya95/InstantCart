package coil3.compose.internal;

import coil3.o;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final coil3.request.f f13487a;
    public final coil3.compose.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f13488c;

    public a(o oVar, coil3.compose.b bVar, coil3.request.f fVar) {
        this.f13487a = fVar;
        this.b = bVar;
        this.f13488c = oVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        coil3.compose.b bVar = aVar.b;
        coil3.compose.b bVar2 = this.b;
        return Intrinsics.e(bVar2, bVar) && bVar2.a(this.f13487a, aVar.f13487a) && this.f13488c.equals(aVar.f13488c);
    }

    public final int hashCode() {
        coil3.compose.b bVar = this.b;
        return this.f13488c.hashCode() + ((bVar.b(this.f13487a) + (bVar.hashCode() * 31)) * 31);
    }
}
