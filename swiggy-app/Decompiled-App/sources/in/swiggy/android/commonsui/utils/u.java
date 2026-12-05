package in.swiggy.android.commonsui.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.airbnb.lottie.LottieAnimationView;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class u extends com.bumptech.glide.request.target.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f32672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f32673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f32674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f32675g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ LottieAnimationView f32676h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f32677i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Function0 f32678j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Function1 f32679k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f32680l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(int i2, int i3, float f2, String str, LottieAnimationView lottieAnimationView, String str2, Function0 function0, Function1 function1, String str3) {
        super(i2, i3);
        this.f32672d = i2;
        this.f32673e = i3;
        this.f32674f = f2;
        this.f32675g = str;
        this.f32676h = lottieAnimationView;
        this.f32677i = str2;
        this.f32678j = function0;
        this.f32679k = function1;
        this.f32680l = str3;
    }

    @Override // com.bumptech.glide.request.target.i
    public final void f(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.i
    public final void g(Object obj, com.bumptech.glide.request.transition.d dVar) {
        Bitmap bitmapCreateScaledBitmap = (Bitmap) obj;
        int width = bitmapCreateScaledBitmap.getWidth();
        int i2 = this.f32673e;
        int i3 = this.f32672d;
        if (width != i3 || bitmapCreateScaledBitmap.getHeight() != i2) {
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap, i3, i2, true);
        }
        bitmapCreateScaledBitmap.getClass();
        float f2 = this.f32674f;
        if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            ConcurrentHashMap concurrentHashMap = v.f32681a;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight(), Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.getClass();
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint(1);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new BitmapShader(bitmapCreateScaledBitmap, tileMode, tileMode));
            canvas.drawRoundRect(new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight()), f2, f2, paint);
            bitmapCreateScaledBitmap = bitmapCreateBitmap;
        }
        v.f32681a.put(this.f32675g, bitmapCreateScaledBitmap);
        ConcurrentHashMap concurrentHashMap2 = v.f32681a;
        if (v.h(this.f32676h, this.f32677i, bitmapCreateScaledBitmap)) {
            Function0 function0 = this.f32678j;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        Function1 function1 = this.f32679k;
        if (function1 != null) {
            function1.invoke(new Exception());
        }
    }

    @Override // com.bumptech.glide.request.target.b, com.bumptech.glide.request.target.i
    public final void j(Drawable drawable) {
        String name;
        Exception exc = new Exception(defpackage.w.n("Failed to load Lottie image asset: ", this.f32677i, " from ", this.f32680l));
        if (u.class.isAnonymousClass()) {
            name = u.class.getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = u.class.getSimpleName();
            if (name.length() > 23) {
                name = name.substring(0, 23);
            }
        }
        in.swiggy.android.commons.utils.w.l(name, exc);
        Function1 function1 = this.f32679k;
        if (function1 != null) {
            function1.invoke(exc);
        }
    }
}
