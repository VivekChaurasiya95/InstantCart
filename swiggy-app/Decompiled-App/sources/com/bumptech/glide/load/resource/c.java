package com.bumptech.glide.load.resource;

import android.graphics.Bitmap;
import com.bumptech.glide.e;
import com.bumptech.glide.load.engine.c0;
import com.bumptech.glide.util.n;

/* JADX INFO: loaded from: classes3.dex */
public class c implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15449a = 1;
    public final Object b;

    public c(byte[] bArr) {
        e.h(bArr, "Argument must not be null");
        this.b = bArr;
    }

    @Override // com.bumptech.glide.load.engine.c0
    public final int a() {
        switch (this.f15449a) {
            case 0:
                return 1;
            case 1:
                return n.c((Bitmap) this.b);
            default:
                return ((byte[]) this.b).length;
        }
    }

    @Override // com.bumptech.glide.load.engine.c0
    public final void c() {
        int i2 = this.f15449a;
    }

    @Override // com.bumptech.glide.load.engine.c0
    public final Class d() {
        switch (this.f15449a) {
            case 0:
                return this.b.getClass();
            case 1:
                return Bitmap.class;
            default:
                return byte[].class;
        }
    }

    @Override // com.bumptech.glide.load.engine.c0
    public final Object get() {
        switch (this.f15449a) {
            case 0:
                return this.b;
            case 1:
                return (Bitmap) this.b;
            default:
                return (byte[]) this.b;
        }
    }

    public c(Object obj) {
        e.h(obj, "Argument must not be null");
        this.b = obj;
    }

    public c(Bitmap bitmap) {
        this.b = bitmap;
    }

    private final void b() {
    }

    private final void e() {
    }

    private final void f() {
    }
}
