package androidx.exifinterface.media;

import android.util.Log;
import androidx.camera.camera2.internal.l;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10626a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f10628d;

    public c(long j2, byte[] bArr, int i2, int i3) {
        this.f10626a = i2;
        this.b = i3;
        this.f10627c = j2;
        this.f10628d = bArr;
    }

    public static c a(String str) {
        if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
            return new c(1, new byte[]{(byte) (str.charAt(0) - '0')}, 1);
        }
        byte[] bytes = str.getBytes(g.d0);
        return new c(1, bytes, bytes.length);
    }

    public static c b(String str) {
        byte[] bytes = str.concat("\u0000").getBytes(g.d0);
        return new c(2, bytes, bytes.length);
    }

    public static c c(long j2, ByteOrder byteOrder) {
        return d(new long[]{j2}, byteOrder);
    }

    public static c d(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[g.U[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (long j2 : jArr) {
            byteBufferWrap.putInt((int) j2);
        }
        return new c(4, byteBufferWrap.array(), jArr.length);
    }

    public static c e(e[] eVarArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[g.U[5] * eVarArr.length]);
        byteBufferWrap.order(byteOrder);
        for (e eVar : eVarArr) {
            byteBufferWrap.putInt((int) eVar.f10632a);
            byteBufferWrap.putInt((int) eVar.b);
        }
        return new c(5, byteBufferWrap.array(), eVarArr.length);
    }

    public static c f(int i2, ByteOrder byteOrder) {
        return g(new int[]{i2}, byteOrder);
    }

    public static c g(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[g.U[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i2 : iArr) {
            byteBufferWrap.putShort((short) i2);
        }
        return new c(3, byteBufferWrap.array(), iArr.length);
    }

    public final double h(ByteOrder byteOrder) {
        Object objK = k(byteOrder);
        if (objK == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (objK instanceof String) {
            return Double.parseDouble((String) objK);
        }
        if (objK instanceof long[]) {
            long[] jArr = (long[]) objK;
            if (jArr.length == 1) {
                return jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objK instanceof int[]) {
            int[] iArr = (int[]) objK;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objK instanceof double[]) {
            double[] dArr = (double[]) objK;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objK instanceof e[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        e[] eVarArr = (e[]) objK;
        if (eVarArr.length == 1) {
            return eVarArr[0].a();
        }
        throw new NumberFormatException("There are more than one component");
    }

    public final int i(ByteOrder byteOrder) throws Throwable {
        Object objK = k(byteOrder);
        if (objK == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (objK instanceof String) {
            return Integer.parseInt((String) objK);
        }
        if (objK instanceof long[]) {
            long[] jArr = (long[]) objK;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objK instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) objK;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    public final String j(ByteOrder byteOrder) throws Throwable {
        Object objK = k(byteOrder);
        if (objK == null) {
            return null;
        }
        if (objK instanceof String) {
            return (String) objK;
        }
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        if (objK instanceof long[]) {
            long[] jArr = (long[]) objK;
            while (i2 < jArr.length) {
                sb.append(jArr[i2]);
                i2++;
                if (i2 != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objK instanceof int[]) {
            int[] iArr = (int[]) objK;
            while (i2 < iArr.length) {
                sb.append(iArr[i2]);
                i2++;
                if (i2 != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objK instanceof double[]) {
            double[] dArr = (double[]) objK;
            while (i2 < dArr.length) {
                sb.append(dArr[i2]);
                i2++;
                if (i2 != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (!(objK instanceof e[])) {
            return null;
        }
        e[] eVarArr = (e[]) objK;
        while (i2 < eVarArr.length) {
            sb.append(eVarArr[i2].f10632a);
            sb.append(IOUtils.DIR_SEPARATOR_UNIX);
            sb.append(eVarArr[i2].b);
            i2++;
            if (i2 != eVarArr.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0138 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0037: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:56), block:B:18:0x0036 */
    /* JADX WARN: Type inference failed for: r1v10, types: [int[]] */
    /* JADX WARN: Type inference failed for: r1v11, types: [int[]] */
    /* JADX WARN: Type inference failed for: r1v12, types: [androidx.exifinterface.media.e[]] */
    /* JADX WARN: Type inference failed for: r1v13, types: [double[]] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r1v15, types: [double[]] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int[]] */
    /* JADX WARN: Type inference failed for: r1v8, types: [long[]] */
    /* JADX WARN: Type inference failed for: r1v9, types: [androidx.exifinterface.media.e[]] */
    public final Serializable k(ByteOrder byteOrder) throws Throwable {
        Throwable th;
        b bVar;
        InputStream inputStream;
        byte b;
        ?? str;
        byte[] bArr = this.f10628d;
        InputStream inputStream2 = null;
        try {
            try {
                bVar = new b(bArr);
                try {
                    bVar.f10623c = byteOrder;
                    int i2 = this.f10626a;
                    int length = 0;
                    int i3 = this.b;
                    switch (i2) {
                        case 1:
                        case 6:
                            if (bArr.length != 1 || (b = bArr[0]) < 0 || b > 1) {
                                String str2 = new String(bArr, g.d0);
                                try {
                                    bVar.close();
                                    return str2;
                                } catch (IOException e2) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                    return str2;
                                }
                            }
                            str = new String(new char[]{(char) (b + 48)});
                            break;
                            break;
                        case 2:
                        case 7:
                            if (i3 >= g.V.length) {
                                int i4 = 0;
                                while (true) {
                                    byte[] bArr2 = g.V;
                                    if (i4 >= bArr2.length) {
                                        length = bArr2.length;
                                    } else if (bArr[i4] == bArr2[i4]) {
                                        i4++;
                                    }
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            while (length < i3) {
                                byte b2 = bArr[length];
                                if (b2 == 0) {
                                    str = sb.toString();
                                } else {
                                    if (b2 >= 32) {
                                        sb.append((char) b2);
                                    } else {
                                        sb.append('?');
                                    }
                                    length++;
                                }
                                break;
                            }
                            str = sb.toString();
                            break;
                        case 3:
                            str = new int[i3];
                            while (length < i3) {
                                str[length] = bVar.readUnsignedShort();
                                length++;
                            }
                            break;
                        case 4:
                            str = new long[i3];
                            while (length < i3) {
                                str[length] = ((long) bVar.readInt()) & 4294967295L;
                                length++;
                            }
                            break;
                        case 5:
                            str = new e[i3];
                            while (length < i3) {
                                str[length] = new e(0, ((long) bVar.readInt()) & 4294967295L, ((long) bVar.readInt()) & 4294967295L);
                                length++;
                            }
                            break;
                        case 8:
                            str = new int[i3];
                            while (length < i3) {
                                str[length] = bVar.readShort();
                                length++;
                            }
                            break;
                        case 9:
                            str = new int[i3];
                            while (length < i3) {
                                str[length] = bVar.readInt();
                                length++;
                            }
                            break;
                        case 10:
                            str = new e[i3];
                            while (length < i3) {
                                str[length] = new e(0, bVar.readInt(), bVar.readInt());
                                length++;
                            }
                            break;
                        case 11:
                            str = new double[i3];
                            while (length < i3) {
                                str[length] = bVar.readFloat();
                                length++;
                            }
                            break;
                        case 12:
                            str = new double[i3];
                            while (length < i3) {
                                str[length] = bVar.readDouble();
                                length++;
                            }
                            break;
                        default:
                            try {
                                bVar.close();
                                return null;
                            } catch (IOException e3) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                                return null;
                            }
                    }
                    try {
                        bVar.close();
                        return str;
                    } catch (IOException e4) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                        return str;
                    }
                } catch (IOException e5) {
                    e = e5;
                    Log.w("ExifInterface", "IOException occurred during reading a value", e);
                    if (bVar != null) {
                        try {
                            bVar.close();
                        } catch (IOException e6) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    throw th;
                }
                try {
                    inputStream2.close();
                    throw th;
                } catch (IOException e7) {
                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e7);
                    throw th;
                }
            }
        } catch (IOException e8) {
            e = e8;
            bVar = null;
        } catch (Throwable th3) {
            th = th3;
            if (inputStream2 != null) {
                throw th;
            }
            inputStream2.close();
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(g.T[this.f10626a]);
        sb.append(", data length:");
        return l.r(sb, this.f10628d.length, ")");
    }

    public c(int i2, byte[] bArr, int i3) {
        this(-1L, bArr, i2, i3);
    }
}
