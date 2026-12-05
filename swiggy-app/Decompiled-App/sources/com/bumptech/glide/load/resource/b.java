package com.bumptech.glide.load.resource;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.resource.bitmap.l;
import com.bumptech.glide.load.resource.bitmap.n;
import com.bumptech.glide.load.resource.bitmap.t;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements ImageDecoder$OnHeaderDecodedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f15389a = t.a();
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DecodeFormat f15391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f15392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f15393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final PreferredColorSpace f15394g;

    public b(int i2, int i3, g gVar) {
        this.b = i2;
        this.f15390c = i3;
        this.f15391d = (DecodeFormat) gVar.c(n.f15419f);
        this.f15392e = (l) gVar.c(l.f15416g);
        f fVar = n.f15422i;
        this.f15393f = gVar.c(fVar) != null && ((Boolean) gVar.c(fVar)).booleanValue();
        this.f15394g = (PreferredColorSpace) gVar.c(n.f15420g);
    }

    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        t tVar = this.f15389a;
        int width = this.b;
        int height = this.f15390c;
        if (tVar.b(width, height, this.f15393f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f15391d == DecodeFormat.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new a());
        Size size = imageInfo.getSize();
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fB = this.f15392e.b(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fB);
        int iRound2 = Math.round(size.getHeight() * fB);
        if (Log.isLoggable("ImageDecoder", 2)) {
            LogInstrumentation.v("ImageDecoder", "Resizing from [" + size.getWidth() + ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR + size.getHeight() + "] to [" + iRound + ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR + iRound2 + "] scaleFactor: " + fB);
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        PreferredColorSpace preferredColorSpace = this.f15394g;
        if (preferredColorSpace != null) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 28) {
                imageDecoder.setTargetColorSpace(ColorSpace.get((preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
            } else if (i2 >= 26) {
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }
}
