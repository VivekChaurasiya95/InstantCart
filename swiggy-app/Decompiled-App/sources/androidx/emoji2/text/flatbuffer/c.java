package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10567a;
    public ByteBuffer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10569d;

    public c() {
        if (com.moengage.core.internal.utils.a.b == null) {
            com.moengage.core.internal.utils.a.b = new com.moengage.core.internal.utils.a(12);
        }
    }

    public final int a(int i2) {
        if (i2 < this.f10569d) {
            return this.b.getShort(this.f10568c + i2);
        }
        return 0;
    }
}
