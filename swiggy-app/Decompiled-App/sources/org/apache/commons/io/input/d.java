package org.apache.commons.io.input;

import java.io.IOException;
import java.io.Writer;
import org.apache.commons.io.function.IOConsumer;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements IOConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88978a;
    public final /* synthetic */ int b;

    public /* synthetic */ d(int i2, int i3) {
        this.f88978a = i3;
        this.b = i2;
    }

    @Override // org.apache.commons.io.function.IOConsumer
    public final void accept(Object obj) throws IOException {
        int i2 = this.f88978a;
        int i3 = this.b;
        switch (i2) {
            case 0:
                ((ObservableInputStream.Observer) obj).data(i3);
                break;
            default:
                ((Writer) obj).write(i3);
                break;
        }
    }
}
