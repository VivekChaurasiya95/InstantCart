package in.swiggy.kmm.asseturlbuilder.v2.transformer.config;

import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.ImageFormat;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DeviceQuality f84716a;
    public final com.google.firebase.crashlytics.internal.concurrency.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f84717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f84718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f84719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f84720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f84721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ImageFormat f84722h = ImageFormat.AVIF;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BucketingStrategy f84723i = BucketingStrategy.DP_BASED;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f84724j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f84725k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f84726l = new LinkedHashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinkedHashMap f84727m = new LinkedHashMap();

    public a(DeviceQuality deviceQuality, com.google.firebase.crashlytics.internal.concurrency.b bVar, int i2, int i3, int i4, boolean z) {
        this.f84716a = deviceQuality;
        this.b = bVar;
        this.f84717c = i2;
        this.f84718d = i3;
        this.f84719e = i4;
        this.f84720f = z;
    }

    public final b a() {
        boolean z = this.f84721g;
        int i2 = this.f84719e;
        return new b(this.f84716a, this.b, this.f84720f, z, this.f84722h, i2 > 0 ? this.f84723i : BucketingStrategy.PIXEL_BASED, this.f84724j, this.f84725k, this.f84717c, this.f84718d, i2, this.f84726l, this.f84727m);
    }

    public final void b(boolean z) {
        this.f84721g = z;
    }

    public final void c() {
        this.f84725k = false;
    }
}
