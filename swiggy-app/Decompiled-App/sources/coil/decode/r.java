package coil.decode;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import androidx.appcompat.app.d0;
import androidx.camera.camera2.internal.t2;
import coil.size.Scale;
import com.caverock.androidsvg.j2;
import com.caverock.androidsvg.q1;
import com.caverock.androidsvg.s0;
import java.io.IOException;
import kotlin.Pair;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f13144a;
    public final coil.request.n b;

    public r(m mVar, coil.request.n nVar) {
        this.f13144a = mVar;
        this.b = nVar;
    }

    @Override // coil.decode.h
    public final Object a(kotlin.coroutines.d dVar) {
        return kotlinx.coroutines.f.f(EmptyCoroutineContext.f87364a, new Function0<e>() { // from class: coil.decode.SvgDecoder$decode$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws IOException {
                float fD;
                float fC;
                Pair pair;
                int i2;
                int i3;
                float fMax;
                r rVar = this.b;
                m mVar = rVar.f13144a;
                coil.request.n nVar = rVar.b;
                BufferedSource bufferedSourceSource = mVar.source();
                try {
                    q1 q1VarF = new j2().f(bufferedSourceSource.v1());
                    bufferedSourceSource.close();
                    s0 s0Var = q1VarF.f15804a;
                    if (s0Var == null) {
                        com.google.gson.internal.c.t("SVG document is empty");
                        return null;
                    }
                    t2 t2Var = s0Var.o;
                    RectF rectFH = t2Var == null ? null : t2Var.h();
                    if (rectFH != null) {
                        fD = rectFH.width();
                        fC = rectFH.height();
                    } else {
                        fD = q1VarF.d();
                        fC = q1VarF.c();
                    }
                    Scale scale = nVar.f13366d;
                    coil.size.f fVar = nVar.f13365c;
                    if (Intrinsics.e(fVar, coil.size.f.f13399c)) {
                        pair = new Pair(Float.valueOf(fD > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? fD : 512.0f), Float.valueOf(fC > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? fC : 512.0f));
                    } else {
                        pair = new Pair(Float.valueOf(d0.Q(fVar.f13400a, scale)), Float.valueOf(d0.Q(fVar.b, scale)));
                    }
                    float fFloatValue = ((Number) pair.f87263a).floatValue();
                    float fFloatValue2 = ((Number) pair.b).floatValue();
                    if (fD <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || fC <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        int iB = kotlin.math.c.b(fFloatValue);
                        int iB2 = kotlin.math.c.b(fFloatValue2);
                        i2 = iB;
                        i3 = iB2;
                    } else {
                        float f2 = fFloatValue / fD;
                        float f3 = fFloatValue2 / fC;
                        int i4 = f.f13129a[nVar.f13366d.ordinal()];
                        if (i4 == 1) {
                            fMax = Math.max(f2, f3);
                        } else {
                            if (i4 != 2) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            fMax = Math.min(f2, f3);
                        }
                        i2 = (int) (fMax * fD);
                        i3 = (int) (fMax * fC);
                    }
                    if (rectFH == null && fD > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && fC > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        s0 s0Var2 = q1VarF.f15804a;
                        if (s0Var2 == null) {
                            com.google.gson.internal.c.t("SVG document is empty");
                            return null;
                        }
                        s0Var2.o = new t2(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fD, fC);
                    }
                    s0 s0Var3 = q1VarF.f15804a;
                    if (s0Var3 == null) {
                        com.google.gson.internal.c.t("SVG document is empty");
                        return null;
                    }
                    s0Var3.r = j2.t("100%");
                    s0 s0Var4 = q1VarF.f15804a;
                    if (s0Var4 == null) {
                        com.google.gson.internal.c.t("SVG document is empty");
                        return null;
                    }
                    s0Var4.s = j2.t("100%");
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, d0.R(nVar.b));
                    bitmapCreateBitmap.getClass();
                    q1VarF.f(new Canvas(bitmapCreateBitmap), null);
                    return new e(new BitmapDrawable(nVar.f13364a.getResources(), bitmapCreateBitmap), true);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        com.facebook.appevents.c.j(bufferedSourceSource, th);
                        throw th2;
                    }
                }
            }
        }, (ContinuationImpl) dVar);
    }
}
