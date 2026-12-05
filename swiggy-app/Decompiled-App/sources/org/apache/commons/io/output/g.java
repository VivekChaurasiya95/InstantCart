package org.apache.commons.io.output;

import java.io.IOException;
import org.apache.commons.io.function.IORunnable;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements IORunnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f89002a;
    public final /* synthetic */ UncheckedFilterWriter b;

    public /* synthetic */ g(UncheckedFilterWriter uncheckedFilterWriter, int i2) {
        this.f89002a = i2;
        this.b = uncheckedFilterWriter;
    }

    @Override // org.apache.commons.io.function.IORunnable
    public final void run() throws IOException {
        int i2 = this.f89002a;
        UncheckedFilterWriter uncheckedFilterWriter = this.b;
        switch (i2) {
            case 0:
                uncheckedFilterWriter.lambda$flush$4();
                break;
            default:
                uncheckedFilterWriter.lambda$close$3();
                break;
        }
    }
}
