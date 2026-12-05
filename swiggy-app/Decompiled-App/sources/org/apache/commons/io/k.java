package org.apache.commons.io;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.Writer;
import org.apache.commons.io.function.IOConsumer;
import org.apache.commons.io.input.ObservableInputStream;
import org.apache.commons.io.output.ThresholdingOutputStream;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class k implements IOConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88991a;

    public /* synthetic */ k(int i2) {
        this.f88991a = i2;
    }

    @Override // org.apache.commons.io.function.IOConsumer
    public final void accept(Object obj) throws IOException {
        switch (this.f88991a) {
            case 0:
                FileUtils.forceDeleteOnExit((File) obj);
                break;
            case 1:
                FileUtils.forceDelete((File) obj);
                break;
            case 2:
                IOUtils.close((Closeable) obj);
                break;
            case 3:
                IOUtils.lambda$toByteArray$0((ThresholdingOutputStream) obj);
                break;
            case 4:
                ((ObservableInputStream.Observer) obj).finished();
                break;
            case 5:
                ((ObservableInputStream.Observer) obj).closed();
                break;
            case 6:
                ((Writer) obj).close();
                break;
            default:
                ((Writer) obj).flush();
                break;
        }
    }
}
