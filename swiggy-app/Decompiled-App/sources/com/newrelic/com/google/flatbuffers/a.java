package com.newrelic.com.google.flatbuffers;

import java.util.function.Supplier;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.charset.CharsetEncoders;
import org.apache.commons.io.file.PathUtils;
import org.apache.commons.io.input.BrokenInputStream;
import org.apache.commons.io.input.BrokenReader;
import org.apache.commons.io.input.ReadAheadInputStream;
import org.apache.commons.io.output.BrokenOutputStream;
import org.apache.commons.io.output.BrokenWriter;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24931a;

    public /* synthetic */ a(int i2) {
        this.f24931a = i2;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f24931a) {
            case 0:
                return Utf8Old.lambda$static$0();
            case 1:
                return IOUtils.getScratchByteArrayWriteOnly();
            case 2:
                return IOUtils.byteArray();
            case 3:
                return IOUtils.charArray();
            case 4:
                return CharsetEncoders.lambda$toCharsetEncoder$0();
            case 5:
                return BrokenInputStream.lambda$new$0();
            case 6:
                return BrokenReader.lambda$new$0();
            case 7:
                return ReadAheadInputStream.lambda$static$0();
            case 8:
                return BrokenOutputStream.lambda$new$0();
            case 9:
                return BrokenWriter.lambda$new$0();
            default:
                return PathUtils.getTempDirectory();
        }
    }
}
