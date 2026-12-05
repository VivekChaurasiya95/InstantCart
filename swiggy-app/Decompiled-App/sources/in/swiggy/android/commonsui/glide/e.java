package in.swiggy.android.commonsui.glide;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.l;
import com.bumptech.glide.o;

/* JADX INFO: loaded from: classes.dex */
public final class e extends o {
    public final d A() {
        return (d) super.o();
    }

    public final d B(String str) {
        return (d) super.t(str);
    }

    @Override // com.bumptech.glide.o
    public final l i(Class cls) {
        return new d(this.f15523a, this, cls, this.b);
    }

    @Override // com.bumptech.glide.o
    public final l k() {
        return (d) super.k();
    }

    @Override // com.bumptech.glide.o
    public final l o() {
        return (d) super.o();
    }

    @Override // com.bumptech.glide.o
    public final l p(Bitmap bitmap) {
        return (d) super.p(bitmap);
    }

    @Override // com.bumptech.glide.o
    public final l q(Drawable drawable) {
        return (d) super.q(drawable);
    }

    @Override // com.bumptech.glide.o
    public final l r(Uri uri) {
        return (d) super.r(uri);
    }

    @Override // com.bumptech.glide.o
    public final l s(Integer num) {
        return (d) super.s(num);
    }

    @Override // com.bumptech.glide.o
    public final l t(String str) {
        return (d) super.t(str);
    }

    @Override // com.bumptech.glide.o
    public final void w(com.bumptech.glide.request.g gVar) {
        if (gVar instanceof c) {
            super.w(gVar);
        } else {
            super.w(new c().K(gVar));
        }
    }

    public final d y() {
        return (d) super.k();
    }

    @Override // com.bumptech.glide.o
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final d l() {
        return (d) i(Drawable.class);
    }
}
