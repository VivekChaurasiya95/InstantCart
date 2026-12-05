package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.function.IOConsumer;

/* JADX INFO: loaded from: classes8.dex */
public class ObservableInputStream extends ProxyInputStream {
    private final List<Observer> observers;

    public static abstract class Observer {
        public void closed() throws IOException {
        }

        public void data(int i2) throws IOException {
        }

        public void finished() throws IOException {
        }

        public void data(byte[] bArr, int i2, int i3) throws IOException {
        }

        public void error(IOException iOException) throws IOException {
            throw iOException;
        }
    }

    public ObservableInputStream(InputStream inputStream) {
        this(inputStream, new ArrayList());
    }

    private void forEachObserver(IOConsumer<Observer> iOConsumer) throws IOException {
        IOConsumer.forAll(iOConsumer, this.observers);
    }

    private void notify(byte[] bArr, int i2, int i3, IOException iOException) throws IOException {
        if (iOException != null) {
            noteError(iOException);
            throw iOException;
        }
        if (i3 == -1) {
            noteFinished();
        } else if (i3 > 0) {
            noteDataBytes(bArr, i2, i3);
        }
    }

    public void add(Observer observer) {
        this.observers.add(observer);
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            super.close();
            e = null;
        } catch (IOException e2) {
            e = e2;
        }
        if (e == null) {
            noteClosed();
        } else {
            noteError(e);
        }
    }

    public void consume() throws IOException {
        IOUtils.consume(this);
    }

    public List<Observer> getObservers() {
        return new ArrayList(this.observers);
    }

    public void noteClosed() throws IOException {
        forEachObserver(new org.apache.commons.io.k(5));
    }

    public void noteDataByte(int i2) throws IOException {
        forEachObserver(new d(i2, 0));
    }

    public void noteDataBytes(byte[] bArr, int i2, int i3) throws IOException {
        forEachObserver(new e(bArr, i2, i3, 0));
    }

    public void noteError(IOException iOException) throws IOException {
        forEachObserver(new f(iOException, 0));
    }

    public void noteFinished() throws IOException {
        forEachObserver(new org.apache.commons.io.k(4));
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i2;
        try {
            i2 = super.read();
            e = null;
        } catch (IOException e2) {
            e = e2;
            i2 = 0;
        }
        if (e != null) {
            noteError(e);
            throw e;
        }
        if (i2 == -1) {
            noteFinished();
        } else {
            noteDataByte(i2);
        }
        return i2;
    }

    public void remove(Observer observer) {
        this.observers.remove(observer);
    }

    public void removeAllObservers() {
        this.observers.clear();
    }

    private ObservableInputStream(InputStream inputStream, List<Observer> list) {
        super(inputStream);
        this.observers = list;
    }

    public ObservableInputStream(InputStream inputStream, Observer... observerArr) {
        this(inputStream, (List<Observer>) Arrays.asList(observerArr));
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        int i2;
        try {
            i2 = super.read(bArr);
            e = null;
        } catch (IOException e2) {
            e = e2;
            i2 = 0;
        }
        notify(bArr, 0, i2, e);
        return i2;
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        int i4;
        try {
            i4 = super.read(bArr, i2, i3);
            e = null;
        } catch (IOException e2) {
            e = e2;
            i4 = 0;
        }
        notify(bArr, i2, i4, e);
        return i4;
    }
}
