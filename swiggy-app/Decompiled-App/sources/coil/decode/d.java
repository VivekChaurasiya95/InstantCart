package coil.decode;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import androidx.appcompat.app.d0;
import coil.size.Scale;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import kotlin.collections.x;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okio.j0;
import okio.k0;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f13126a;
    public final coil.request.n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.sync.f f13127c;

    public d(m mVar, coil.request.n nVar, kotlinx.coroutines.sync.f fVar) {
        this.f13126a = mVar;
        this.b = nVar;
        this.f13127c = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x01e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:126:0x020b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0214  */
    /* JADX WARN: Code duplicated, block: B:131:0x0231  */
    /* JADX WARN: Code duplicated, block: B:134:0x023a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0244  */
    /* JADX WARN: Code duplicated, block: B:143:0x0261  */
    /* JADX WARN: Code duplicated, block: B:145:0x026f  */
    /* JADX WARN: Code duplicated, block: B:152:0x029a  */
    /* JADX WARN: Code duplicated, block: B:155:0x029f  */
    /* JADX WARN: Code duplicated, block: B:157:0x02a6  */
    public static final e b(d dVar, BitmapFactory.Options options) throws Exception {
        i iVar;
        boolean z;
        int i2;
        int iMin;
        double dMax;
        Bitmap bitmapDecodeStream;
        Exception exc;
        Matrix matrix;
        float width;
        float height;
        RectF rectF;
        float f2;
        Bitmap.Config config;
        Bitmap bitmapCreateBitmap;
        int i3;
        coil.request.n nVar = dVar.b;
        m mVar = dVar.f13126a;
        b bVar = new b(mVar.source(), 0);
        k0 k0Var = new k0(bVar);
        options.inJustDecodeBounds = true;
        BitmapFactoryInstrumentation.decodeStream(new j0(k0Var.peek()), null, options);
        Exception exc2 = bVar.b;
        if (exc2 != null) {
            throw exc2;
        }
        options.inJustDecodeBounds = false;
        String[] strArr = k.f13134a;
        String str = options.outMimeType;
        if (str == null || !x.u(k.f13134a, str)) {
            iVar = i.f13130c;
        } else {
            androidx.exifinterface.media.g gVar = new androidx.exifinterface.media.g(new j(new j0(k0Var.peek()), 0));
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
            iVar = new i(z2, i3);
        }
        int i4 = iVar.b;
        boolean z3 = iVar.f13131a;
        Exception exc3 = bVar.b;
        if (exc3 != null) {
            throw exc3;
        }
        options.inMutable = false;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 26) {
            nVar.getClass();
        }
        boolean z4 = nVar.f13369g;
        Context context = nVar.f13364a;
        coil.size.f fVar = nVar.f13365c;
        options.inPremultiplied = z4;
        Bitmap.Config config2 = nVar.b;
        if ((z3 || i4 > 0) && (config2 == null || d0.x(config2))) {
            config2 = Bitmap.Config.ARGB_8888;
        }
        if (nVar.f13368f && config2 == Bitmap.Config.ARGB_8888 && Intrinsics.e(options.outMimeType, "image/jpeg")) {
            config2 = Bitmap.Config.RGB_565;
        }
        if (i5 >= 26) {
            Bitmap.Config config3 = options.outConfig;
            Bitmap.Config config4 = Bitmap.Config.RGBA_F16;
            if (config3 == config4 && config2 != Bitmap.Config.HARDWARE) {
                config2 = config4;
            }
        }
        options.inPreferredConfig = config2;
        in.swiggy.android.dovoucher.di.a aVarA = mVar.a();
        try {
            if ((aVarA instanceof n) && Intrinsics.e(fVar, coil.size.f.f13399c)) {
                options.inSampleSize = 1;
                options.inScaled = true;
                options.inDensity = ((n) aVarA).f13140c;
                options.inTargetDensity = context.getResources().getDisplayMetrics().densityDpi;
                context = context;
            } else {
                int i6 = options.outWidth;
                if (i6 <= 0 || (i2 = options.outHeight) <= 0) {
                    options.inSampleSize = 1;
                    z = false;
                    options.inScaled = false;
                    bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(new j0(k0Var), null, options);
                    k0Var.close();
                    exc = bVar.b;
                    if (exc == null) {
                        throw exc;
                    }
                    if (bitmapDecodeStream != null) {
                        defpackage.e.f("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
                        return null;
                    }
                    bitmapDecodeStream.setDensity(context.getResources().getDisplayMetrics().densityDpi);
                    if (z3 || i4 > 0) {
                        matrix = new Matrix();
                        width = bitmapDecodeStream.getWidth() / 2.0f;
                        height = bitmapDecodeStream.getHeight() / 2.0f;
                        if (z3) {
                            matrix.postScale(-1.0f, 1.0f, width, height);
                        }
                        if (i4 > 0) {
                            matrix.postRotate(i4, width, height);
                        }
                        rectF = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                        matrix.mapRect(rectF);
                        f2 = rectF.left;
                        if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || rectF.top != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            matrix.postTranslate(-f2, -rectF.top);
                        }
                        if (i4 != 90 || i4 == 270) {
                            int height2 = bitmapDecodeStream.getHeight();
                            int width2 = bitmapDecodeStream.getWidth();
                            config = bitmapDecodeStream.getConfig();
                            if (config == null) {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            bitmapCreateBitmap = Bitmap.createBitmap(height2, width2, config);
                            bitmapCreateBitmap.getClass();
                        } else {
                            int width3 = bitmapDecodeStream.getWidth();
                            int height3 = bitmapDecodeStream.getHeight();
                            Bitmap.Config config5 = bitmapDecodeStream.getConfig();
                            if (config5 == null) {
                                config5 = Bitmap.Config.ARGB_8888;
                            }
                            bitmapCreateBitmap = Bitmap.createBitmap(width3, height3, config5);
                            bitmapCreateBitmap.getClass();
                        }
                        new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, matrix, k.b);
                        bitmapDecodeStream.recycle();
                        bitmapDecodeStream = bitmapCreateBitmap;
                    }
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmapDecodeStream);
                    if (options.inSampleSize <= 1 || options.inScaled) {
                        z = true;
                    }
                    return new e(bitmapDrawable, z);
                }
                int i7 = (i4 == 90 || i4 == 270) ? i2 : i6;
                if (i4 != 90 && i4 != 270) {
                    i6 = i2;
                }
                Scale scale = nVar.f13366d;
                coil.size.f fVar2 = coil.size.f.f13399c;
                int iE = Intrinsics.e(fVar, fVar2) ? i7 : coil.util.h.e(fVar.f13400a, scale);
                int iE2 = Intrinsics.e(fVar, fVar2) ? i6 : coil.util.h.e(fVar.b, scale);
                int iHighestOneBit = Integer.highestOneBit(i7 / iE);
                int iHighestOneBit2 = Integer.highestOneBit(i6 / iE2);
                int[] iArr = f.f13129a;
                int i8 = iArr[scale.ordinal()];
                if (i8 == 1) {
                    iMin = Math.min(iHighestOneBit, iHighestOneBit2);
                } else {
                    if (i8 != 2) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    iMin = Math.max(iHighestOneBit, iHighestOneBit2);
                }
                if (iMin < 1) {
                    iMin = 1;
                }
                options.inSampleSize = iMin;
                double d2 = i7;
                context = context;
                double d3 = iMin;
                double d4 = ((double) iE) / (d2 / d3);
                double d5 = ((double) iE2) / (((double) i6) / d3);
                int i9 = iArr[scale.ordinal()];
                if (i9 == 1) {
                    dMax = Math.max(d4, d5);
                } else {
                    if (i9 != 2) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    dMax = Math.min(d4, d5);
                }
                if (nVar.f13367e && dMax > 1.0d) {
                    dMax = 1.0d;
                }
                boolean z5 = dMax == 1.0d;
                options.inScaled = !z5;
                if (!z5) {
                    if (dMax > 1.0d) {
                        options.inDensity = kotlin.math.c.a(2.147483647E9d / dMax);
                        options.inTargetDensity = Integer.MAX_VALUE;
                    } else {
                        options.inDensity = Integer.MAX_VALUE;
                        options.inTargetDensity = kotlin.math.c.a(2.147483647E9d * dMax);
                    }
                }
            }
            bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(new j0(k0Var), null, options);
            k0Var.close();
            exc = bVar.b;
            if (exc == null) {
                throw exc;
            }
            if (bitmapDecodeStream != null) {
                defpackage.e.f("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
                return null;
            }
            bitmapDecodeStream.setDensity(context.getResources().getDisplayMetrics().densityDpi);
            if (z3) {
                matrix = new Matrix();
                width = bitmapDecodeStream.getWidth() / 2.0f;
                height = bitmapDecodeStream.getHeight() / 2.0f;
                if (z3) {
                    matrix.postScale(-1.0f, 1.0f, width, height);
                }
                if (i4 > 0) {
                    matrix.postRotate(i4, width, height);
                }
                rectF = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                matrix.mapRect(rectF);
                f2 = rectF.left;
                if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    matrix.postTranslate(-f2, -rectF.top);
                } else {
                    matrix.postTranslate(-f2, -rectF.top);
                }
                if (i4 != 90) {
                    int height4 = bitmapDecodeStream.getHeight();
                    int width4 = bitmapDecodeStream.getWidth();
                    config = bitmapDecodeStream.getConfig();
                    if (config == null) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    bitmapCreateBitmap = Bitmap.createBitmap(height4, width4, config);
                    bitmapCreateBitmap.getClass();
                } else {
                    int height5 = bitmapDecodeStream.getHeight();
                    int width5 = bitmapDecodeStream.getWidth();
                    config = bitmapDecodeStream.getConfig();
                    if (config == null) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    bitmapCreateBitmap = Bitmap.createBitmap(height5, width5, config);
                    bitmapCreateBitmap.getClass();
                }
                new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, matrix, k.b);
                bitmapDecodeStream.recycle();
                bitmapDecodeStream = bitmapCreateBitmap;
            } else {
                matrix = new Matrix();
                width = bitmapDecodeStream.getWidth() / 2.0f;
                height = bitmapDecodeStream.getHeight() / 2.0f;
                if (z3) {
                    matrix.postScale(-1.0f, 1.0f, width, height);
                }
                if (i4 > 0) {
                    matrix.postRotate(i4, width, height);
                }
                rectF = new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                matrix.mapRect(rectF);
                f2 = rectF.left;
                if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    matrix.postTranslate(-f2, -rectF.top);
                } else {
                    matrix.postTranslate(-f2, -rectF.top);
                }
                if (i4 != 90) {
                    int height6 = bitmapDecodeStream.getHeight();
                    int width6 = bitmapDecodeStream.getWidth();
                    config = bitmapDecodeStream.getConfig();
                    if (config == null) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    bitmapCreateBitmap = Bitmap.createBitmap(height6, width6, config);
                    bitmapCreateBitmap.getClass();
                } else {
                    int height7 = bitmapDecodeStream.getHeight();
                    int width7 = bitmapDecodeStream.getWidth();
                    config = bitmapDecodeStream.getConfig();
                    if (config == null) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    bitmapCreateBitmap = Bitmap.createBitmap(height7, width7, config);
                    bitmapCreateBitmap.getClass();
                }
                new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, matrix, k.b);
                bitmapDecodeStream.recycle();
                bitmapDecodeStream = bitmapCreateBitmap;
            }
            BitmapDrawable bitmapDrawable2 = new BitmapDrawable(context.getResources(), bitmapDecodeStream);
            if (options.inSampleSize <= 1) {
                z = true;
            } else {
                z = true;
            }
            return new e(bitmapDrawable2, z);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                com.facebook.appevents.c.j(k0Var, th);
                throw th2;
            }
        }
        z = false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // coil.decode.h
    public final Object a(kotlin.coroutines.d dVar) throws Throwable {
        BitmapFactoryDecoder$decode$1 bitmapFactoryDecoder$decode$1;
        kotlinx.coroutines.sync.f fVar;
        Throwable th;
        kotlinx.coroutines.sync.f fVar2;
        if (dVar instanceof BitmapFactoryDecoder$decode$1) {
            bitmapFactoryDecoder$decode$1 = (BitmapFactoryDecoder$decode$1) dVar;
            int i2 = bitmapFactoryDecoder$decode$1.f13123e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bitmapFactoryDecoder$decode$1.f13123e = i2 - Integer.MIN_VALUE;
            } else {
                bitmapFactoryDecoder$decode$1 = new BitmapFactoryDecoder$decode$1(this, (ContinuationImpl) dVar);
            }
        } else {
            bitmapFactoryDecoder$decode$1 = new BitmapFactoryDecoder$decode$1(this, (ContinuationImpl) dVar);
        }
        Object obj = bitmapFactoryDecoder$decode$1.f13121c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = bitmapFactoryDecoder$decode$1.f13123e;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                bitmapFactoryDecoder$decode$1.f13120a = this;
                fVar = this.f13127c;
                bitmapFactoryDecoder$decode$1.b = fVar;
                bitmapFactoryDecoder$decode$1.f13123e = 1;
                if (fVar.b(bitmapFactoryDecoder$decode$1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fVar2 = (kotlinx.coroutines.sync.f) bitmapFactoryDecoder$decode$1.f13120a;
                try {
                    kotlin.l.b(obj);
                    e eVar = (e) obj;
                    fVar2.f();
                    return eVar;
                } catch (Throwable th2) {
                    th = th2;
                    fVar2.f();
                    throw th;
                }
            }
            kotlinx.coroutines.sync.f fVar3 = bitmapFactoryDecoder$decode$1.b;
            d dVar2 = (d) bitmapFactoryDecoder$decode$1.f13120a;
            kotlin.l.b(obj);
            fVar = fVar3;
            this = dVar2;
            Function0<e> function0 = new Function0<e>() { // from class: coil.decode.BitmapFactoryDecoder$decode$2$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return d.b(this.b, new BitmapFactory.Options());
                }
            };
            bitmapFactoryDecoder$decode$1.f13120a = fVar;
            bitmapFactoryDecoder$decode$1.b = null;
            bitmapFactoryDecoder$decode$1.f13123e = 2;
            Object objF = kotlinx.coroutines.f.f(EmptyCoroutineContext.f87364a, function0, bitmapFactoryDecoder$decode$1);
            if (objF != coroutineSingletons) {
                kotlinx.coroutines.sync.f fVar4 = fVar;
                obj = objF;
                fVar2 = fVar4;
                e eVar2 = (e) obj;
                fVar2.f();
                return eVar2;
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            kotlinx.coroutines.sync.f fVar5 = fVar;
            th = th3;
            fVar2 = fVar5;
            fVar2.f();
            throw th;
        }
    }
}
