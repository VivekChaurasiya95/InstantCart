package org.apache.commons.io.input;

import java.io.IOException;
import java.io.Writer;
import org.apache.commons.io.function.IOConsumer;
import org.apache.commons.io.output.ProxyOutputStream;
import org.apache.commons.io.output.ProxyWriter;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements IOConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88982a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i2) {
        this.f88982a = i2;
        this.b = obj;
    }

    @Override // org.apache.commons.io.function.IOConsumer
    public final void accept(Object obj) throws IOException {
        int i2 = this.f88982a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((ObservableInputStream.Observer) obj).error((IOException) obj2);
                break;
            case 1:
                ((ProxyInputStream) obj2).handleIOException((IOException) obj);
                break;
            case 2:
                ((UncheckedBufferedReader) obj2).lambda$mark$1(((Integer) obj).intValue());
                break;
            case 3:
                ((UncheckedFilterReader) obj2).lambda$mark$1(((Integer) obj).intValue());
                break;
            case 4:
                ((StringBuilder) obj2).append((String) obj);
                break;
            case 5:
                ((Writer) obj).write((String) obj2);
                break;
            case 6:
                ((Writer) obj).append((CharSequence) obj2);
                break;
            case 7:
                ((Writer) obj).write((char[]) obj2);
                break;
            case 8:
                ((ProxyOutputStream) obj2).handleIOException((IOException) obj);
                break;
            default:
                ((ProxyWriter) obj2).handleIOException((IOException) obj);
                break;
        }
    }
}
