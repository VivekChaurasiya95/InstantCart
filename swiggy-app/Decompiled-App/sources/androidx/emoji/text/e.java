package androidx.emoji.text;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f10534d = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10535a;
    public final androidx.work.impl.model.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f10536c = 0;

    public e(androidx.work.impl.model.j jVar, int i2) {
        this.b = jVar;
        this.f10535a = i2;
    }

    public final int a(int i2) {
        androidx.text.emoji.flatbuffer.a aVarB = b();
        int iA = aVarB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = aVarB.b;
        int i3 = iA + aVarB.f12075a;
        return byteBuffer.getInt((i2 * 4) + byteBuffer.getInt(i3) + i3 + 4);
    }

    public final androidx.text.emoji.flatbuffer.a b() {
        ThreadLocal threadLocal = f10534d;
        androidx.text.emoji.flatbuffer.a aVar = (androidx.text.emoji.flatbuffer.a) threadLocal.get();
        if (aVar == null) {
            aVar = new androidx.text.emoji.flatbuffer.a();
            threadLocal.set(aVar);
        }
        androidx.text.emoji.flatbuffer.b bVar = (androidx.text.emoji.flatbuffer.b) this.b.f12629a;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i2 = iA + bVar.f12075a;
            int i3 = (this.f10535a * 4) + bVar.b.getInt(i2) + i2 + 4;
            int i4 = bVar.b.getInt(i3) + i3;
            ByteBuffer byteBuffer = bVar.b;
            aVar.f12075a = i4;
            aVar.b = byteBuffer;
        }
        return aVar;
    }

    public final String toString() {
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        androidx.text.emoji.flatbuffer.a aVarB = b();
        int iA = aVarB.a(4);
        sb.append(Integer.toHexString(iA != 0 ? aVarB.b.getInt(iA + aVarB.f12075a) : 0));
        sb.append(", codepoints:");
        androidx.text.emoji.flatbuffer.a aVarB2 = b();
        int iA2 = aVarB2.a(16);
        if (iA2 != 0) {
            int i3 = iA2 + aVarB2.f12075a;
            i2 = aVarB2.b.getInt(aVarB2.b.getInt(i3) + i3);
        } else {
            i2 = 0;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            sb.append(Integer.toHexString(a(i4)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
