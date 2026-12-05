package org.apache.commons.io.output;

import java.io.IOException;
import org.apache.commons.io.function.IOConsumer;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements IOConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88998a;
    public final /* synthetic */ UncheckedFilterOutputStream b;

    public /* synthetic */ c(UncheckedFilterOutputStream uncheckedFilterOutputStream, int i2) {
        this.f88998a = i2;
        this.b = uncheckedFilterOutputStream;
    }

    @Override // org.apache.commons.io.function.IOConsumer
    public final void accept(Object obj) throws IOException {
        int i2 = this.f88998a;
        UncheckedFilterOutputStream uncheckedFilterOutputStream = this.b;
        switch (i2) {
            case 0:
                uncheckedFilterOutputStream.lambda$write$4(((Integer) obj).intValue());
                break;
            default:
                uncheckedFilterOutputStream.lambda$write$2((byte[]) obj);
                break;
        }
    }
}
