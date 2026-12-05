package com.bumptech.glide.load;

import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface c {
    int a(InputStream inputStream, com.bumptech.glide.load.engine.bitmap_recycle.h hVar);

    ImageHeaderParser$ImageType b(ByteBuffer byteBuffer);

    int c(ByteBuffer byteBuffer, com.bumptech.glide.load.engine.bitmap_recycle.h hVar);

    ImageHeaderParser$ImageType d(InputStream inputStream);
}
