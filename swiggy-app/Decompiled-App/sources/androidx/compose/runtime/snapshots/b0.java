package androidx.compose.runtime.snapshots;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f6705a;
    public final Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map.Entry f6707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map.Entry f6708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6709f;

    public b0(s sVar, Iterator it, int i2) {
        this.f6709f = i2;
        this.f6705a = sVar;
        this.b = it;
        this.f6706c = sVar.d().f6761d;
        a();
    }

    public final void a() {
        this.f6707d = this.f6708e;
        Iterator it = this.b;
        this.f6708e = it.hasNext() ? (Map.Entry) it.next() : null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6708e != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f6709f) {
            case 0:
                a();
                if (this.f6707d != null) {
                    return new a0(this);
                }
                kotlinx.io.a.z();
                return null;
            case 1:
                Map.Entry entry = this.f6708e;
                if (entry != null) {
                    a();
                    return entry.getKey();
                }
                kotlinx.io.a.z();
                return null;
            default:
                Map.Entry entry2 = this.f6708e;
                if (entry2 != null) {
                    a();
                    return entry2.getValue();
                }
                kotlinx.io.a.z();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        s sVar = this.f6705a;
        if (sVar.d().f6761d != this.f6706c) {
            defpackage.e.h();
            return;
        }
        Map.Entry entry = this.f6707d;
        if (entry == null) {
            kotlinx.io.a.z();
            return;
        }
        sVar.remove(entry.getKey());
        this.f6707d = null;
        this.f6706c = sVar.d().f6761d;
    }
}
