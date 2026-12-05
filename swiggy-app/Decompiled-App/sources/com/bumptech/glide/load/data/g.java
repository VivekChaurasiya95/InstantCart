package com.bumptech.glide.load.data;

import android.os.ParcelFileDescriptor;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class g implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15112a;

    public /* synthetic */ g(int i2) {
        this.f15112a = i2;
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class a() {
        switch (this.f15112a) {
            case 0:
                throw new UnsupportedOperationException("Not implemented");
            case 1:
                return ParcelFileDescriptor.class;
            default:
                return ByteBuffer.class;
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final f build(Object obj) {
        switch (this.f15112a) {
            case 0:
                return new h(obj);
            case 1:
                return new i((ParcelFileDescriptor) obj);
            default:
                return new f.b((ByteBuffer) obj);
        }
    }
}
