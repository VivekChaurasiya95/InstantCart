package kotlin.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f87414a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f87415c;

    public n(o oVar) {
        this.f87415c = oVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() throws IOException {
        if (this.f87414a == null && !this.b) {
            String line = ((BufferedReader) this.f87415c.b).readLine();
            this.f87414a = line;
            if (line == null) {
                this.b = true;
            }
        }
        return this.f87414a != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            retrofit2.b.a();
            return null;
        }
        String str = this.f87414a;
        this.f87414a = null;
        str.getClass();
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
