package okio;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lokio/SegmentedByteString;", "Lokio/ByteString;", "Ljava/lang/Object;", "writeReplace", "()Ljava/lang/Object;", "okio"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SegmentedByteString extends ByteString {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient byte[][] f88814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int[] f88815f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentedByteString(byte[][] bArr, int[] iArr) {
        super(ByteString.f88811d.data);
        bArr.getClass();
        this.f88814e = bArr;
        this.f88815f = iArr;
    }

    private final Object writeReplace() {
        return w();
    }

    @Override // okio.ByteString
    public final String a() {
        return a.b(w().data);
    }

    @Override // okio.ByteString
    public final void c(int i2, byte[] bArr, int i3, int i4) {
        bArr.getClass();
        long j2 = i4;
        com.facebook.appevents.j.n(e(), i2, j2);
        com.facebook.appevents.j.n(bArr.length, i3, j2);
        int i5 = i4 + i2;
        int iU = kotlin.jvm.internal.m.U(this, i2);
        while (i2 < i5) {
            int[] iArr = this.f88815f;
            int i6 = iU == 0 ? 0 : iArr[iU - 1];
            int i7 = iArr[iU] - i6;
            byte[][] bArr2 = this.f88814e;
            int i8 = iArr[bArr2.length + iU];
            int iMin = Math.min(i5, i7 + i6) - i2;
            int i9 = (i2 - i6) + i8;
            kotlin.collections.u.f(bArr2[iU], i3, i9, i9 + iMin, bArr);
            i3 += iMin;
            i2 += iMin;
            iU++;
        }
    }

    @Override // okio.ByteString
    public final ByteString d(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.f88814e;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int[] iArr = this.f88815f;
            int i4 = iArr[length + i2];
            int i5 = iArr[i2];
            messageDigest.update(bArr[i2], i4, i5 - i3);
            i2++;
            i3 = i5;
        }
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return new ByteString(bArrDigest);
    }

    @Override // okio.ByteString
    public final int e() {
        return this.f88815f[this.f88814e.length - 1];
    }

    @Override // okio.ByteString
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.e() == e() && m(0, e(), byteString)) {
                return true;
            }
        }
        return false;
    }

    @Override // okio.ByteString
    public final String f() {
        return w().f();
    }

    @Override // okio.ByteString
    public final int g(int i2, byte[] bArr) {
        bArr.getClass();
        return w().g(i2, bArr);
    }

    @Override // okio.ByteString
    public final int hashCode() {
        int i2 = this.b;
        if (i2 != 0) {
            return i2;
        }
        byte[][] bArr = this.f88814e;
        int length = bArr.length;
        int i3 = 0;
        int i4 = 1;
        int i5 = 0;
        while (i3 < length) {
            int[] iArr = this.f88815f;
            int i6 = iArr[length + i3];
            int i7 = iArr[i3];
            byte[] bArr2 = bArr[i3];
            int i8 = (i7 - i5) + i6;
            while (i6 < i8) {
                i4 = (i4 * 31) + bArr2[i6];
                i6++;
            }
            i3++;
            i5 = i7;
        }
        this.b = i4;
        return i4;
    }

    @Override // okio.ByteString
    /* JADX INFO: renamed from: i */
    public final byte[] getData() {
        return t();
    }

    @Override // okio.ByteString
    public final byte j(int i2) {
        byte[][] bArr = this.f88814e;
        int length = bArr.length - 1;
        int[] iArr = this.f88815f;
        com.facebook.appevents.j.n(iArr[length], i2, 1L);
        int iU = kotlin.jvm.internal.m.U(this, i2);
        return bArr[iU][(i2 - (iU == 0 ? 0 : iArr[iU - 1])) + iArr[bArr.length + iU]];
    }

    @Override // okio.ByteString
    public final int k(int i2, byte[] bArr) {
        bArr.getClass();
        return w().k(i2, bArr);
    }

    @Override // okio.ByteString
    public final boolean m(int i2, int i3, ByteString byteString) {
        byteString.getClass();
        if (i2 >= 0 && i2 <= e() - i3) {
            int i4 = i3 + i2;
            int iU = kotlin.jvm.internal.m.U(this, i2);
            int i5 = 0;
            while (i2 < i4) {
                int[] iArr = this.f88815f;
                int i6 = iU == 0 ? 0 : iArr[iU - 1];
                int i7 = iArr[iU] - i6;
                byte[][] bArr = this.f88814e;
                int i8 = iArr[bArr.length + iU];
                int iMin = Math.min(i4, i7 + i6) - i2;
                if (byteString.n(i5, bArr[iU], (i2 - i6) + i8, iMin)) {
                    i5 += iMin;
                    i2 += iMin;
                    iU++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // okio.ByteString
    public final boolean n(int i2, byte[] bArr, int i3, int i4) {
        bArr.getClass();
        if (i2 < 0 || i2 > e() - i4 || i3 < 0 || i3 > bArr.length - i4) {
            return false;
        }
        int i5 = i4 + i2;
        int iU = kotlin.jvm.internal.m.U(this, i2);
        while (i2 < i5) {
            int[] iArr = this.f88815f;
            int i6 = iU == 0 ? 0 : iArr[iU - 1];
            int i7 = iArr[iU] - i6;
            byte[][] bArr2 = this.f88814e;
            int i8 = iArr[bArr2.length + iU];
            int iMin = Math.min(i5, i7 + i6) - i2;
            if (!com.facebook.appevents.j.k(bArr2[iU], (i2 - i6) + i8, i3, iMin, bArr)) {
                return false;
            }
            i3 += iMin;
            i2 += iMin;
            iU++;
        }
        return true;
    }

    @Override // okio.ByteString
    public final String o(Charset charset) {
        charset.getClass();
        return w().o(charset);
    }

    @Override // okio.ByteString
    public final ByteString p(int i2, int i3) {
        if (i2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.j(i2, "beginIndex=", " < 0"));
            return null;
        }
        if (i3 > e()) {
            StringBuilder sbR = defpackage.w.r(i3, "endIndex=", " > length(");
            sbR.append(e());
            sbR.append(')');
            throw new IllegalArgumentException(sbR.toString().toString());
        }
        int i4 = i3 - i2;
        if (i4 < 0) {
            kotlinx.io.a.q(defpackage.w.g(i3, i2, "endIndex=", " < beginIndex="));
            return null;
        }
        if (i2 == 0 && i3 == e()) {
            return this;
        }
        if (i2 == i3) {
            return ByteString.f88811d;
        }
        int iU = kotlin.jvm.internal.m.U(this, i2);
        int iU2 = kotlin.jvm.internal.m.U(this, i3 - 1);
        byte[][] bArr = this.f88814e;
        byte[][] bArr2 = (byte[][]) kotlin.collections.u.k(bArr, iU, iU2 + 1);
        int[] iArr = new int[bArr2.length * 2];
        int[] iArr2 = this.f88815f;
        if (iU <= iU2) {
            int i5 = iU;
            int i6 = 0;
            while (true) {
                iArr[i6] = Math.min(iArr2[i5] - i2, i4);
                int i7 = i6 + 1;
                iArr[i6 + bArr2.length] = iArr2[bArr.length + i5];
                if (i5 == iU2) {
                    break;
                }
                i5++;
                i6 = i7;
            }
        }
        int i8 = iU != 0 ? iArr2[iU - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i2 - i8) + iArr[length];
        return new SegmentedByteString(bArr2, iArr);
    }

    @Override // okio.ByteString
    public final ByteString r() {
        return w().r();
    }

    @Override // okio.ByteString
    public final byte[] t() {
        byte[] bArr = new byte[e()];
        byte[][] bArr2 = this.f88814e;
        int length = bArr2.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.f88815f;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = i6 - i3;
            kotlin.collections.u.f(bArr2[i2], i4, i5, i5 + i7, bArr);
            i4 += i7;
            i2++;
            i3 = i6;
        }
        return bArr;
    }

    @Override // okio.ByteString
    public final String toString() {
        return w().toString();
    }

    @Override // okio.ByteString
    public final void v(f fVar, int i2) {
        int iU = kotlin.jvm.internal.m.U(this, 0);
        int i3 = 0;
        while (i3 < i2) {
            int[] iArr = this.f88815f;
            int i4 = iU == 0 ? 0 : iArr[iU - 1];
            int i5 = iArr[iU] - i4;
            byte[][] bArr = this.f88814e;
            int i6 = iArr[bArr.length + iU];
            int iMin = Math.min(i2, i5 + i4) - i3;
            int i7 = (i3 - i4) + i6;
            l0 l0Var = new l0(bArr[iU], i7, i7 + iMin, true, false);
            l0 l0Var2 = fVar.f88827a;
            if (l0Var2 == null) {
                l0Var.f88895g = l0Var;
                l0Var.f88894f = l0Var;
                fVar.f88827a = l0Var;
            } else {
                l0 l0Var3 = l0Var2.f88895g;
                l0Var3.getClass();
                l0Var3.b(l0Var);
            }
            i3 += iMin;
            iU++;
        }
        fVar.b += (long) i2;
    }

    public final ByteString w() {
        return new ByteString(t());
    }
}
