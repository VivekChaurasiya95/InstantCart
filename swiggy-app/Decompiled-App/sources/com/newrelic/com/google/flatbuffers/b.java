package com.newrelic.com.google.flatbuffers;

import java.util.function.Supplier;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.input.ReadAheadInputStream;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b extends ThreadLocal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24932a;
    public final /* synthetic */ Supplier b;

    public /* synthetic */ b(Supplier supplier, int i2) {
        this.f24932a = i2;
        this.b = supplier;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        int i2 = this.f24932a;
        ((a) this.b).getClass();
        switch (i2) {
            case 0:
                return Utf8Old.lambda$static$0();
            case 1:
                return IOUtils.charArray();
            case 2:
                return IOUtils.byteArray();
            default:
                return ReadAheadInputStream.lambda$static$0();
        }
    }
}
