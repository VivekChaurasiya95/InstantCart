package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f87523a;
    public int b = -2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f87524c;

    public k(l lVar) {
        this.f87524c = lVar;
    }

    public final void a() {
        Object objInvoke;
        int i2 = this.b;
        l lVar = this.f87524c;
        if (i2 == -2) {
            objInvoke = lVar.f87525a.invoke();
        } else {
            Function1 function1 = lVar.b;
            Object obj = this.f87523a;
            obj.getClass();
            objInvoke = function1.invoke(obj);
        }
        this.f87523a = objInvoke;
        this.b = objInvoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b < 0) {
            a();
        }
        return this.b == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b < 0) {
            a();
        }
        if (this.b == 0) {
            retrofit2.b.a();
            return null;
        }
        Object obj = this.f87523a;
        obj.getClass();
        this.b = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
