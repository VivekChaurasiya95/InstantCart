package com.bumptech.glide.integration.avif;

import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.e;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.c0;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.h;
import com.bumptech.glide.load.resource.bitmap.d;
import com.bumptech.glide.load.resource.bitmap.n;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.nio.ByteBuffer;
import org.aomedia.avif.android.AvifDecoder;

/* JADX INFO: loaded from: classes.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.bitmap_recycle.b f15084a;

    public a(com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        e.h(bVar, "Argument must not be null");
        this.f15084a = bVar;
    }

    @Override // com.bumptech.glide.load.h
    public final boolean a(Object obj, g gVar) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        if (!byteBuffer.isDirect()) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteBuffer.remaining());
            byteBufferAllocateDirect.put(byteBuffer);
            byteBufferAllocateDirect.flip();
            byteBuffer = byteBufferAllocateDirect;
        }
        return AvifDecoder.isAvifImage(byteBuffer);
    }

    @Override // com.bumptech.glide.load.h
    public final /* bridge */ /* synthetic */ c0 b(Object obj, int i2, int i3, g gVar) {
        return c((ByteBuffer) obj, gVar);
    }

    public final c0 c(ByteBuffer byteBuffer, g gVar) {
        Bitmap.Config config;
        if (!byteBuffer.isDirect()) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteBuffer.remaining());
            byteBufferAllocateDirect.put(byteBuffer);
            byteBufferAllocateDirect.flip();
            byteBuffer = byteBufferAllocateDirect;
        }
        AvifDecoder.Info info = new AvifDecoder.Info();
        if (!AvifDecoder.getInfo(byteBuffer, byteBuffer.remaining(), info)) {
            if (Log.isLoggable("AvifBitmapDecoder", 6)) {
                LogInstrumentation.e("AvifBitmapDecoder", "Requested to decode byte buffer which cannot be handled by AvifDecoder");
            }
            return null;
        }
        if (gVar.c(n.f15419f) == DecodeFormat.PREFER_RGB_565) {
            config = Bitmap.Config.RGB_565;
        } else {
            config = info.depth == 8 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGBA_F16;
        }
        int i2 = info.width;
        int i3 = info.height;
        com.bumptech.glide.load.engine.bitmap_recycle.b bVar = this.f15084a;
        Bitmap bitmapU = bVar.u(i2, i3, config);
        if (AvifDecoder.decode(byteBuffer, byteBuffer.remaining(), bitmapU)) {
            return d.e(bitmapU, bVar);
        }
        if (Log.isLoggable("AvifBitmapDecoder", 6)) {
            LogInstrumentation.e("AvifBitmapDecoder", "Failed to decode ByteBuffer as Avif.");
        }
        bVar.g(bitmapU);
        return null;
    }
}
