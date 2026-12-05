package okio;

import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 extends kotlin.collections.f implements RandomAccess {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f88817c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteString[] f88818a;
    public final int[] b;

    public c0(ByteString[] byteStringArr, int[] iArr) {
        this.f88818a = byteStringArr;
        this.b = iArr;
    }

    @Override // kotlin.collections.a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ByteString) {
            return super.contains((ByteString) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        return this.f88818a[i2];
    }

    @Override // kotlin.collections.a
    public final int getSize() {
        return this.f88818a.length;
    }

    @Override // kotlin.collections.f, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ByteString) {
            return super.indexOf((ByteString) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.f, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ByteString) {
            return super.lastIndexOf((ByteString) obj);
        }
        return -1;
    }
}
