package androidx.navigation3.ui;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.f f11170a;
    public final Object b;

    public a(androidx.navigation3.scene.b bVar) {
        kotlin.jvm.internal.f fVarA = q.a(bVar.getClass());
        Object key = bVar.getKey();
        this.f11170a = fVarA;
        this.b = key;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f11170a, aVar.f11170a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f11170a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimatedSceneKey(clazz=");
        sb.append(this.f11170a);
        sb.append(", key=");
        return l.s(sb, this.b, ')');
    }
}
