package in.swiggy.android.searchresults.aisearchloader;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.airbnb.lottie.y;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.bindingadapters.e0;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends com.bumptech.glide.request.target.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f63931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f63932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f63933f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f63934g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f63935h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function0 f63936i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f63937j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(y yVar, e0 e0Var, float f2, Map map, String str, Function0 function0, String str2, int i2, int i3) {
        super(i2, i3);
        this.f63931d = yVar;
        this.f63932e = e0Var;
        this.f63933f = f2;
        this.f63934g = map;
        this.f63935h = str;
        this.f63936i = function0;
        this.f63937j = str2;
    }

    @Override // com.bumptech.glide.request.target.i
    public final void f(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.i
    public final void g(Object obj, com.bumptech.glide.request.transition.d dVar) {
        Bitmap bitmapCreateScaledBitmap = (Bitmap) obj;
        int width = bitmapCreateScaledBitmap.getWidth();
        y yVar = this.f63931d;
        int i2 = yVar.f14606a;
        int i3 = yVar.b;
        if (width != i2 || bitmapCreateScaledBitmap.getHeight() != i3) {
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap, i2, i3, true);
        }
        bitmapCreateScaledBitmap.getClass();
        int i4 = this.f63932e.b;
        if (i4 > 0) {
            float f2 = this.f63933f * i4;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight(), Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.getClass();
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint(1);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new BitmapShader(bitmapCreateScaledBitmap, tileMode, tileMode));
            canvas.drawRoundRect(new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight()), f2, f2, paint);
            bitmapCreateScaledBitmap = bitmapCreateBitmap;
        }
        Map map = this.f63934g;
        String str = this.f63935h;
        if (map.get(str) != null) {
            ((y) p0.d(map, str)).f14610f = bitmapCreateScaledBitmap;
            this.f63936i.invoke();
        }
    }

    @Override // com.bumptech.glide.request.target.b, com.bumptech.glide.request.target.i
    public final void j(Drawable drawable) {
        w.l("AiSearchLoaderComposeBinder", new Exception(defpackage.w.n("Failed to load Compose Lottie image asset: ", this.f63935h, " from ", this.f63937j)));
    }
}
