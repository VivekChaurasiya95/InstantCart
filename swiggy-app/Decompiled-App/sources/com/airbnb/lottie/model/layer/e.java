package com.airbnb.lottie.model.layer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Base64;
import androidx.compose.foundation.gestures.k0;
import com.airbnb.lottie.animation.keyframe.r;
import com.airbnb.lottie.b0;
import com.airbnb.lottie.utils.OffscreenLayer$RenderStrategy;
import com.airbnb.lottie.x;
import com.airbnb.lottie.y;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends b {
    public final com.airbnb.lottie.animation.a D;
    public final Rect E;
    public final Rect F;
    public final RectF G;
    public final y H;
    public r I;
    public r J;
    public final com.airbnb.lottie.animation.keyframe.g K;
    public com.airbnb.lottie.utils.j L;
    public k0 M;

    public e(x xVar, f fVar) {
        super(xVar, fVar);
        this.D = new com.airbnb.lottie.animation.a(3, 0);
        this.E = new Rect();
        this.F = new Rect();
        this.G = new RectF();
        String str = fVar.f14442g;
        com.airbnb.lottie.j jVar = xVar.f14594a;
        this.H = jVar == null ? null : (y) ((HashMap) jVar.c()).get(str);
        androidx.camera.core.imagecapture.k kVar = this.p.x;
        if (kVar != null) {
            this.K = new com.airbnb.lottie.animation.keyframe.g(this, this, kVar);
        }
    }

    @Override // com.airbnb.lottie.model.layer.b, com.airbnb.lottie.model.f
    public final void f(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar, Object obj) {
        super.f(jVar, obj);
        if (obj == b0.I) {
            if (jVar == null) {
                this.I = null;
                return;
            } else {
                this.I = new r(jVar, null);
                return;
            }
        }
        if (obj == b0.L) {
            if (jVar == null) {
                this.J = null;
                return;
            } else {
                this.J = new r(jVar, null);
                return;
            }
        }
        com.airbnb.lottie.animation.keyframe.g gVar = this.K;
        if (obj == 5 && gVar != null) {
            gVar.f14087c.k(jVar);
            return;
        }
        if (obj == b0.E && gVar != null) {
            gVar.c(jVar);
            return;
        }
        if (obj == b0.F && gVar != null) {
            gVar.f14089e.k(jVar);
            return;
        }
        if (obj == b0.G && gVar != null) {
            gVar.f14090f.k(jVar);
        } else {
            if (obj != b0.H || gVar == null) {
                return;
            }
            gVar.f14091g.k(jVar);
        }
    }

    @Override // com.airbnb.lottie.model.layer.b, com.airbnb.lottie.animation.content.f
    public final void g(RectF rectF, Matrix matrix, boolean z) {
        Bitmap bitmapS;
        super.g(rectF, matrix, z);
        y yVar = this.H;
        if (yVar != null) {
            int i2 = yVar.b;
            int i3 = yVar.f14606a;
            float fC = com.airbnb.lottie.utils.k.c();
            if (this.o.p || (bitmapS = s()) == null) {
                rectF.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i3 * fC, i2 * fC);
            } else {
                rectF.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, bitmapS.getWidth() * fC, bitmapS.getHeight() * fC);
            }
            this.n.mapRect(rectF);
        }
    }

    @Override // com.airbnb.lottie.model.layer.b
    public final void k(Canvas canvas, Matrix matrix, int i2, com.airbnb.lottie.utils.b bVar) {
        y yVar;
        Bitmap bitmapS = s();
        if (bitmapS == null || bitmapS.isRecycled() || (yVar = this.H) == null) {
            return;
        }
        float fC = com.airbnb.lottie.utils.k.c();
        com.airbnb.lottie.animation.a aVar = this.D;
        aVar.setAlpha(i2);
        r rVar = this.I;
        if (rVar != null) {
            aVar.setColorFilter((ColorFilter) rVar.f());
        }
        com.airbnb.lottie.animation.keyframe.g gVar = this.K;
        if (gVar != null) {
            bVar = gVar.b(matrix, i2);
        }
        int width = bitmapS.getWidth();
        int height = bitmapS.getHeight();
        Rect rect = this.E;
        rect.set(0, 0, width, height);
        boolean z = this.o.p;
        Rect rect2 = this.F;
        if (z) {
            rect2.set(0, 0, (int) (yVar.f14606a * fC), (int) (yVar.b * fC));
        } else {
            rect2.set(0, 0, (int) (bitmapS.getWidth() * fC), (int) (bitmapS.getHeight() * fC));
        }
        boolean z2 = bVar != null;
        if (z2) {
            if (this.L == null) {
                this.L = new com.airbnb.lottie.utils.j();
            }
            if (this.M == null) {
                this.M = new k0(3);
            }
            k0 k0Var = this.M;
            k0Var.b = 255;
            k0Var.f3388c = null;
            bVar.getClass();
            com.airbnb.lottie.utils.b bVar2 = new com.airbnb.lottie.utils.b(bVar);
            k0Var.f3388c = bVar2;
            bVar2.b(i2);
            float f2 = rect2.left;
            float f3 = rect2.top;
            float f4 = rect2.right;
            float f5 = rect2.bottom;
            RectF rectF = this.G;
            rectF.set(f2, f3, f4, f5);
            matrix.mapRect(rectF);
            canvas = this.L.e(canvas, rectF, this.M);
        }
        canvas.save();
        canvas.concat(matrix);
        canvas.drawBitmap(bitmapS, rect, rect2, aVar);
        if (z2) {
            this.L.c();
            if (this.L.f14558c == OffscreenLayer$RenderStrategy.RENDER_NODE) {
                return;
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    public final Bitmap s() {
        Bitmap bitmapE;
        Bitmap bitmap;
        r rVar = this.J;
        if (rVar != null && (bitmap = (Bitmap) rVar.f()) != null) {
            return bitmap;
        }
        String str = this.p.f14442g;
        com.airbnb.lottie.manager.a aVarK = this.o.k();
        if (aVarK != null) {
            String str2 = aVarK.b;
            y yVar = (y) aVarK.f14314c.get(str);
            if (yVar == null) {
                bitmapE = null;
            } else {
                int i2 = yVar.b;
                int i3 = yVar.f14606a;
                bitmapE = yVar.f14610f;
                if (bitmapE == null) {
                    Context context = aVarK.f14313a;
                    if (context == null) {
                        bitmapE = null;
                    } else {
                        String str3 = yVar.f14608d;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inScaled = true;
                        options.inDensity = 160;
                        if (!str3.startsWith("data:") || str3.indexOf("base64,") <= 0) {
                            try {
                                if (TextUtils.isEmpty(str2)) {
                                    throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                                }
                                try {
                                    Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(context.getAssets().open(str2 + str3), null, options);
                                    if (bitmapDecodeStream == null) {
                                        com.airbnb.lottie.utils.d.b("Decoded image `" + str + "` is null.");
                                        bitmapE = null;
                                    } else {
                                        bitmapE = com.airbnb.lottie.utils.k.e(bitmapDecodeStream, i3, i2);
                                        aVarK.a(bitmapE, str);
                                    }
                                } catch (IllegalArgumentException e2) {
                                    com.airbnb.lottie.utils.d.c("Unable to decode image `" + str + "`.", e2);
                                }
                            } catch (IOException e3) {
                                com.airbnb.lottie.utils.d.c("Unable to open asset.", e3);
                            }
                        } else {
                            try {
                                byte[] bArrDecode = Base64.decode(str3.substring(str3.indexOf(44) + 1), 0);
                                try {
                                    Bitmap bitmapDecodeByteArray = BitmapFactoryInstrumentation.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                                    if (bitmapDecodeByteArray == null) {
                                        com.airbnb.lottie.utils.d.b("Decoded image `" + str + "` is null.");
                                        bitmapE = null;
                                    } else {
                                        bitmapE = com.airbnb.lottie.utils.k.e(bitmapDecodeByteArray, i3, i2);
                                        aVarK.a(bitmapE, str);
                                    }
                                } catch (IllegalArgumentException e4) {
                                    com.airbnb.lottie.utils.d.c("Unable to decode image `" + str + "`.", e4);
                                }
                            } catch (IllegalArgumentException e5) {
                                com.airbnb.lottie.utils.d.c("data URL did not have correct base64 format.", e5);
                            }
                        }
                    }
                }
            }
        } else {
            bitmapE = null;
        }
        if (bitmapE != null) {
            return bitmapE;
        }
        y yVar2 = this.H;
        if (yVar2 != null) {
            return yVar2.f14610f;
        }
        return null;
    }
}
