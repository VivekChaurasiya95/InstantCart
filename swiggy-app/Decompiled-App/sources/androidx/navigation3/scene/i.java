package androidx.navigation3.scene;

import androidx.compose.animation.core.g0;
import java.util.List;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f11147a;
    public final androidx.navigation3.runtime.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f11148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f11149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.runtime.internal.f f11150e = new androidx.compose.runtime.internal.f(new g0(this, 14), true, -322904035);

    public i(Object obj, androidx.navigation3.runtime.g gVar, List list) {
        this.f11147a = obj;
        this.b = gVar;
        this.f11148c = list;
        this.f11149d = z.c(gVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (Intrinsics.e(this.f11147a, iVar.f11147a) && Intrinsics.e(this.b, iVar.b) && Intrinsics.e(this.f11148c, iVar.f11148c) && Intrinsics.e(this.f11149d, iVar.f11149d)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.navigation3.scene.b
    public final androidx.compose.runtime.internal.f getContent() {
        return this.f11150e;
    }

    @Override // androidx.navigation3.scene.b
    public final Object getKey() {
        return this.f11147a;
    }

    public final int hashCode() {
        return (this.f11149d.hashCode() * 31) + (this.f11148c.hashCode() * 31) + (this.b.hashCode() * 31) + (this.f11147a.hashCode() * 31);
    }

    @Override // androidx.navigation3.scene.b
    public final List i() {
        return this.f11148c;
    }

    @Override // androidx.navigation3.scene.b
    public final List j() {
        return this.f11149d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SinglePaneScene(key=");
        sb.append(this.f11147a);
        sb.append(", entry=");
        sb.append(this.b);
        sb.append(", previousEntries=");
        sb.append(this.f11148c);
        sb.append(", entries=");
        return androidx.activity.a.p(sb, this.f11149d, ')');
    }
}
