package com.bumptech.glide.load.resource.bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static final l b = new l(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f15412c = new l(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f15413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f15414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f15415f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.bumptech.glide.load.f f15416g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f15417h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15418a;

    static {
        l lVar = new l(1);
        f15413d = lVar;
        f15414e = new l(3);
        f15415f = lVar;
        f15416g = com.bumptech.glide.load.f.a(lVar, "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy");
        f15417h = true;
    }

    public /* synthetic */ l(int i2) {
        this.f15418a = i2;
    }

    public final DownsampleStrategy$SampleSizeRounding a(int i2, int i3, int i4, int i5) {
        switch (this.f15418a) {
            case 0:
                return b(i2, i3, i4, i5) == 1.0f ? DownsampleStrategy$SampleSizeRounding.QUALITY : b.a(i2, i3, i4, i5);
            case 1:
                return DownsampleStrategy$SampleSizeRounding.QUALITY;
            case 2:
                return f15417h ? DownsampleStrategy$SampleSizeRounding.QUALITY : DownsampleStrategy$SampleSizeRounding.MEMORY;
            default:
                return DownsampleStrategy$SampleSizeRounding.QUALITY;
        }
    }

    public final float b(int i2, int i3, int i4, int i5) {
        switch (this.f15418a) {
            case 0:
                return Math.min(1.0f, b.b(i2, i3, i4, i5));
            case 1:
                return Math.max(i4 / i2, i5 / i3);
            case 2:
                if (f15417h) {
                    return Math.min(i4 / i2, i5 / i3);
                }
                int iMax = Math.max(i3 / i5, i2 / i4);
                if (iMax == 0) {
                    return 1.0f;
                }
                return 1.0f / Integer.highestOneBit(iMax);
            default:
                return 1.0f;
        }
    }
}
