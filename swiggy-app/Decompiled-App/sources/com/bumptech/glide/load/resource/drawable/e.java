package com.bumptech.glide.load.resource.drawable;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.bitmap_recycle.h;
import com.bumptech.glide.load.engine.c0;
import com.bumptech.glide.load.engine.z;
import com.bumptech.glide.o;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements c0, z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f15453a;
    public final /* synthetic */ int b;

    public e(Drawable drawable, int i2) {
        this.b = i2;
        com.bumptech.glide.e.h(drawable, "Argument must not be null");
        this.f15453a = drawable;
    }

    public static e e(Drawable drawable) {
        if (drawable != null) {
            return new e(drawable, 0);
        }
        return null;
    }

    @Override // com.bumptech.glide.load.engine.c0
    public final int a() {
        int i2 = this.b;
        Drawable drawable = this.f15453a;
        switch (i2) {
            case 0:
                return Math.max(1, drawable.getIntrinsicHeight() * drawable.getIntrinsicWidth() * 4);
            default:
                com.bumptech.glide.load.resource.gif.e eVar = (com.bumptech.glide.load.resource.gif.e) ((com.bumptech.glide.load.resource.gif.b) drawable).f15461a.b;
                com.bumptech.glide.gifdecoder.e eVar2 = eVar.f15474a;
                return (eVar2.f15070j.length * 4) + eVar2.f15064d.limit() + eVar2.f15069i.length + eVar.n;
        }
    }

    @Override // com.bumptech.glide.load.engine.z
    public void b() {
        int i2 = this.b;
        Drawable drawable = this.f15453a;
        switch (i2) {
            case 1:
                ((com.bumptech.glide.load.resource.gif.e) ((com.bumptech.glide.load.resource.gif.b) drawable).f15461a.b).c().prepareToDraw();
                break;
            default:
                if (drawable instanceof BitmapDrawable) {
                    ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
                } else if (drawable instanceof com.bumptech.glide.load.resource.gif.b) {
                    ((com.bumptech.glide.load.resource.gif.e) ((com.bumptech.glide.load.resource.gif.b) drawable).f15461a.b).c().prepareToDraw();
                }
                break;
        }
    }

    @Override // com.bumptech.glide.load.engine.c0
    public final void c() {
        h hVar;
        h hVar2;
        h hVar3;
        switch (this.b) {
            case 0:
                break;
            default:
                com.bumptech.glide.load.resource.gif.b bVar = (com.bumptech.glide.load.resource.gif.b) this.f15453a;
                bVar.stop();
                bVar.f15463d = true;
                com.bumptech.glide.load.resource.gif.e eVar = (com.bumptech.glide.load.resource.gif.e) bVar.f15461a.b;
                o oVar = eVar.f15476d;
                eVar.f15475c.clear();
                Bitmap bitmap = eVar.f15484l;
                if (bitmap != null) {
                    eVar.f15477e.g(bitmap);
                    eVar.f15484l = null;
                }
                eVar.f15478f = false;
                com.bumptech.glide.load.resource.gif.d dVar = eVar.f15481i;
                if (dVar != null) {
                    oVar.n(dVar);
                    eVar.f15481i = null;
                }
                com.bumptech.glide.load.resource.gif.d dVar2 = eVar.f15483k;
                if (dVar2 != null) {
                    oVar.n(dVar2);
                    eVar.f15483k = null;
                }
                com.bumptech.glide.load.resource.gif.d dVar3 = eVar.f15485m;
                if (dVar3 != null) {
                    oVar.n(dVar3);
                    eVar.f15485m = null;
                }
                com.bumptech.glide.gifdecoder.e eVar2 = eVar.f15474a;
                androidx.work.impl.model.e eVar3 = eVar2.f15063c;
                eVar2.f15072l = null;
                byte[] bArr = eVar2.f15069i;
                if (bArr != null && (hVar3 = (h) eVar3.f12623c) != null) {
                    hVar3.g(bArr);
                }
                int[] iArr = eVar2.f15070j;
                if (iArr != null && (hVar2 = (h) eVar3.f12623c) != null) {
                    hVar2.g(iArr);
                }
                Bitmap bitmap2 = eVar2.f15073m;
                if (bitmap2 != null) {
                    ((com.bumptech.glide.load.engine.bitmap_recycle.b) eVar3.b).g(bitmap2);
                }
                eVar2.f15073m = null;
                eVar2.f15064d = null;
                eVar2.s = null;
                byte[] bArr2 = eVar2.f15065e;
                if (bArr2 != null && (hVar = (h) eVar3.f12623c) != null) {
                    hVar.g(bArr2);
                }
                eVar.f15482j = true;
                break;
        }
    }

    @Override // com.bumptech.glide.load.engine.c0
    public final Class d() {
        switch (this.b) {
            case 0:
                return this.f15453a.getClass();
            default:
                return com.bumptech.glide.load.resource.gif.b.class;
        }
    }

    @Override // com.bumptech.glide.load.engine.c0
    public final Object get() {
        Drawable drawable = this.f15453a;
        Drawable.ConstantState constantState = drawable.getConstantState();
        return constantState == null ? drawable : constantState.newDrawable();
    }

    private final void f() {
    }
}
