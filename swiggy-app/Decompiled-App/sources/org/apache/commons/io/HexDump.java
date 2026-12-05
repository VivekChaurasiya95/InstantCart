package org.apache.commons.io;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import defpackage.w;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Objects;
import org.apache.commons.io.output.CloseShieldOutputStream;

/* JADX INFO: loaded from: classes8.dex */
public class HexDump {

    @Deprecated
    public static final String EOL = System.lineSeparator();
    private static final char[] HEX_CODES = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final int[] SHIFTS = {28, 24, 20, 16, 12, 8, 4, 0};

    public static void dump(byte[] bArr, long j2, Appendable appendable, int i2, int i3) throws IOException, ArrayIndexOutOfBoundsException {
        int i4;
        Objects.requireNonNull(appendable, "appendable");
        if (i2 < 0 || i2 >= bArr.length) {
            StringBuilder sbR = w.r(i2, "illegal index: ", " into array of length ");
            sbR.append(bArr.length);
            throw new ArrayIndexOutOfBoundsException(sbR.toString());
        }
        long j3 = j2 + ((long) i2);
        StringBuilder sb = new StringBuilder(74);
        if (i3 < 0 || (i4 = i2 + i3) > bArr.length) {
            kotlinx.io.a.u("Range [%s, %<s + %s) out of bounds for length %s", new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(bArr.length)});
            return;
        }
        while (i2 < i4) {
            int i5 = i4 - i2;
            if (i5 > 16) {
                i5 = 16;
            }
            dump(sb, j3).append(SafeJsonPrimitive.NULL_CHAR);
            for (int i6 = 0; i6 < 16; i6++) {
                if (i6 < i5) {
                    dump(sb, bArr[i6 + i2]);
                } else {
                    sb.append("  ");
                }
                sb.append(SafeJsonPrimitive.NULL_CHAR);
            }
            for (int i7 = 0; i7 < i5; i7++) {
                byte b = bArr[i7 + i2];
                if (b < 32 || b >= 127) {
                    sb.append(FilenameUtils.EXTENSION_SEPARATOR);
                } else {
                    sb.append((char) b);
                }
            }
            sb.append(System.lineSeparator());
            appendable.append(sb);
            sb.setLength(0);
            j3 += (long) i5;
            i2 += 16;
        }
    }

    public static void dump(byte[] bArr, Appendable appendable) throws IOException {
        dump(bArr, 0L, appendable, 0, bArr.length);
    }

    public static void dump(byte[] bArr, long j2, OutputStream outputStream, int i2) throws IOException, ArrayIndexOutOfBoundsException {
        Objects.requireNonNull(outputStream, "stream");
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(CloseShieldOutputStream.wrap(outputStream), Charset.defaultCharset());
        try {
            dump(bArr, j2, outputStreamWriter, i2, bArr.length - i2);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    private static StringBuilder dump(StringBuilder sb, byte b) {
        for (int i2 = 0; i2 < 2; i2++) {
            sb.append(HEX_CODES[(b >> SHIFTS[i2 + 6]) & 15]);
        }
        return sb;
    }

    private static StringBuilder dump(StringBuilder sb, long j2) {
        for (int i2 = 0; i2 < 8; i2++) {
            sb.append(HEX_CODES[((int) (j2 >> SHIFTS[i2])) & 15]);
        }
        return sb;
    }
}
