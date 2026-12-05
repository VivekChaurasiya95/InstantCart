package org.apache.commons.io.input;

import java.io.IOException;
import org.apache.commons.io.function.IORunnable;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class j implements IORunnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88986a;
    public final /* synthetic */ UncheckedFilterInputStream b;

    public /* synthetic */ j(UncheckedFilterInputStream uncheckedFilterInputStream, int i2) {
        this.f88986a = i2;
        this.b = uncheckedFilterInputStream;
    }

    @Override // org.apache.commons.io.function.IORunnable
    public final void run() throws IOException {
        int i2 = this.f88986a;
        UncheckedFilterInputStream uncheckedFilterInputStream = this.b;
        switch (i2) {
            case 0:
                uncheckedFilterInputStream.lambda$reset$5();
                break;
            default:
                uncheckedFilterInputStream.lambda$close$1();
                break;
        }
    }
}
