package in.swiggy.android.bottombar;

import android.content.Context;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements in.swiggy.android.dls.imageloading.g {
    @Override // in.swiggy.android.dls.imageloading.g
    public final void a(String str, ImageView imageView, in.swiggy.android.dls.imageloading.f fVar) {
        str.getClass();
        imageView.getClass();
        fVar.getClass();
        Context context = imageView.getContext();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        in.swiggy.android.commonsui.utils.dls.b bVar = new in.swiggy.android.commonsui.utils.dls.b(applicationContext, str, fVar);
        in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(context.getApplicationContext());
        eVar.getClass();
        ((com.bumptech.glide.l) eVar.l().C(new com.bumptech.glide.load.engine.d(BucketKey$BucketKeyValue.PASSIVE))).X(str).K(bVar).P(imageView);
    }
}
