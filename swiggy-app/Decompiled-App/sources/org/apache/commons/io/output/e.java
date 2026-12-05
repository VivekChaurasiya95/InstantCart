package org.apache.commons.io.output;

import java.io.IOException;
import org.apache.commons.io.function.IORunnable;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements IORunnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f89000a;
    public final /* synthetic */ UncheckedFilterOutputStream b;

    public /* synthetic */ e(UncheckedFilterOutputStream uncheckedFilterOutputStream, int i2) {
        this.f89000a = i2;
        this.b = uncheckedFilterOutputStream;
    }

    @Override // org.apache.commons.io.function.IORunnable
    public final void run() throws IOException {
        int i2 = this.f89000a;
        UncheckedFilterOutputStream uncheckedFilterOutputStream = this.b;
        switch (i2) {
            case 0:
                uncheckedFilterOutputStream.lambda$flush$1();
                break;
            default:
                uncheckedFilterOutputStream.lambda$close$0();
                break;
        }
    }
}
