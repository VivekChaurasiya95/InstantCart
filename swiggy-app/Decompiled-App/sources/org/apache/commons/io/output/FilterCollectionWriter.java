package org.apache.commons.io.output;

import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;
import org.apache.commons.io.IOExceptionList;
import org.apache.commons.io.function.IOConsumer;
import org.apache.commons.io.k;

/* JADX INFO: loaded from: classes8.dex */
public class FilterCollectionWriter extends Writer {
    protected final Collection<Writer> EMPTY_WRITERS;
    protected final Collection<Writer> writers;

    public FilterCollectionWriter(Writer... writerArr) {
        List list = Collections.EMPTY_LIST;
        this.EMPTY_WRITERS = list;
        this.writers = writerArr != null ? Arrays.asList(writerArr) : list;
    }

    private FilterCollectionWriter forAllWriters(IOConsumer<Writer> iOConsumer) throws IOExceptionList {
        IOConsumer.forAll(iOConsumer, writers());
        return this;
    }

    private Stream<Writer> writers() {
        return this.writers.stream().filter(new com.newrelic.agent.android.aei.d(6));
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) throws IOException {
        return forAllWriters(new org.apache.commons.io.input.f(charSequence, 6));
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        forAllWriters(new k(6));
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        forAllWriters(new k(7));
    }

    @Override // java.io.Writer
    public void write(char[] cArr) throws IOException {
        forAllWriters(new org.apache.commons.io.input.f(cArr, 7));
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i2, int i3) throws IOException {
        forAllWriters(new org.apache.commons.io.input.e(cArr, i2, i3, 2));
    }

    @Override // java.io.Writer
    public void write(int i2) throws IOException {
        forAllWriters(new org.apache.commons.io.input.d(i2, 1));
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        forAllWriters(new org.apache.commons.io.input.f(str, 5));
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(final char c2) throws IOException {
        return forAllWriters(new IOConsumer() { // from class: org.apache.commons.io.output.a
            @Override // org.apache.commons.io.function.IOConsumer
            public final void accept(Object obj) throws IOException {
                ((Writer) obj).append(c2);
            }
        });
    }

    @Override // java.io.Writer
    public void write(String str, int i2, int i3) throws IOException {
        forAllWriters(new org.apache.commons.io.input.e(str, i2, i3, 3));
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i2, int i3) throws IOException {
        return forAllWriters(new org.apache.commons.io.input.e(charSequence, i2, i3, 1));
    }

    public FilterCollectionWriter(Collection<Writer> collection) {
        List list = Collections.EMPTY_LIST;
        this.EMPTY_WRITERS = list;
        this.writers = collection == null ? list : collection;
    }
}
