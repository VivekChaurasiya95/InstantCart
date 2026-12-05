package org.apache.commons.io.input;

import java.io.IOException;
import org.apache.commons.io.function.IORunnable;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l implements IORunnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88988a;
    public final /* synthetic */ UncheckedFilterReader b;

    public /* synthetic */ l(UncheckedFilterReader uncheckedFilterReader, int i2) {
        this.f88988a = i2;
        this.b = uncheckedFilterReader;
    }

    @Override // org.apache.commons.io.function.IORunnable
    public final void run() throws IOException {
        int i2 = this.f88988a;
        UncheckedFilterReader uncheckedFilterReader = this.b;
        switch (i2) {
            case 0:
                uncheckedFilterReader.lambda$close$0();
                break;
            default:
                uncheckedFilterReader.lambda$reset$7();
                break;
        }
    }
}
