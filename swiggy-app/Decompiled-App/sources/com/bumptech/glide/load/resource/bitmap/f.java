package com.bumptech.glide.load.resource.bitmap;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.engine.c0;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class f implements com.bumptech.glide.load.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15409a;
    public final Object b;

    public /* synthetic */ f(Object obj, int i2) {
        this.f15409a = i2;
        this.b = obj;
    }

    @Override // com.bumptech.glide.load.h
    public final boolean a(Object obj, com.bumptech.glide.load.g gVar) {
        switch (this.f15409a) {
            case 0:
                return true;
            case 1:
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
                String str = Build.MANUFACTURER;
                return (!("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912) && !"robolectric".equals(Build.FINGERPRINT);
            default:
                return true;
        }
    }

    @Override // com.bumptech.glide.load.h
    public final c0 b(Object obj, int i2, int i3, com.bumptech.glide.load.g gVar) {
        int i4 = this.f15409a;
        Object obj2 = this.b;
        switch (i4) {
            case 0:
                n nVar = (n) obj2;
                return nVar.a(new io.ktor.client.plugins.api.c(7, (ByteBuffer) obj, nVar.f15427d, nVar.f15426c), i2, i3, gVar, n.f15423j);
            case 1:
                n nVar2 = (n) obj2;
                return nVar2.a(new org.jose4j.jwa.e((ParcelFileDescriptor) obj, nVar2.f15427d, nVar2.f15426c), i2, i3, gVar, n.f15423j);
            default:
                return d.e(((com.bumptech.glide.gifdecoder.e) ((com.bumptech.glide.gifdecoder.a) obj)).c(), (com.bumptech.glide.load.engine.bitmap_recycle.b) obj2);
        }
    }
}
