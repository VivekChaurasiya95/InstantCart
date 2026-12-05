package androidx.emoji2.text;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f10601d = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10602a;
    public final androidx.appcompat.view.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f10603c = 0;

    public w(androidx.appcompat.view.f fVar, int i2) {
        this.b = fVar;
        this.f10602a = i2;
    }

    public final int a(int i2) {
        androidx.emoji2.text.flatbuffer.a aVarB = b();
        int iA = aVarB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = aVarB.b;
        int i3 = iA + aVarB.f10567a;
        return byteBuffer.getInt((i2 * 4) + byteBuffer.getInt(i3) + i3 + 4);
    }

    public final androidx.emoji2.text.flatbuffer.a b() {
        ThreadLocal threadLocal = f10601d;
        androidx.emoji2.text.flatbuffer.a aVar = (androidx.emoji2.text.flatbuffer.a) threadLocal.get();
        if (aVar == null) {
            aVar = new androidx.emoji2.text.flatbuffer.a();
            threadLocal.set(aVar);
        }
        androidx.emoji2.text.flatbuffer.b bVar = (androidx.emoji2.text.flatbuffer.b) this.b.b;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i2 = iA + bVar.f10567a;
            int i3 = (this.f10602a * 4) + bVar.b.getInt(i2) + i2 + 4;
            int i4 = bVar.b.getInt(i3) + i3;
            ByteBuffer byteBuffer = bVar.b;
            aVar.b = byteBuffer;
            if (byteBuffer != null) {
                aVar.f10567a = i4;
                int i5 = i4 - byteBuffer.getInt(i4);
                aVar.f10568c = i5;
                aVar.f10569d = aVar.b.getShort(i5);
                return aVar;
            }
            aVar.f10567a = 0;
            aVar.f10568c = 0;
            aVar.f10569d = 0;
        }
        return aVar;
    }

    public final String toString() {
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        androidx.emoji2.text.flatbuffer.a aVarB = b();
        int iA = aVarB.a(4);
        sb.append(Integer.toHexString(iA != 0 ? aVarB.b.getInt(iA + aVarB.f10567a) : 0));
        sb.append(", codepoints:");
        androidx.emoji2.text.flatbuffer.a aVarB2 = b();
        int iA2 = aVarB2.a(16);
        if (iA2 != 0) {
            int i3 = iA2 + aVarB2.f10567a;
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
