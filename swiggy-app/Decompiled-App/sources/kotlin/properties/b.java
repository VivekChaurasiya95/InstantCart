package kotlin.properties;

import androidx.camera.camera2.internal.l;
import kotlin.reflect.k;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Comparable f87471a;

    public final void a(Object obj, k kVar, Object obj2) {
        kVar.getClass();
        this.f87471a = (Comparable) obj2;
    }

    @Override // kotlin.properties.d
    public final Object getValue(Object obj, k kVar) {
        kVar.getClass();
        Comparable comparable = this.f87471a;
        if (comparable != null) {
            return comparable;
        }
        throw new IllegalStateException("Property " + kVar.getName() + " should be initialized before get.");
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("NotNullProperty(");
        if (this.f87471a != null) {
            str = "value=" + this.f87471a;
        } else {
            str = "value not initialized yet";
        }
        return l.t(sb, str, ')');
    }
}
