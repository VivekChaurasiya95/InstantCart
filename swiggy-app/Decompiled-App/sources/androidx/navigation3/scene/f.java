package androidx.navigation3.scene;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f11143a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f11144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f11145d;

    public f(ArrayList arrayList, ArrayList arrayList2, b bVar, ArrayList arrayList3) {
        this.f11143a = arrayList;
        this.b = arrayList2;
        this.f11144c = bVar;
        this.f11145d = arrayList3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        return this.f11143a.equals(fVar.f11143a) && this.b.equals(fVar.b) && Intrinsics.e(this.f11144c, fVar.f11144c) && this.f11145d.equals(fVar.f11145d);
    }

    public final int hashCode() {
        return (this.f11145d.hashCode() * 31) + (this.f11144c.hashCode() * 31) + (this.b.hashCode() * 31) + (this.f11143a.hashCode() * 31);
    }

    public final String toString() {
        return "SceneState(entries=" + this.f11143a + ", overlayScenes=" + this.b + ", currentScene=" + this.f11144c + ", previousScenes=" + this.f11145d + ')';
    }
}
