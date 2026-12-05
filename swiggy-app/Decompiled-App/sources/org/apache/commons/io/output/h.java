package org.apache.commons.io.output;

import java.io.IOException;
import org.apache.commons.io.function.IOConsumer;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h implements IOConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f89003a;
    public final /* synthetic */ UncheckedFilterWriter b;

    public /* synthetic */ h(UncheckedFilterWriter uncheckedFilterWriter, int i2) {
        this.f89003a = i2;
        this.b = uncheckedFilterWriter;
    }

    @Override // org.apache.commons.io.function.IOConsumer
    public final void accept(Object obj) throws IOException {
        int i2 = this.f89003a;
        UncheckedFilterWriter uncheckedFilterWriter = this.b;
        switch (i2) {
            case 0:
                uncheckedFilterWriter.lambda$write$5((char[]) obj);
                break;
            case 1:
                uncheckedFilterWriter.lambda$write$8((String) obj);
                break;
            default:
                uncheckedFilterWriter.lambda$write$7(((Integer) obj).intValue());
                break;
        }
    }
}
