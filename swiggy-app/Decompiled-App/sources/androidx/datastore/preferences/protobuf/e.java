package androidx.datastore.preferences.protobuf;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10407a = 0;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ByteString f10408c;

    public e(ByteString byteString) {
        this.f10408c = byteString;
        this.b = byteString.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10407a < this.b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte bF;
        int i2 = this.f10407a;
        if (i2 < this.b) {
            this.f10407a = i2 + 1;
            bF = this.f10408c.f(i2);
        } else {
            retrofit2.b.a();
            bF = 0;
        }
        return Byte.valueOf(bF);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
