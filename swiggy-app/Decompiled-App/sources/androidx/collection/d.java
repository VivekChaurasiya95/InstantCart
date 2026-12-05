package androidx.collection;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Iterator, Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2111a;
    public int b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f2113d;

    public d(g gVar) {
        this.f2113d = gVar;
        this.f2111a = gVar.f2218c - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f2112c) {
            defpackage.e.f("This container does not support retaining Map.Entry objects");
            return false;
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i2 = this.b;
            g gVar = this.f2113d;
            if (Intrinsics.e(key, gVar.f(i2)) && Intrinsics.e(entry.getValue(), gVar.k(this.b))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f2112c) {
            return this.f2113d.f(this.b);
        }
        defpackage.e.f("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f2112c) {
            return this.f2113d.k(this.b);
        }
        defpackage.e.f("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.f2111a;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f2112c) {
            defpackage.e.f("This container does not support retaining Map.Entry objects");
            return 0;
        }
        int i2 = this.b;
        g gVar = this.f2113d;
        Object objF = gVar.f(i2);
        Object objK = gVar.k(this.b);
        return (objF == null ? 0 : objF.hashCode()) ^ (objK != null ? objK.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            retrofit2.b.a();
            return null;
        }
        this.b++;
        this.f2112c = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f2112c) {
            kotlinx.io.a.z();
            return;
        }
        this.f2113d.i(this.b);
        this.b--;
        this.f2111a--;
        this.f2112c = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f2112c) {
            return this.f2113d.j(this.b, obj);
        }
        defpackage.e.f("This container does not support retaining Map.Entry objects");
        return null;
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
