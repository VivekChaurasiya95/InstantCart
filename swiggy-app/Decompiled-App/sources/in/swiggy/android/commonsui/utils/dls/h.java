package in.swiggy.android.commonsui.utils.dls;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements in.swiggy.android.dls.imageloading.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f32592a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f32593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f32594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BucketKey$BucketKeyValue f32595e;

    public h(i iVar, int i2, String str, boolean z, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        this.f32592a = iVar;
        this.b = i2;
        this.f32593c = str;
        this.f32594d = z;
        this.f32595e = bucketKey$BucketKeyValue;
    }

    @Override // in.swiggy.android.dls.imageloading.g
    public final void a(String str, ImageView imageView, in.swiggy.android.dls.imageloading.f fVar) {
        str.getClass();
        imageView.getClass();
        fVar.getClass();
        Context context = imageView.getContext();
        SharedPreferences sharedPreferences = this.f32592a.f32596a;
        sharedPreferences.getClass();
        com.facebook.appevents.j.O(sharedPreferences.getString("image_decoding_rgb_565_enabled", "true"), true);
        int resourceId = this.b;
        if (resourceId == -1) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.imageCardDefaultPlaceholder});
            typedArrayObtainStyledAttributes.getClass();
            resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
        Integer numValueOf = Integer.valueOf(resourceId);
        context.getClass();
        in.swiggy.android.utils.toolargetool.d.u(imageView, str, this.f32593c, this.f32594d, numValueOf, new b(context, str, fVar), new in.swiggy.android.commonsui.glide.g(context, true), this.f32595e, false);
    }
}
