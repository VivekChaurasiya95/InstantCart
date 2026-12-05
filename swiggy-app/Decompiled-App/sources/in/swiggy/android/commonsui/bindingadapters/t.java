package in.swiggy.android.commonsui.bindingadapters;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends com.bumptech.glide.request.target.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f32212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Drawable f32213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.multisizemxn.item.m f32214f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(ImageView imageView, Drawable drawable, in.swiggy.android.widget.multisizemxn.item.m mVar) {
        super(imageView);
        this.f32212d = imageView;
        this.f32213e = drawable;
        this.f32214f = mVar;
    }

    @Override // com.bumptech.glide.request.target.i
    public final void g(Object obj, com.bumptech.glide.request.transition.d dVar) {
        Bitmap bitmap = (Bitmap) obj;
        this.f32212d.setImageBitmap(bitmap);
        in.swiggy.android.widget.multisizemxn.item.m mVar = this.f32214f;
        if (mVar != null) {
            mVar.a(bitmap);
        }
    }

    @Override // com.bumptech.glide.request.target.i
    public final void j(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.d
    public final void k() {
        this.f32212d.setImageDrawable(this.f32213e);
    }

    @Override // com.bumptech.glide.request.target.d
    public final void i() {
    }
}
