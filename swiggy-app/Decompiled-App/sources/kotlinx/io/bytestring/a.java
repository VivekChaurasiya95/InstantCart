package kotlinx.io.bytestring;

import defpackage.w;
import java.util.Arrays;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import kotlin.o;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements Comparable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f88433c = new a(new byte[0]);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final char[] f88434d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f88435a;
    public int b;

    static {
        char[] charArray = "0123456789abcdef".toCharArray();
        charArray.getClass();
        f88434d = charArray;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(byte[] bArr, int i2, int i3) {
        this(u.j(i2, bArr, i3));
        bArr.getClass();
    }

    public final byte a(int i2) {
        byte[] bArr = this.f88435a;
        if (i2 >= 0 && i2 < bArr.length) {
            return bArr[i2];
        }
        kotlinx.io.a.i(w.o(w.r(i2, "index (", ") is out of byte string bounds: [0.."), bArr.length, ')'));
        return (byte) 0;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        a aVar = (a) obj;
        aVar.getClass();
        byte[] bArr = aVar.f88435a;
        if (aVar == this) {
            return 0;
        }
        byte[] bArr2 = this.f88435a;
        int iMin = Math.min(bArr2.length, bArr.length);
        for (int i2 = 0; i2 < iMin; i2++) {
            byte b = bArr2[i2];
            n nVar = o.b;
            int iF = Intrinsics.f(b & 255, bArr[i2] & 255);
            if (iF != 0) {
                return iF;
            }
        }
        return Intrinsics.f(bArr2.length, bArr.length);
    }

    public final boolean equals(Object obj) {
        int i2;
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        byte[] bArr = aVar.f88435a;
        int length = bArr.length;
        byte[] bArr2 = this.f88435a;
        if (length != bArr2.length) {
            return false;
        }
        int i3 = aVar.b;
        if (i3 == 0 || (i2 = this.b) == 0 || i3 == i2) {
            return Arrays.equals(bArr2, bArr);
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.b;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Arrays.hashCode(this.f88435a);
        this.b = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        byte[] bArr = this.f88435a;
        if (bArr.length == 0) {
            return "ByteString(size=0)";
        }
        String strValueOf = String.valueOf(bArr.length);
        StringBuilder sb = new StringBuilder((bArr.length * 2) + strValueOf.length() + 22);
        sb.append("ByteString(size=");
        sb.append(strValueOf);
        sb.append(" hex=");
        for (byte b : bArr) {
            char[] cArr = f88434d;
            sb.append(cArr[(b >>> 4) & 15]);
            sb.append(cArr[b & 15]);
        }
        sb.append(')');
        return sb.toString();
    }

    public /* synthetic */ a(byte[] bArr, int i2) {
        this(bArr, 0, bArr.length);
    }

    public a(byte[] bArr) {
        this.f88435a = bArr;
    }
}
