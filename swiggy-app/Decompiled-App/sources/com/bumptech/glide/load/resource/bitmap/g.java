package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import com.bumptech.glide.load.engine.c0;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements com.bumptech.glide.load.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15410a;
    public final Object b;

    public g(int i2) {
        this.f15410a = i2;
        switch (i2) {
            case 1:
                this.b = new g(2);
                break;
            case 2:
                this.b = new in.swiggy.android.commonsui.ui.fragment.e(false);
                break;
            default:
                this.b = new g(2);
                break;
        }
    }

    @Override // com.bumptech.glide.load.h
    public final /* bridge */ /* synthetic */ boolean a(Object obj, com.bumptech.glide.load.g gVar) {
        switch (this.f15410a) {
            case 0:
                break;
            case 1:
                break;
            default:
                coil.request.f.d(obj);
                break;
        }
        return true;
    }

    @Override // com.bumptech.glide.load.h
    public final c0 b(Object obj, int i2, int i3, com.bumptech.glide.load.g gVar) {
        int i4 = this.f15410a;
        Object obj2 = this.b;
        switch (i4) {
            case 0:
                return ((g) obj2).c(ImageDecoder.createSource((ByteBuffer) obj), i2, i3, gVar);
            case 1:
                return ((g) obj2).c(ImageDecoder.createSource(com.bumptech.glide.util.b.b((InputStream) obj)), i2, i3, gVar);
            default:
                return c(coil.request.f.d(obj), i2, i3, gVar);
        }
    }

    public d c(ImageDecoder.Source source, int i2, int i3, com.bumptech.glide.load.g gVar) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new com.bumptech.glide.load.resource.b(i2, i3, gVar));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            LogInstrumentation.v("BitmapImageDecoder", "Decoded [" + bitmapDecodeBitmap.getWidth() + ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR + bitmapDecodeBitmap.getHeight() + "] for [" + i2 + ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR + i3 + "]");
        }
        return new d(bitmapDecodeBitmap, (in.swiggy.android.commonsui.ui.fragment.e) this.b);
    }
}
