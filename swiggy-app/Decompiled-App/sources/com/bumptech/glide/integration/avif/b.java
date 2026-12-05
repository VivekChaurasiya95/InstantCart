package com.bumptech.glide.integration.avif;

import android.util.Log;
import com.bumptech.glide.e;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.engine.c0;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.h;
import com.bumptech.glide.load.resource.gif.f;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15085a = 0;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.bitmap_recycle.h f15086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f15087d;

    public b(ArrayList arrayList, a aVar, com.bumptech.glide.load.engine.bitmap_recycle.h hVar) {
        this.b = arrayList;
        this.f15087d = aVar;
        e.h(hVar, "Argument must not be null");
        this.f15086c = hVar;
    }

    @Override // com.bumptech.glide.load.h
    public final boolean a(Object obj, g gVar) throws IOException {
        int i2 = this.f15085a;
        com.bumptech.glide.load.engine.bitmap_recycle.h hVar = this.f15086c;
        ArrayList arrayList = this.b;
        switch (i2) {
            case 0:
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeC = m.C(arrayList, (InputStream) obj, hVar);
                return imageHeaderParser$ImageTypeC.equals(ImageHeaderParser$ImageType.AVIF) || imageHeaderParser$ImageTypeC.equals(ImageHeaderParser$ImageType.ANIMATED_AVIF);
            default:
                return !((Boolean) gVar.c(f.b)).booleanValue() && m.C(arrayList, (InputStream) obj, hVar) == ImageHeaderParser$ImageType.GIF;
        }
    }

    @Override // com.bumptech.glide.load.h
    public final c0 b(Object obj, int i2, int i3, g gVar) {
        byte[] byteArray;
        int i4 = this.f15085a;
        h hVar = this.f15087d;
        switch (i4) {
            case 0:
                return ((a) hVar).c(com.bumptech.glide.util.b.b((InputStream) obj), gVar);
            default:
                InputStream inputStream = (InputStream) obj;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
                try {
                    byte[] bArr = new byte[16384];
                    while (true) {
                        int i5 = inputStream.read(bArr);
                        if (i5 != -1) {
                            byteArrayOutputStream.write(bArr, 0, i5);
                        } else {
                            byteArrayOutputStream.flush();
                            byteArray = byteArrayOutputStream.toByteArray();
                        }
                        if (byteArray == null) {
                            return null;
                        }
                        return ((com.bumptech.glide.load.resource.gif.a) hVar).b(ByteBuffer.wrap(byteArray), i2, i3, gVar);
                    }
                } catch (IOException e2) {
                    if (Log.isLoggable("StreamGifDecoder", 5)) {
                        LogInstrumentation.w("StreamGifDecoder", "Error reading data from stream", e2);
                    }
                    byteArray = null;
                }
                break;
        }
    }

    public b(ArrayList arrayList, com.bumptech.glide.load.resource.gif.a aVar, com.bumptech.glide.load.engine.bitmap_recycle.h hVar) {
        this.b = arrayList;
        this.f15087d = aVar;
        this.f15086c = hVar;
    }
}
