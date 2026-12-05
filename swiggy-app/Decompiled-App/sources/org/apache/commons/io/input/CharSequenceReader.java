package org.apache.commons.io.input;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import java.io.Reader;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public class CharSequenceReader extends Reader implements Serializable {
    private static final long serialVersionUID = 3724187752191401220L;
    private final CharSequence charSequence;
    private final Integer end;
    private int idx;
    private int mark;
    private final int start;

    public CharSequenceReader(String str, int i2, int i3) {
        if (i2 < 0) {
            com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i2, "Start index is less than zero: "));
            throw null;
        }
        if (i3 < i2) {
            com.google.gson.internal.c.t(w.g(i2, i3, "End index is less than start ", ComposeSessionReplayConstants.Formats.COLON_SPACE));
            throw null;
        }
        this.charSequence = str == null ? "" : str;
        this.start = i2;
        this.end = Integer.valueOf(i3);
        this.idx = i2;
        this.mark = i2;
    }

    private int end() {
        int length = this.charSequence.length();
        Integer num = this.end;
        return Math.min(length, num == null ? Integer.MAX_VALUE : num.intValue());
    }

    private int start() {
        return Math.min(this.charSequence.length(), this.start);
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        int i2 = this.start;
        this.idx = i2;
        this.mark = i2;
    }

    @Override // java.io.Reader
    public void mark(int i2) {
        this.mark = this.idx;
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i2, int i3) {
        if (this.idx >= end()) {
            return -1;
        }
        Objects.requireNonNull(cArr, "array");
        if (i3 < 0 || i2 < 0 || i2 + i3 > cArr.length) {
            StringBuilder sb = new StringBuilder("Array Size=");
            androidx.camera.camera2.internal.l.B(cArr.length, i2, ", offset=", ", length=", sb);
            com.google.gson.internal.c.i(i3, sb);
            return 0;
        }
        CharSequence charSequence = this.charSequence;
        if (charSequence instanceof String) {
            int iMin = Math.min(i3, end() - this.idx);
            String str = (String) this.charSequence;
            int i4 = this.idx;
            str.getChars(i4, i4 + iMin, cArr, i2);
            this.idx += iMin;
            return iMin;
        }
        if (charSequence instanceof StringBuilder) {
            int iMin2 = Math.min(i3, end() - this.idx);
            StringBuilder sb2 = (StringBuilder) this.charSequence;
            int i5 = this.idx;
            sb2.getChars(i5, i5 + iMin2, cArr, i2);
            this.idx += iMin2;
            return iMin2;
        }
        if (charSequence instanceof StringBuffer) {
            int iMin3 = Math.min(i3, end() - this.idx);
            StringBuffer stringBuffer = (StringBuffer) this.charSequence;
            int i6 = this.idx;
            stringBuffer.getChars(i6, i6 + iMin3, cArr, i2);
            this.idx += iMin3;
            return iMin3;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < i3; i8++) {
            int i9 = read();
            if (i9 == -1) {
                break;
            }
            cArr[i2 + i8] = (char) i9;
            i7++;
        }
        return i7;
    }

    @Override // java.io.Reader
    public boolean ready() {
        return this.idx < end();
    }

    @Override // java.io.Reader
    public void reset() {
        this.idx = this.mark;
    }

    @Override // java.io.Reader
    public long skip(long j2) {
        if (j2 < 0) {
            com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.k(j2, "Number of characters to skip is less than zero: "));
            return 0L;
        }
        if (this.idx >= end()) {
            return 0L;
        }
        int iMin = (int) Math.min(end(), ((long) this.idx) + j2);
        int i2 = iMin - this.idx;
        this.idx = iMin;
        return i2;
    }

    public String toString() {
        return this.charSequence.subSequence(start(), end()).toString();
    }

    public CharSequenceReader(CharSequence charSequence, int i2) {
        this(charSequence, i2, Integer.MAX_VALUE);
    }

    public CharSequenceReader(CharSequence charSequence) {
        this(charSequence, 0);
    }

    @Override // java.io.Reader
    public int read() {
        if (this.idx >= end()) {
            return -1;
        }
        CharSequence charSequence = this.charSequence;
        int i2 = this.idx;
        this.idx = i2 + 1;
        return charSequence.charAt(i2);
    }
}
