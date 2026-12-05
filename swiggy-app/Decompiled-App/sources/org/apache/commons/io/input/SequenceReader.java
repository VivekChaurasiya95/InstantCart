package org.apache.commons.io.input;

import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import org.apache.commons.io.function.Uncheck;

/* JADX INFO: loaded from: classes8.dex */
public class SequenceReader extends Reader {
    private Reader reader;
    private final Iterator<? extends Reader> readers;

    public SequenceReader(Iterable<? extends Reader> iterable) {
        Objects.requireNonNull(iterable, "readers");
        this.readers = iterable.iterator();
        this.reader = (Reader) Uncheck.get(new in.swiggy.android.widget_item_dinersone_restaurant_kit.c(this, 26));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Reader nextReader() throws IOException {
        Reader reader = this.reader;
        if (reader != null) {
            reader.close();
        }
        if (this.readers.hasNext()) {
            this.reader = this.readers.next();
        } else {
            this.reader = null;
        }
        return this.reader;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        while (nextReader() != null) {
        }
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i2, int i3) throws IOException {
        Objects.requireNonNull(cArr, "cbuf");
        int i4 = 0;
        if (i3 < 0 || i2 < 0 || i2 + i3 > cArr.length) {
            StringBuilder sb = new StringBuilder("Array Size=");
            androidx.camera.camera2.internal.l.B(cArr.length, i2, ", offset=", ", length=", sb);
            com.google.gson.internal.c.i(i3, sb);
            return 0;
        }
        while (true) {
            Reader reader = this.reader;
            if (reader == null) {
                break;
            }
            int i5 = reader.read(cArr, i2, i3);
            if (i5 == -1) {
                nextReader();
            } else {
                i4 += i5;
                i2 += i5;
                i3 -= i5;
                if (i3 <= 0) {
                    break;
                }
            }
        }
        if (i4 > 0) {
            return i4;
        }
        return -1;
    }

    public SequenceReader(Reader... readerArr) {
        this(Arrays.asList(readerArr));
    }

    @Override // java.io.Reader
    public int read() throws IOException {
        int i2 = -1;
        while (true) {
            Reader reader = this.reader;
            if (reader == null) {
                return i2;
            }
            i2 = reader.read();
            if (i2 != -1) {
                return i2;
            }
            nextReader();
        }
    }
}
