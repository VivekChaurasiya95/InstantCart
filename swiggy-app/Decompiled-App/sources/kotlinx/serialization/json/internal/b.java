package kotlinx.serialization.json.internal;

import com.google.android.gms.common.api.internal.e0;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends com.google.android.gms.dynamite.f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f88645k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ o f88646l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f88647m;
    public final Object n;

    public b(o oVar, String str) {
        this.f88646l = oVar;
        this.f88647m = str;
        this.n = oVar.b.b;
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public void B(int i2) {
        switch (this.f88645k) {
            case 1:
                kotlin.r rVar = kotlin.s.b;
                M0(Long.toString(((long) i2) & 4294967295L, 10));
                break;
            default:
                super.B(i2);
                break;
        }
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public void G(String str) {
        switch (this.f88645k) {
            case 0:
                str.getClass();
                this.f88646l.b0(this.f88647m, new kotlinx.serialization.json.t(str, false, (SerialDescriptor) this.n));
                break;
            default:
                super.G(str);
                break;
        }
    }

    public void M0(String str) {
        str.getClass();
        this.f88646l.b0(this.f88647m, new kotlinx.serialization.json.t(str, false, null));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final e0 a() {
        switch (this.f88645k) {
            case 0:
                return this.f88646l.b.b;
            default:
                return (e0) this.n;
        }
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public void h(byte b) {
        switch (this.f88645k) {
            case 1:
                kotlin.n nVar = kotlin.o.b;
                M0(String.valueOf(b & 255));
                break;
            default:
                super.h(b);
                break;
        }
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public void n(long j2) {
        String str;
        switch (this.f88645k) {
            case 1:
                kotlin.u uVar = kotlin.v.b;
                if (j2 == 0) {
                    str = "0";
                } else if (j2 > 0) {
                    str = Long.toString(j2, 10);
                } else {
                    char[] cArr = new char[64];
                    long j3 = (j2 >>> 1) / 5;
                    int i2 = 63;
                    cArr[63] = Character.forDigit((int) (j2 - (j3 * 10)), 10);
                    while (j3 > 0) {
                        i2--;
                        cArr[i2] = Character.forDigit((int) (j3 % 10), 10);
                        j3 /= 10;
                    }
                    str = new String(cArr, i2, 64 - i2);
                }
                M0(str);
                break;
            default:
                super.n(j2);
                break;
        }
    }

    @Override // com.google.android.gms.dynamite.f, kotlinx.serialization.encoding.Encoder
    public void q(short s) {
        switch (this.f88645k) {
            case 1:
                kotlin.y yVar = kotlin.z.b;
                M0(String.valueOf(s & 65535));
                break;
            default:
                super.q(s);
                break;
        }
    }

    public b(o oVar, String str, SerialDescriptor serialDescriptor) {
        this.f88646l = oVar;
        this.f88647m = str;
        this.n = serialDescriptor;
    }
}
