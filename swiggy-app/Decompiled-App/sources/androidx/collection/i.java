package androidx.collection;

import androidx.core.view.d2;
import java.util.Map;
import org.bouncycastle.crypto.ExtendedDigest;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2145a = 0;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2148e;

    public i(org.bouncycastle.asn1.k kVar) {
        if (kVar == null) {
            com.google.gson.internal.c.s("treeDigest == null");
            throw null;
        }
        this.f2148e = kVar;
        ExtendedDigest extendedDigestA = org.bouncycastle.pqc.crypto.xmss.c.a(kVar);
        String algorithmName = extendedDigestA.getAlgorithmName();
        int digestSize = algorithmName.equals("SHAKE128") ? 32 : algorithmName.equals("SHAKE256") ? 64 : extendedDigestA.getDigestSize();
        this.b = digestSize;
        int i2 = 16;
        this.f2146c = 16;
        double d2 = digestSize * 8;
        int i3 = 0;
        int i4 = 16;
        int i5 = 0;
        while (true) {
            i4 >>= 1;
            if (i4 == 0) {
                break;
            } else {
                i5++;
            }
        }
        int iCeil = (int) Math.ceil(d2 / ((double) i5));
        int i6 = 15 * iCeil;
        int i7 = 0;
        while (true) {
            i6 >>= 1;
            if (i6 == 0) {
                break;
            } else {
                i7++;
            }
        }
        while (true) {
            i2 >>= 1;
            if (i2 == 0) {
                break;
            } else {
                i3++;
            }
        }
        int iFloor = ((int) Math.floor(i7 / i3)) + 1 + iCeil;
        this.f2147d = iFloor;
        String algorithmName2 = extendedDigestA.getAlgorithmName();
        if (algorithmName2 == null) {
            Map map = org.bouncycastle.pqc.crypto.xmss.i.b;
            com.google.gson.internal.c.s("algorithmName == null");
            throw null;
        }
        if (((org.bouncycastle.pqc.crypto.xmss.i) org.bouncycastle.pqc.crypto.xmss.i.b.get(org.bouncycastle.pqc.crypto.xmss.i.a(digestSize, iFloor, algorithmName2))) != null) {
            return;
        }
        d2.q(extendedDigestA.getAlgorithmName(), "cannot find OID for digest algorithm: ");
        throw null;
    }

    public void a(androidx.room.coroutines.e eVar) {
        Object[] objArr = (Object[]) this.f2148e;
        int i2 = this.f2146c;
        objArr[i2] = eVar;
        int i3 = this.f2147d & (i2 + 1);
        this.f2146c = i3;
        int i4 = this.b;
        if (i3 == i4) {
            int length = objArr.length;
            int i5 = length - i4;
            int i6 = length << 1;
            if (i6 < 0) {
                kotlinx.io.a.s("Max array capacity exceeded");
                return;
            }
            Object[] objArr2 = new Object[i6];
            kotlin.collections.u.g(objArr, 0, objArr2, i4, length);
            kotlin.collections.u.g((Object[]) this.f2148e, i5, objArr2, 0, this.b);
            this.f2148e = objArr2;
            this.b = 0;
            this.f2146c = length;
            this.f2147d = i6 - 1;
        }
    }

    public androidx.compose.foundation.text.selection.s b(int i2) {
        return new androidx.compose.foundation.text.selection.s(androidx.camera.core.c.s((androidx.compose.ui.text.x0) this.f2148e, i2), i2, 1L);
    }

    public void c(StringBuilder sb) {
        sb.append((char[]) this.f2148e, 0, this.f2146c);
        char[] cArr = (char[]) this.f2148e;
        int i2 = this.f2147d;
        sb.append(cArr, i2, this.b - i2);
    }

    public int d() {
        return this.f2147d - this.f2146c;
    }

    public char e(int i2) {
        int i3 = this.f2146c;
        char[] cArr = (char[]) this.f2148e;
        return i2 < i3 ? cArr[i2] : cArr[(i2 - i3) + this.f2147d];
    }

    public int f() {
        return this.f2146c;
    }

    public int g() {
        return this.b;
    }

    public int h() {
        return this.b - d();
    }

    public void i(int i2, int i3, String str) {
        int length = str.length() - (i3 - i2);
        if (length > d()) {
            int iD = length - d();
            int i4 = this.b;
            do {
                i4 *= 2;
            } while (i4 - this.b < iD);
            char[] cArr = new char[i4];
            System.arraycopy((char[]) this.f2148e, 0, cArr, 0, this.f2146c);
            int i5 = this.b;
            int i6 = this.f2147d;
            int i7 = i5 - i6;
            int i8 = i4 - i7;
            System.arraycopy((char[]) this.f2148e, i6, cArr, i8, (i7 + i6) - i6);
            this.f2148e = cArr;
            this.b = i4;
            this.f2147d = i8;
        }
        int i9 = this.f2146c;
        if (i2 < i9 && i3 <= i9) {
            int i10 = i9 - i3;
            char[] cArr2 = (char[]) this.f2148e;
            System.arraycopy(cArr2, i3, cArr2, this.f2147d - i10, i10);
            this.f2146c = i2;
            this.f2147d -= i10;
        } else if (i2 >= i9 || i3 < i9) {
            int iD2 = d() + i2;
            int iD3 = d() + i3;
            int i11 = this.f2147d;
            int i12 = iD2 - i11;
            char[] cArr3 = (char[]) this.f2148e;
            System.arraycopy(cArr3, i11, cArr3, this.f2146c, i12);
            this.f2146c += i12;
            this.f2147d = iD3;
        } else {
            this.f2147d = d() + i3;
            this.f2146c = i2;
        }
        str.getChars(0, str.length(), (char[]) this.f2148e, this.f2146c);
        this.f2146c = str.length() + this.f2146c;
    }

    public String toString() {
        switch (this.f2145a) {
            case 1:
                StringBuilder sb = new StringBuilder("SelectionInfo(id=1, range=(");
                int i2 = this.b;
                sb.append(i2);
                sb.append('-');
                androidx.compose.ui.text.x0 x0Var = (androidx.compose.ui.text.x0) this.f2148e;
                sb.append(androidx.camera.core.c.s(x0Var, i2));
                sb.append(',');
                int i3 = this.f2146c;
                sb.append(i3);
                sb.append('-');
                sb.append(androidx.camera.core.c.s(x0Var, i3));
                sb.append("), prevOffset=");
                return defpackage.w.o(sb, this.f2147d, ')');
            case 2:
                return "";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ i() {
    }

    public i(char[] cArr, int i2, int i3) {
        this.b = cArr.length;
        this.f2148e = cArr;
        this.f2146c = i2;
        this.f2147d = i3;
    }

    public i(int i2, int i3, int i4, androidx.compose.ui.text.x0 x0Var) {
        this.b = i2;
        this.f2146c = i3;
        this.f2147d = i4;
        this.f2148e = x0Var;
    }
}
