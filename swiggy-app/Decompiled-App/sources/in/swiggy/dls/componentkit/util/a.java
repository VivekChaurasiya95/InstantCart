package in.swiggy.dls.componentkit.util;

import android.graphics.drawable.Drawable;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends com.bumptech.glide.request.target.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f82231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DlsTextView f82232e;

    public a(int i2, DlsTextView dlsTextView) {
        this.f82231d = i2;
        this.f82232e = dlsTextView;
    }

    @Override // com.bumptech.glide.request.target.i
    public final void f(Drawable drawable) {
        this.f82232e.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    @Override // com.bumptech.glide.request.target.i
    public final void g(Object obj, com.bumptech.glide.request.transition.d dVar) {
        Drawable drawable = (Drawable) obj;
        int i2 = this.f82231d;
        drawable.setBounds(0, 0, i2, i2);
        this.f82232e.setCompoundDrawables(drawable, null, null, null);
    }

    @Override // com.bumptech.glide.request.target.b, com.bumptech.glide.request.target.i
    public final void j(Drawable drawable) {
        this.f82232e.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }
}
