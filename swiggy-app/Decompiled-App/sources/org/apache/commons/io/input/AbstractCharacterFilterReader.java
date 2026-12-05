package org.apache.commons.io.input;

import java.io.FilterReader;
import java.io.IOException;
import java.io.Reader;
import java.util.function.IntPredicate;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractCharacterFilterReader extends FilterReader {
    protected static final IntPredicate SKIP_NONE = new a();
    private final IntPredicate skip;

    public AbstractCharacterFilterReader(Reader reader, IntPredicate intPredicate) {
        super(reader);
        this.skip = intPredicate == null ? SKIP_NONE : intPredicate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$static$0(int i2) {
        return false;
    }

    public boolean filter(int i2) {
        return this.skip.test(i2);
    }

    @Override // java.io.FilterReader, java.io.Reader
    public int read(char[] cArr, int i2, int i3) throws IOException {
        int i4 = super.read(cArr, i2, i3);
        if (i4 == -1) {
            return -1;
        }
        int i5 = i2 - 1;
        for (int i6 = i2; i6 < i2 + i4; i6++) {
            if (!filter(cArr[i6]) && (i5 = i5 + 1) < i6) {
                cArr[i5] = cArr[i6];
            }
        }
        return (i5 - i2) + 1;
    }

    public AbstractCharacterFilterReader(Reader reader) {
        this(reader, SKIP_NONE);
    }

    @Override // java.io.FilterReader, java.io.Reader
    public int read() throws IOException {
        int i2;
        do {
            i2 = ((FilterReader) this).in.read();
            if (i2 == -1) {
                break;
            }
        } while (filter(i2));
        return i2;
    }
}
