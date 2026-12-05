package j$.sun.nio.cs;

import java.nio.CharBuffer;
import java.nio.charset.CoderResult;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CoderResult f86958a;
    public boolean b;

    public final int a(char c2, CharBuffer charBuffer) {
        if (!Character.isHighSurrogate(c2)) {
            if (Character.isLowSurrogate(c2)) {
                this.f86958a = CoderResult.malformedForLength(1);
                return -1;
            }
            this.b = false;
            this.f86958a = null;
            return c2;
        }
        if (!charBuffer.hasRemaining()) {
            this.f86958a = CoderResult.UNDERFLOW;
            return -1;
        }
        char c3 = charBuffer.get();
        if (!Character.isLowSurrogate(c3)) {
            this.f86958a = CoderResult.malformedForLength(1);
            return -1;
        }
        int codePoint = Character.toCodePoint(c2, c3);
        this.b = true;
        this.f86958a = null;
        return codePoint;
    }

    public final int b(char c2, char[] cArr, int i2, int i3) {
        if (!Character.isHighSurrogate(c2)) {
            if (Character.isLowSurrogate(c2)) {
                this.f86958a = CoderResult.malformedForLength(1);
                return -1;
            }
            this.b = false;
            this.f86958a = null;
            return c2;
        }
        if (i3 - i2 < 2) {
            this.f86958a = CoderResult.UNDERFLOW;
            return -1;
        }
        char c3 = cArr[i2 + 1];
        if (!Character.isLowSurrogate(c3)) {
            this.f86958a = CoderResult.malformedForLength(1);
            return -1;
        }
        int codePoint = Character.toCodePoint(c2, c3);
        this.b = true;
        this.f86958a = null;
        return codePoint;
    }
}
