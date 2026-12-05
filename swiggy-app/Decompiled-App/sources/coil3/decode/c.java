package coil3.decode;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import androidx.appcompat.app.d0;
import coil3.size.Precision;
import coil3.size.Scale;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import okio.j0;
import okio.k0;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f13535a;
    public final coil3.request.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.sync.f f13536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f13537d;

    public c(n nVar, coil3.request.l lVar, kotlinx.coroutines.sync.f fVar, k kVar) {
        this.f13535a = nVar;
        this.b = lVar;
        this.f13536c = fVar;
        this.f13537d = kVar;
    }

    public static f b(c cVar) throws Exception {
        j jVar;
        boolean z;
        Bitmap bitmapCreateBitmap;
        int i2;
        int iMin;
        double dMax;
        int i3;
        BitmapFactory.Options options = new BitmapFactory.Options();
        coil3.request.l lVar = cVar.b;
        coil.decode.b bVar = new coil.decode.b(cVar.f13535a.source(), 1);
        k0 k0Var = new k0(bVar);
        options.inJustDecodeBounds = true;
        BitmapFactoryInstrumentation.decodeStream(new j0(k0Var.peek()), null, options);
        Exception exc = bVar.b;
        if (exc != null) {
            throw exc;
        }
        options.inJustDecodeBounds = false;
        Paint paint = l.f13545a;
        String str = options.outMimeType;
        cVar.f13537d.getClass();
        if (str != null && (str.equals("image/jpeg") || str.equals("image/webp") || str.equals("image/heic") || str.equals("image/heif"))) {
            androidx.exifinterface.media.g gVar = new androidx.exifinterface.media.g(new coil.decode.j(new j0(k0Var.peek()), 1));
            int iD = gVar.d(1, "Orientation");
            boolean z2 = iD == 2 || iD == 7 || iD == 4 || iD == 5;
            switch (gVar.d(1, "Orientation")) {
                case 3:
                case 4:
                    i3 = 180;
                    break;
                case 5:
                case 8:
                    i3 = 270;
                    break;
                case 6:
                case 7:
                    i3 = 90;
                    break;
                default:
                    i3 = 0;
                    break;
            }
            jVar = new j(z2, i3);
        } else {
            jVar = j.f13542c;
        }
        int i4 = jVar.b;
        boolean z3 = jVar.f13543a;
        Exception exc2 = bVar.b;
        if (exc2 != null) {
            throw exc2;
        }
        options.inMutable = false;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 26) {
            androidx.core.view.accessibility.d dVar = coil3.request.h.f13823c;
            if (((ColorSpace) in.swiggy.android.feature.home.bookinghud.f.v(lVar, dVar)) != null) {
                options.inPreferredColorSpace = (ColorSpace) in.swiggy.android.feature.home.bookinghud.f.v(lVar, dVar);
            }
        }
        boolean zBooleanValue = ((Boolean) in.swiggy.android.feature.home.bookinghud.f.v(lVar, coil3.request.h.f13824d)).booleanValue();
        Context context = lVar.f13830a;
        options.inPremultiplied = zBooleanValue;
        Bitmap.Config config = (Bitmap.Config) in.swiggy.android.feature.home.bookinghud.f.v(lVar, coil3.request.h.b);
        if ((z3 || i4 > 0) && (config == null || d0.y(config))) {
            config = Bitmap.Config.ARGB_8888;
        }
        if (((Boolean) in.swiggy.android.feature.home.bookinghud.f.v(lVar, coil3.request.h.f13827g)).booleanValue() && config == Bitmap.Config.ARGB_8888 && Intrinsics.e(options.outMimeType, "image/jpeg")) {
            config = Bitmap.Config.RGB_565;
        }
        if (i5 >= 26) {
            Bitmap.Config config2 = options.outConfig;
            Bitmap.Config config3 = Bitmap.Config.RGBA_F16;
            if (config2 == config3 && config != Bitmap.Config.HARDWARE) {
                config = config3;
            }
        }
        options.inPreferredConfig = config;
        int i6 = options.outWidth;
        if (i6 <= 0 || (i2 = options.outHeight) <= 0) {
            options.inSampleSize = 1;
            z = false;
            options.inScaled = false;
        } else {
            int i7 = (i4 == 90 || i4 == 270) ? i2 : i6;
            if (i4 != 90 && i4 != 270) {
                i6 = i2;
            }
            coil3.size.f fVar = lVar.b;
            Scale scale = lVar.f13831c;
            androidx.core.view.accessibility.d dVar2 = coil3.request.g.b;
            long jI = in.swiggy.android.menu.header.s.i(i7, i6, fVar, scale, (coil3.size.f) in.swiggy.android.feature.home.bookinghud.f.v(lVar, dVar2));
            z3 = z3;
            int i8 = (int) (jI >> 32);
            int i9 = (int) (jI & 4294967295L);
            int iHighestOneBit = Integer.highestOneBit(i7 / i8);
            int iHighestOneBit2 = Integer.highestOneBit(i6 / i9);
            int[] iArr = g.f13541a;
            context = context;
            int i10 = iArr[scale.ordinal()];
            if (i10 == 1) {
                iMin = Math.min(iHighestOneBit, iHighestOneBit2);
            } else {
                if (i10 != 2) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                iMin = Math.max(iHighestOneBit, iHighestOneBit2);
            }
            if (iMin < 1) {
                iMin = 1;
            }
            options.inSampleSize = iMin;
            double d2 = iMin;
            double d3 = ((double) i7) / d2;
            double d4 = ((double) i6) / d2;
            coil3.size.f fVar2 = (coil3.size.f) in.swiggy.android.feature.home.bookinghud.f.v(lVar, dVar2);
            double d5 = ((double) i8) / d3;
            double d6 = ((double) i9) / d4;
            int i11 = iArr[scale.ordinal()];
            if (i11 == 1) {
                dMax = Math.max(d5, d6);
            } else {
                if (i11 != 2) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                dMax = Math.min(d5, d6);
            }
            coil3.size.c cVar2 = fVar2.f13849a;
            if (cVar2 instanceof coil3.size.a) {
                double d7 = ((double) ((coil3.size.a) cVar2).f13846a) / d3;
                if (dMax > d7) {
                    dMax = d7;
                }
            }
            coil3.size.c cVar3 = fVar2.b;
            if (cVar3 instanceof coil3.size.a) {
                double d8 = ((double) ((coil3.size.a) cVar3).f13846a) / d4;
                if (dMax > d8) {
                    dMax = d8;
                }
            }
            if (lVar.f13832d == Precision.INEXACT && dMax > 1.0d) {
                dMax = 1.0d;
            }
            boolean z4 = dMax == 1.0d;
            options.inScaled = !z4;
            if (!z4) {
                if (dMax > 1.0d) {
                    options.inDensity = kotlin.math.c.a(2.147483647E9d / dMax);
                    options.inTargetDensity = Integer.MAX_VALUE;
                } else {
                    options.inDensity = Integer.MAX_VALUE;
                    options.inTargetDensity = kotlin.math.c.a(2.147483647E9d * dMax);
                }
            }
            z = false;
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(new j0(k0Var), null, options);
            k0Var.close();
            Exception exc3 = bVar.b;
            if (exc3 != null) {
                throw exc3;
            }
            if (bitmapDecodeStream == null) {
                defpackage.e.f("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the image source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
                return null;
            }
            bitmapDecodeStream.setDensity(context.getResources().getDisplayMetrics().densityDpi);
            if (z3 || i4 > 0) {
                Matrix matrix = new Matrix();
                float width = bitmapDecodeStream.getWidth() / 2.0f;
                float height = bitmapDecodeStream.getHeight() / 2.0f;
                if (z3) {
                    matrix.postScale(-1.0f, 1.0f, width, height);
                }
                if (i4 > 0) {
                    matrix.postRotate(i4, width, height);
                }
                RectF rectF = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                matrix.mapRect(rectF);
                float f2 = rectF.left;
                if (f2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || rectF.top != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    matrix.postTranslate(-f2, -rectF.top);
                }
                if (i4 == 90 || i4 == 270) {
                    int height2 = bitmapDecodeStream.getHeight();
                    int width2 = bitmapDecodeStream.getWidth();
                    Bitmap.Config config4 = bitmapDecodeStream.getConfig();
                    if (config4 == null) {
                        config4 = Bitmap.Config.ARGB_8888;
                    }
                    bitmapCreateBitmap = Bitmap.createBitmap(height2, width2, config4);
                } else {
                    int width3 = bitmapDecodeStream.getWidth();
                    int height3 = bitmapDecodeStream.getHeight();
                    Bitmap.Config config5 = bitmapDecodeStream.getConfig();
                    if (config5 == null) {
                        config5 = Bitmap.Config.ARGB_8888;
                    }
                    bitmapCreateBitmap = Bitmap.createBitmap(width3, height3, config5);
                }
                new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, matrix, l.f13545a);
                bitmapDecodeStream.recycle();
                bitmapDecodeStream = bitmapCreateBitmap;
            }
            return new f(in.swiggy.android.listingkit.e.n(new BitmapDrawable(context.getResources(), bitmapDecodeStream)), (options.inSampleSize > 1 || options.inScaled) ? true : z);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                com.facebook.appevents.c.j(k0Var, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // coil3.decode.i
    public final Object a(kotlin.coroutines.d dVar) throws Throwable {
        BitmapFactoryDecoder$decode$1 bitmapFactoryDecoder$decode$1;
        kotlinx.coroutines.sync.f fVar;
        Throwable th;
        kotlinx.coroutines.sync.f fVar2;
        if (dVar instanceof BitmapFactoryDecoder$decode$1) {
            bitmapFactoryDecoder$decode$1 = (BitmapFactoryDecoder$decode$1) dVar;
            int i2 = bitmapFactoryDecoder$decode$1.f13529d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bitmapFactoryDecoder$decode$1.f13529d = i2 - Integer.MIN_VALUE;
            } else {
                bitmapFactoryDecoder$decode$1 = new BitmapFactoryDecoder$decode$1(this, (ContinuationImpl) dVar);
            }
        } else {
            bitmapFactoryDecoder$decode$1 = new BitmapFactoryDecoder$decode$1(this, (ContinuationImpl) dVar);
        }
        Object obj = bitmapFactoryDecoder$decode$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = bitmapFactoryDecoder$decode$1.f13529d;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                fVar = this.f13536c;
                bitmapFactoryDecoder$decode$1.f13527a = fVar;
                bitmapFactoryDecoder$decode$1.f13529d = 1;
                if (fVar.b(bitmapFactoryDecoder$decode$1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fVar2 = bitmapFactoryDecoder$decode$1.f13527a;
                try {
                    kotlin.l.b(obj);
                    f fVar3 = (f) obj;
                    fVar2.f();
                    return fVar3;
                } catch (Throwable th2) {
                    th = th2;
                    fVar2.f();
                    throw th;
                }
            }
            kotlinx.coroutines.sync.f fVar4 = bitmapFactoryDecoder$decode$1.f13527a;
            kotlin.l.b(obj);
            fVar = fVar4;
            androidx.activity.e eVar = new androidx.activity.e(this, 27);
            bitmapFactoryDecoder$decode$1.f13527a = fVar;
            bitmapFactoryDecoder$decode$1.f13529d = 2;
            Object objF = kotlinx.coroutines.f.f(EmptyCoroutineContext.f87364a, eVar, bitmapFactoryDecoder$decode$1);
            if (objF != coroutineSingletons) {
                kotlinx.coroutines.sync.f fVar5 = fVar;
                obj = objF;
                fVar2 = fVar5;
                f fVar6 = (f) obj;
                fVar2.f();
                return fVar6;
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            kotlinx.coroutines.sync.f fVar7 = fVar;
            th = th3;
            fVar2 = fVar7;
            fVar2.f();
            throw th;
        }
    }
}
