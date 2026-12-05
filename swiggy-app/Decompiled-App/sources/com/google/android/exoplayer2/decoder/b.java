package com.google.android.exoplayer2.decoder;

import android.media.MediaCodec;
import com.google.android.exoplayer2.util.x;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f17135a;
    public byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f17137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f17138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17141h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MediaCodec.CryptoInfo f17142i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.menu.item.compose.factory.a f17143j;

    public b() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f17142i = cryptoInfo;
        this.f17143j = x.f19759a >= 24 ? new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(cryptoInfo) : null;
    }
}
