package coil3.intercept;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import coil3.j;
import coil3.request.f;
import coil3.request.g;
import coil3.request.h;
import coil3.request.l;
import coil3.size.Precision;
import coil3.size.Scale;
import in.swiggy.android.listingkit.e;
import java.util.List;
import kotlin.collections.x;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    /* JADX WARN: Code duplicated, block: B:30:0x009f  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public static final a a(a aVar, f fVar, l lVar, coil3.f fVar2, ContinuationImpl continuationImpl) {
        EngineInterceptorKt$transform$1 engineInterceptorKt$transform$1;
        List list;
        int i2;
        boolean z;
        Bitmap bitmapI;
        int size;
        Bitmap bitmap;
        coil3.f fVar3;
        a aVar2 = aVar;
        f fVar4 = fVar;
        l lVar2 = lVar;
        if (continuationImpl instanceof EngineInterceptorKt$transform$1) {
            engineInterceptorKt$transform$1 = (EngineInterceptorKt$transform$1) continuationImpl;
            int i3 = engineInterceptorKt$transform$1.f13659i;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                engineInterceptorKt$transform$1.f13659i = i3 - Integer.MIN_VALUE;
            } else {
                engineInterceptorKt$transform$1 = new EngineInterceptorKt$transform$1(continuationImpl);
            }
        } else {
            engineInterceptorKt$transform$1 = new EngineInterceptorKt$transform$1(continuationImpl);
        }
        Object obj = engineInterceptorKt$transform$1.f13658h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = engineInterceptorKt$transform$1.f13659i;
        if (i4 == 0) {
            kotlin.l.b(obj);
            list = (List) in.swiggy.android.feature.home.bookinghud.f.u(fVar4, g.f13819a);
            if (list.isEmpty()) {
                return aVar2;
            }
            j jVar = aVar2.f13663a;
            boolean z2 = jVar instanceof coil3.a;
            if (!z2 && !((Boolean) in.swiggy.android.feature.home.bookinghud.f.u(fVar4, g.f13821d)).booleanValue()) {
                return aVar2;
            }
            i2 = 0;
            if (z2) {
                Bitmap bitmap2 = ((coil3.a) jVar).f13451a;
                Bitmap.Config config = bitmap2.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                if (x.u(coil3.util.l.f13891a, config)) {
                    bitmapI = bitmap2;
                } else {
                    Drawable drawableM = e.m(jVar, lVar2.f13830a.getResources());
                    Bitmap.Config config2 = (Bitmap.Config) in.swiggy.android.feature.home.bookinghud.f.v(lVar2, h.b);
                    coil3.size.f fVar5 = lVar2.b;
                    Scale scale = lVar2.f13831c;
                    coil3.size.f fVar6 = (coil3.size.f) in.swiggy.android.feature.home.bookinghud.f.v(lVar2, g.b);
                    if (lVar2.f13832d == Precision.INEXACT) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bitmapI = in.swiggy.android.swiggylynx.utils.f.i(drawableM, config2, fVar5, scale, fVar6, z);
                }
            } else {
                Drawable drawableM2 = e.m(jVar, lVar2.f13830a.getResources());
                Bitmap.Config config3 = (Bitmap.Config) in.swiggy.android.feature.home.bookinghud.f.v(lVar2, h.b);
                coil3.size.f fVar7 = lVar2.b;
                Scale scale2 = lVar2.f13831c;
                coil3.size.f fVar8 = (coil3.size.f) in.swiggy.android.feature.home.bookinghud.f.v(lVar2, g.b);
                if (lVar2.f13832d == Precision.INEXACT) {
                    z = true;
                } else {
                    z = false;
                }
                bitmapI = in.swiggy.android.swiggylynx.utils.f.i(drawableM2, config3, fVar7, scale2, fVar8, z);
            }
            fVar2.getClass();
            size = list.size();
            bitmap = bitmapI;
            fVar3 = fVar2;
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i5 = engineInterceptorKt$transform$1.f13657g;
            int i6 = engineInterceptorKt$transform$1.f13656f;
            List list2 = engineInterceptorKt$transform$1.f13655e;
            fVar3 = engineInterceptorKt$transform$1.f13654d;
            l lVar3 = engineInterceptorKt$transform$1.f13653c;
            f fVar9 = engineInterceptorKt$transform$1.b;
            a aVar3 = engineInterceptorKt$transform$1.f13652a;
            kotlin.l.b(obj);
            n.n(engineInterceptorKt$transform$1.getContext());
            size = i5;
            aVar2 = aVar3;
            bitmap = (Bitmap) obj;
            list = list2;
            lVar2 = lVar3;
            i2 = i6 + 1;
            fVar4 = fVar9;
        }
        if (i2 >= size) {
            fVar3.getClass();
            return new a(new coil3.a(bitmap), aVar2.b, aVar2.f13664c, aVar2.f13665d);
        }
        if (list.get(i2) != null) {
            defpackage.e.c();
            return null;
        }
        coil3.size.f fVar10 = lVar2.b;
        engineInterceptorKt$transform$1.f13652a = aVar2;
        engineInterceptorKt$transform$1.b = fVar4;
        engineInterceptorKt$transform$1.f13653c = lVar2;
        engineInterceptorKt$transform$1.f13654d = fVar3;
        engineInterceptorKt$transform$1.f13655e = list;
        engineInterceptorKt$transform$1.f13656f = i2;
        engineInterceptorKt$transform$1.f13657g = size;
        engineInterceptorKt$transform$1.f13659i = 1;
        throw null;
    }
}
