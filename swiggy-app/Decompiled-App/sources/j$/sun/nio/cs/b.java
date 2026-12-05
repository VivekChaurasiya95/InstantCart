package j$.sun.nio.cs;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends CharsetEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f86955a;

    public b(c cVar) {
        super(cVar, 1.0f, 1.0f);
        e eVar = new e();
        eVar.f86958a = CoderResult.UNDERFLOW;
        this.f86955a = eVar;
    }

    public static int a(char[] cArr, int i2, byte[] bArr, int i3, int i4) {
        int i5 = 0;
        if (i4 <= 0) {
            return 0;
        }
        Objects.requireNonNull(cArr);
        Objects.requireNonNull(bArr);
        if (i2 < 0 || i2 >= cArr.length) {
            throw new ArrayIndexOutOfBoundsException(i2);
        }
        if (i3 < 0 || i3 >= bArr.length) {
            throw new ArrayIndexOutOfBoundsException(i3);
        }
        int i6 = (i2 + i4) - 1;
        if (i6 < 0 || i6 >= cArr.length) {
            throw new ArrayIndexOutOfBoundsException(i6);
        }
        int i7 = (i3 + i4) - 1;
        if (i7 < 0 || i7 >= bArr.length) {
            throw new ArrayIndexOutOfBoundsException(i7);
        }
        while (i5 < i4) {
            int i8 = i2 + 1;
            char c2 = cArr[i2];
            if (c2 > 255) {
                break;
            }
            bArr[i3] = (byte) c2;
            i5++;
            i2 = i8;
            i3++;
        }
        return i5;
    }

    @Override // java.nio.charset.CharsetEncoder
    public final boolean canEncode(char c2) {
        return c2 <= 255;
    }

    @Override // java.nio.charset.CharsetEncoder
    public final CoderResult encodeLoop(CharBuffer charBuffer, ByteBuffer byteBuffer) {
        int i2;
        Buffer bufferPosition;
        int i3 = 2;
        if (!charBuffer.hasArray() || !byteBuffer.hasArray()) {
            int iPosition = charBuffer.position();
            while (charBuffer.hasRemaining()) {
                try {
                    char c2 = charBuffer.get();
                    if (c2 > 255) {
                        int iA = this.f86955a.a(c2, charBuffer);
                        e eVar = this.f86955a;
                        if (iA < 0) {
                            CoderResult coderResult = eVar.f86958a;
                            return coderResult;
                        }
                        if (!eVar.b) {
                            i3 = 1;
                        }
                        CoderResult coderResultUnmappableForLength = CoderResult.unmappableForLength(i3);
                        return coderResultUnmappableForLength;
                    }
                    if (!byteBuffer.hasRemaining()) {
                        CoderResult coderResult2 = CoderResult.OVERFLOW;
                        return coderResult2;
                    }
                    byteBuffer.put((byte) c2);
                    iPosition++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            CoderResult coderResult3 = CoderResult.UNDERFLOW;
            return coderResult3;
        }
        char[] cArrArray = charBuffer.array();
        int iArrayOffset = charBuffer.arrayOffset();
        int iPosition2 = charBuffer.position() + iArrayOffset;
        int iLimit = charBuffer.limit() + iArrayOffset;
        if (iPosition2 > iLimit) {
            iPosition2 = iLimit;
        }
        byte[] bArrArray = byteBuffer.array();
        int iArrayOffset2 = byteBuffer.arrayOffset();
        int iPosition3 = byteBuffer.position() + iArrayOffset2;
        int iLimit2 = byteBuffer.limit() + iArrayOffset2;
        if (iPosition3 > iLimit2) {
            iPosition3 = iLimit2;
        }
        int i4 = iLimit2 - iPosition3;
        int i5 = iLimit - iPosition2;
        if (i4 >= i5) {
            i4 = i5;
        }
        try {
            int iA2 = a(cArrArray, iPosition2, bArrArray, iPosition3, i4);
            int i6 = iPosition2 + iA2;
            int i7 = iPosition3 + iA2;
            if (iA2 == i4) {
                if (i4 < i5) {
                    CoderResult coderResult4 = CoderResult.OVERFLOW;
                    i2 = i7 - iArrayOffset2;
                    return coderResult4;
                }
                CoderResult coderResult5 = CoderResult.UNDERFLOW;
                i2 = i7 - iArrayOffset2;
                return coderResult5;
            }
            int iB = this.f86955a.b(cArrArray[i6], cArrArray, i6, iLimit);
            e eVar2 = this.f86955a;
            if (iB < 0) {
                CoderResult coderResult6 = eVar2.f86958a;
                i2 = i7 - iArrayOffset2;
                return coderResult6;
            }
            if (!eVar2.b) {
                i3 = 1;
            }
            CoderResult coderResultUnmappableForLength2 = CoderResult.unmappableForLength(i3);
            i2 = i7 - iArrayOffset2;
            return coderResultUnmappableForLength2;
        } finally {
        }
    }

    @Override // java.nio.charset.CharsetEncoder
    public final boolean isLegalReplacement(byte[] bArr) {
        return true;
    }
}
