package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.util.Objects;
import org.apache.commons.io.Charsets;
import org.apache.commons.io.build.AbstractStreamBuilder;
import org.apache.commons.io.charset.CharsetEncoders;

/* JADX INFO: loaded from: classes8.dex */
public class ReaderInputStream extends InputStream {
    private final CharsetEncoder charsetEncoder;
    private final CharBuffer encoderIn;
    private final ByteBuffer encoderOut;
    private boolean endOfInput;
    private CoderResult lastCoderResult;
    private final Reader reader;

    public static class Builder extends AbstractStreamBuilder<ReaderInputStream, Builder> {
        private CharsetEncoder charsetEncoder = ReaderInputStream.newEncoder(getCharset());

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ CharsetEncoder lambda$setCharsetEncoder$0() {
            return ReaderInputStream.newEncoder(getCharsetDefault());
        }

        @Override // org.apache.commons.io.function.IOSupplier
        public ReaderInputStream get() throws IOException {
            return new ReaderInputStream(checkOrigin().getReader(getCharset()), this.charsetEncoder, getBufferSize());
        }

        public CharsetEncoder getCharsetEncoder() {
            return this.charsetEncoder;
        }

        @Override // org.apache.commons.io.build.AbstractStreamBuilder
        public Builder setCharset(Charset charset) {
            super.setCharset(charset);
            this.charsetEncoder = ReaderInputStream.newEncoder(getCharset());
            return this;
        }

        public Builder setCharsetEncoder(CharsetEncoder charsetEncoder) {
            CharsetEncoder charsetEncoder2 = CharsetEncoders.toCharsetEncoder(charsetEncoder, new in.swiggy.android.tejas.dns.a(this, 3));
            this.charsetEncoder = charsetEncoder2;
            super.setCharset(charsetEncoder2.charset());
            return this;
        }
    }

    @Deprecated
    public ReaderInputStream(Reader reader, CharsetEncoder charsetEncoder, int i2) {
        this.reader = reader;
        CharsetEncoder charsetEncoder2 = CharsetEncoders.toCharsetEncoder(charsetEncoder);
        this.charsetEncoder = charsetEncoder2;
        CharBuffer charBufferAllocate = CharBuffer.allocate(checkMinBufferSize(charsetEncoder2, i2));
        this.encoderIn = charBufferAllocate;
        charBufferAllocate.flip();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(128);
        this.encoderOut = byteBufferAllocate;
        byteBufferAllocate.flip();
    }

    public static Builder builder() {
        return new Builder();
    }

    public static int checkMinBufferSize(CharsetEncoder charsetEncoder, int i2) {
        float fMinBufferSize = minBufferSize(charsetEncoder);
        if (i2 >= fMinBufferSize) {
            return i2;
        }
        kotlinx.io.a.m("Buffer size %,d must be at least %s for a CharsetEncoder %s.", new Object[]{Integer.valueOf(i2), Float.valueOf(fMinBufferSize), charsetEncoder.charset().displayName()});
        return 0;
    }

    private void fillBuffer() throws IOException {
        CoderResult coderResult;
        boolean z = this.endOfInput;
        if (z) {
            return;
        }
        if (!z && ((coderResult = this.lastCoderResult) == null || coderResult.isUnderflow())) {
            this.encoderIn.compact();
            int iPosition = this.encoderIn.position();
            int i2 = this.reader.read(this.encoderIn.array(), iPosition, this.encoderIn.remaining());
            if (i2 == -1) {
                this.endOfInput = true;
            } else {
                this.encoderIn.position(iPosition + i2);
            }
            this.encoderIn.flip();
        }
        this.encoderOut.compact();
        this.lastCoderResult = this.charsetEncoder.encode(this.encoderIn, this.encoderOut, this.endOfInput);
        if (this.endOfInput) {
            this.lastCoderResult = this.charsetEncoder.flush(this.encoderOut);
        }
        if (this.lastCoderResult.isError()) {
            this.lastCoderResult.throwException();
        }
        this.encoderOut.flip();
    }

    public static float minBufferSize(CharsetEncoder charsetEncoder) {
        return charsetEncoder.maxBytesPerChar() * 2.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static CharsetEncoder newEncoder(Charset charset) {
        CharsetEncoder charsetEncoderNewEncoder = Charsets.toCharset(charset).newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        return charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.reader.close();
    }

    public CharsetEncoder getCharsetEncoder() {
        return this.charsetEncoder;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        Objects.requireNonNull(bArr, "array");
        int i4 = 0;
        if (i3 < 0 || i2 < 0 || i2 + i3 > bArr.length) {
            StringBuilder sb = new StringBuilder("Array size=");
            androidx.camera.camera2.internal.l.B(bArr.length, i2, ", offset=", ", length=", sb);
            com.google.gson.internal.c.i(i3, sb);
            return 0;
        }
        if (i3 == 0) {
            return 0;
        }
        while (i3 > 0) {
            if (this.encoderOut.hasRemaining()) {
                int iMin = Math.min(this.encoderOut.remaining(), i3);
                this.encoderOut.get(bArr, i2, iMin);
                i2 += iMin;
                i3 -= iMin;
                i4 += iMin;
            } else {
                if (this.endOfInput) {
                    break;
                }
                fillBuffer();
            }
        }
        if (i4 == 0 && this.endOfInput) {
            return -1;
        }
        return i4;
    }

    @Deprecated
    public ReaderInputStream(Reader reader, Charset charset) {
        this(reader, charset, 8192);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    public ReaderInputStream(Reader reader, Charset charset, int i2) {
        CharsetEncoder charsetEncoderNewEncoder = Charsets.toCharset(charset).newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        this(reader, charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction), i2);
    }

    @Deprecated
    public ReaderInputStream(Reader reader, CharsetEncoder charsetEncoder) {
        this(reader, charsetEncoder, 8192);
    }

    @Deprecated
    public ReaderInputStream(Reader reader) {
        this(reader, Charset.defaultCharset());
    }

    @Deprecated
    public ReaderInputStream(Reader reader, String str) {
        this(reader, str, 8192);
    }

    @Deprecated
    public ReaderInputStream(Reader reader, String str, int i2) {
        this(reader, Charsets.toCharset(str), i2);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        while (!this.encoderOut.hasRemaining()) {
            fillBuffer();
            if (this.endOfInput && !this.encoderOut.hasRemaining()) {
                return -1;
            }
        }
        return this.encoderOut.get() & 255;
    }
}
