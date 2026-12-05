package in.swiggy.android.compose.screen.host;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class ph implements androidx.navigation3.scene.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.navigation3.runtime.g f35400a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f35401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f35402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f35403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.runtime.internal.f f35404f;

    public ph(androidx.navigation3.runtime.g gVar, List list, List list2) {
        list.getClass();
        this.f35400a = gVar;
        this.b = list;
        this.f35401c = list2;
        this.f35402d = gVar.b;
        this.f35403e = CollectionsKt.k0(gVar, list);
        this.f35404f = new androidx.compose.runtime.internal.f(new oh(this, 0), true, -803281888);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ph)) {
            return false;
        }
        ph phVar = (ph) obj;
        return this.f35400a.equals(phVar.f35400a) && Intrinsics.e(this.b, phVar.b) && this.f35401c.equals(phVar.f35401c);
    }

    @Override // androidx.navigation3.scene.b
    public final androidx.compose.runtime.internal.f getContent() {
        return this.f35404f;
    }

    @Override // androidx.navigation3.scene.b
    public final Object getKey() {
        return this.f35402d;
    }

    public final int hashCode() {
        return this.f35401c.hashCode() + androidx.camera.camera2.internal.l.d(this.f35400a.hashCode() * 31, 31, this.b);
    }

    @Override // androidx.navigation3.scene.b
    public final List i() {
        return this.f35401c;
    }

    @Override // androidx.navigation3.scene.b
    public final List j() {
        return this.f35403e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchScene(searchEntry=");
        sb.append(this.f35400a);
        sb.append(", backdropEntries=");
        sb.append(this.b);
        sb.append(", previousEntries=");
        return androidx.appcompat.widget.a1.m(sb, this.f35401c, ")");
    }
}
