package in.swiggy.android.commonsui.utils.dls;

import android.content.Context;
import android.content.res.TypedArray;
import android.widget.ImageView;
import com.bumptech.glide.l;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements in.swiggy.android.dls.imageloading.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32579a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BucketKey$BucketKeyValue f32580c;

    public c(int i2, Context context, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        this.f32579a = i2;
        this.b = context;
        this.f32580c = bucketKey$BucketKeyValue;
    }

    @Override // in.swiggy.android.dls.imageloading.g
    public final void a(String str, ImageView imageView, in.swiggy.android.dls.imageloading.f fVar) {
        str.getClass();
        imageView.getClass();
        fVar.getClass();
        Context context = this.b;
        int resourceId = this.f32579a;
        if (resourceId == -1) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.imageCardDefaultPlaceholder});
            typedArrayObtainStyledAttributes.getClass();
            resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
        in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(context);
        eVar.getClass();
        ((l) ((l) eVar.l().v(resourceId)).X(str).C(new com.bumptech.glide.load.engine.d(this.f32580c))).K(new b(context, str, fVar)).a(new in.swiggy.android.commonsui.glide.b()).P(imageView);
    }
}
