package org.apache.commons.io.output;

import androidx.camera.camera2.internal.l;
import java.io.IOException;
import java.io.Writer;
import java.lang.Appendable;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public class AppendableWriter<T extends Appendable> extends Writer {
    private final T appendable;

    public AppendableWriter(T t) {
        this.appendable = t;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c2) throws IOException {
        this.appendable.append(c2);
        return this;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
    }

    public T getAppendable() {
        return this.appendable;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i2, int i3) throws IOException {
        Objects.requireNonNull(cArr, "Character array is missing");
        if (i3 < 0 || i2 + i3 > cArr.length) {
            StringBuilder sb = new StringBuilder("Array Size=");
            l.B(cArr.length, i2, ", offset=", ", length=", sb);
            com.google.gson.internal.c.i(i3, sb);
        } else {
            for (int i4 = 0; i4 < i3; i4++) {
                this.appendable.append(cArr[i2 + i4]);
            }
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) throws IOException {
        this.appendable.append(charSequence);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i2, int i3) throws IOException {
        this.appendable.append(charSequence, i2, i3);
        return this;
    }

    @Override // java.io.Writer
    public void write(int i2) throws IOException {
        this.appendable.append((char) i2);
    }

    @Override // java.io.Writer
    public void write(String str, int i2, int i3) throws IOException {
        Objects.requireNonNull(str, "String is missing");
        this.appendable.append(str, i2, i3 + i2);
    }
}
