package kotlinx.serialization.json.internal;

import com.bumptech.glide.load.engine.g0;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f88653c;

    public g(t tVar, boolean z) {
        super(tVar);
        this.f88653c = z;
    }

    @Override // com.bumptech.glide.load.engine.g0
    public final void d(byte b) {
        if (this.f88653c) {
            kotlin.n nVar = kotlin.o.b;
            j(String.valueOf(b & 255));
        } else {
            kotlin.n nVar2 = kotlin.o.b;
            h(String.valueOf(b & 255));
        }
    }

    @Override // com.bumptech.glide.load.engine.g0
    public final void f(int i2) {
        if (this.f88653c) {
            kotlin.r rVar = kotlin.s.b;
            j(Long.toString(((long) i2) & 4294967295L, 10));
        } else {
            kotlin.r rVar2 = kotlin.s.b;
            h(Long.toString(((long) i2) & 4294967295L, 10));
        }
    }

    @Override // com.bumptech.glide.load.engine.g0
    public final void g(long j2) {
        int i2 = 63;
        String str = "0";
        if (this.f88653c) {
            kotlin.u uVar = kotlin.v.b;
            if (j2 != 0) {
                if (j2 > 0) {
                    str = Long.toString(j2, 10);
                } else {
                    char[] cArr = new char[64];
                    long j3 = (j2 >>> 1) / 5;
                    cArr[63] = Character.forDigit((int) (j2 - (j3 * 10)), 10);
                    while (j3 > 0) {
                        i2--;
                        cArr[i2] = Character.forDigit((int) (j3 % 10), 10);
                        j3 /= 10;
                    }
                    str = new String(cArr, i2, 64 - i2);
                }
            }
            j(str);
            return;
        }
        kotlin.u uVar2 = kotlin.v.b;
        if (j2 != 0) {
            if (j2 > 0) {
                str = Long.toString(j2, 10);
            } else {
                char[] cArr2 = new char[64];
                long j4 = (j2 >>> 1) / 5;
                cArr2[63] = Character.forDigit((int) (j2 - (j4 * 10)), 10);
                while (j4 > 0) {
                    i2--;
                    cArr2[i2] = Character.forDigit((int) (j4 % 10), 10);
                    j4 /= 10;
                }
                str = new String(cArr2, i2, 64 - i2);
            }
        }
        h(str);
    }

    @Override // com.bumptech.glide.load.engine.g0
    public final void i(short s) {
        if (this.f88653c) {
            kotlin.y yVar = kotlin.z.b;
            j(String.valueOf(s & 65535));
        } else {
            kotlin.y yVar2 = kotlin.z.b;
            h(String.valueOf(s & 65535));
        }
    }
}
