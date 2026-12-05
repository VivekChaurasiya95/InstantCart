package com.bumptech.glide.load.data;

import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.resource.bitmap.v;
import java.io.InputStream;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f15114c = new g(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15115a;
    public final Object b;

    public i(InputStream inputStream, com.bumptech.glide.load.engine.bitmap_recycle.h hVar) {
        this.f15115a = 2;
        v vVar = new v(inputStream, hVar);
        this.b = vVar;
        vVar.mark(5242880);
    }

    public ParcelFileDescriptor b() {
        return ((ParcelFileDescriptorRewinder$InternalRewinder) this.b).rewind();
    }

    @Override // com.bumptech.glide.load.data.f
    public void c() {
        switch (this.f15115a) {
            case 1:
                break;
            default:
                ((v) this.b).d();
                break;
        }
    }

    @Override // com.bumptech.glide.load.data.f
    public Object e() {
        int i2 = this.f15115a;
        Object obj = this.b;
        switch (i2) {
            case 1:
                return ((ParcelFileDescriptorRewinder$InternalRewinder) obj).rewind();
            default:
                v vVar = (v) obj;
                vVar.reset();
                return vVar;
        }
    }

    public i() {
        this.f15115a = 0;
        this.b = new HashMap();
    }

    public i(ParcelFileDescriptor parcelFileDescriptor) {
        this.f15115a = 1;
        this.b = new ParcelFileDescriptorRewinder$InternalRewinder(parcelFileDescriptor);
    }

    private final void a() {
    }
}
