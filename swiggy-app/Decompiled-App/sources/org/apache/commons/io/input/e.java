package org.apache.commons.io.input;

import java.io.IOException;
import java.io.Writer;
import org.apache.commons.io.function.IOConsumer;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements IOConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88979a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f88980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f88981d;

    public /* synthetic */ e(Object obj, int i2, int i3, int i4) {
        this.f88979a = i4;
        this.f88981d = obj;
        this.b = i2;
        this.f88980c = i3;
    }

    @Override // org.apache.commons.io.function.IOConsumer
    public final void accept(Object obj) throws IOException {
        switch (this.f88979a) {
            case 0:
                ((ObservableInputStream.Observer) obj).data((byte[]) this.f88981d, this.b, this.f88980c);
                break;
            case 1:
                ((Writer) obj).append((CharSequence) this.f88981d, this.b, this.f88980c);
                break;
            case 2:
                ((Writer) obj).write((char[]) this.f88981d, this.b, this.f88980c);
                break;
            default:
                ((Writer) obj).write((String) this.f88981d, this.b, this.f88980c);
                break;
        }
    }
}
