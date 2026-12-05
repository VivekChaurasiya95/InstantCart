package org.chromium.net;

import android.os.ParcelFileDescriptor;
import in.swiggy.android.nux.databinding.a0;
import java.io.File;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public final class UploadDataProviders {
    private UploadDataProviders() {
    }

    public static UploadDataProvider create(byte[] bArr, int i2, int i3) {
        return new b(ByteBuffer.wrap(bArr, i2, i3).slice());
    }

    public static UploadDataProvider create(ParcelFileDescriptor parcelFileDescriptor) {
        return new d(new in.swiggy.dls.do_component_kit.offerwidget.v3.d(parcelFileDescriptor, 7));
    }

    public static UploadDataProvider create(ByteBuffer byteBuffer) {
        return new b(byteBuffer.slice());
    }

    public static UploadDataProvider create(File file) {
        return new d(new a0(file, 22));
    }

    public static UploadDataProvider create(byte[] bArr) {
        return create(bArr, 0, bArr.length);
    }
}
