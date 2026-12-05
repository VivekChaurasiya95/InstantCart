package org.apache.commons.io.input;

import java.io.IOException;
import org.apache.commons.io.function.IORunnable;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h implements IORunnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88984a;
    public final /* synthetic */ UncheckedBufferedReader b;

    public /* synthetic */ h(UncheckedBufferedReader uncheckedBufferedReader, int i2) {
        this.f88984a = i2;
        this.b = uncheckedBufferedReader;
    }

    @Override // org.apache.commons.io.function.IORunnable
    public final void run() throws IOException {
        int i2 = this.f88984a;
        UncheckedBufferedReader uncheckedBufferedReader = this.b;
        switch (i2) {
            case 0:
                uncheckedBufferedReader.lambda$reset$8();
                break;
            default:
                uncheckedBufferedReader.lambda$close$0();
                break;
        }
    }
}
