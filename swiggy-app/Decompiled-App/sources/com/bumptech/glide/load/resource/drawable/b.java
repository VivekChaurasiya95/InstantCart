package com.bumptech.glide.load.resource.drawable;

import android.graphics.ImageDecoder;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.engine.c0;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.h;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15451a;
    public final c b;

    public /* synthetic */ b(c cVar, int i2) {
        this.f15451a = i2;
        this.b = cVar;
    }

    @Override // com.bumptech.glide.load.h
    public final boolean a(Object obj, g gVar) throws IOException {
        int i2 = this.f15451a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeD = m.D(cVar.f15452a, (ByteBuffer) obj);
                if (imageHeaderParser$ImageTypeD != ImageHeaderParser$ImageType.ANIMATED_WEBP) {
                    return Build.VERSION.SDK_INT >= 31 && imageHeaderParser$ImageTypeD == ImageHeaderParser$ImageType.ANIMATED_AVIF;
                }
                return true;
            default:
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeC = m.C(cVar.f15452a, (InputStream) obj, cVar.b);
                if (imageHeaderParser$ImageTypeC != ImageHeaderParser$ImageType.ANIMATED_WEBP) {
                    return Build.VERSION.SDK_INT >= 31 && imageHeaderParser$ImageTypeC == ImageHeaderParser$ImageType.ANIMATED_AVIF;
                }
                return true;
        }
    }

    @Override // com.bumptech.glide.load.h
    public final c0 b(Object obj, int i2, int i3, g gVar) {
        switch (this.f15451a) {
            case 0:
                return c.a(ImageDecoder.createSource((ByteBuffer) obj), i2, i3, gVar);
            default:
                return c.a(ImageDecoder.createSource(com.bumptech.glide.util.b.b((InputStream) obj)), i2, i3, gVar);
        }
    }
}
