package in.swiggy.android.widget.lottie.compose;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import app.rive.runtime.kotlin.core.Loop;
import coil.request.s;
import coil.size.Scale;
import com.airbnb.lottie.model.layer.Layer$LayerType;
import com.facebook.appevents.iap.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.x;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes8.dex */
public abstract class i {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(Context context, String str, int i2, int i3, float f2, ContinuationImpl continuationImpl) {
        LottieDynamicValuesKt$loadLottieBitmap$1 lottieDynamicValuesKt$loadLottieBitmap$1;
        Drawable drawable;
        if (continuationImpl instanceof LottieDynamicValuesKt$loadLottieBitmap$1) {
            lottieDynamicValuesKt$loadLottieBitmap$1 = (LottieDynamicValuesKt$loadLottieBitmap$1) continuationImpl;
            int i4 = lottieDynamicValuesKt$loadLottieBitmap$1.f74717d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                lottieDynamicValuesKt$loadLottieBitmap$1.f74717d = i4 - Integer.MIN_VALUE;
            } else {
                lottieDynamicValuesKt$loadLottieBitmap$1 = new LottieDynamicValuesKt$loadLottieBitmap$1(continuationImpl);
            }
        } else {
            lottieDynamicValuesKt$loadLottieBitmap$1 = new LottieDynamicValuesKt$loadLottieBitmap$1(continuationImpl);
        }
        Object objC = lottieDynamicValuesKt$loadLottieBitmap$1.f74716c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = lottieDynamicValuesKt$loadLottieBitmap$1.f74717d;
        if (i5 == 0) {
            kotlin.l.b(objC);
            if (i2 > 0 && i3 > 0) {
                coil.request.i iVar = new coil.request.i(context);
                iVar.f13340c = str;
                iVar.j(i2, i3);
                iVar.w = Scale.FILL;
                iVar.n = Boolean.FALSE;
                if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    iVar.f13346i = coil.util.c.c(x.S(new coil.transform.a[]{new coil.transform.a(f2)}));
                }
                coil.request.k kVarB = iVar.b();
                coil.g gVarA = coil.a.a(context);
                lottieDynamicValuesKt$loadLottieBitmap$1.f74715a = i2;
                lottieDynamicValuesKt$loadLottieBitmap$1.b = i3;
                lottieDynamicValuesKt$loadLottieBitmap$1.f74717d = 1;
                objC = gVarA.c(kVarB, lottieDynamicValuesKt$loadLottieBitmap$1);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return null;
        }
        if (i5 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i3 = lottieDynamicValuesKt$loadLottieBitmap$1.b;
        i2 = lottieDynamicValuesKt$loadLottieBitmap$1.f74715a;
        kotlin.l.b(objC);
        s sVar = objC instanceof s ? (s) objC : null;
        if (sVar != null && (drawable = sVar.f13379a) != null) {
            return t.R(drawable, i2, i3, Bitmap.Config.ARGB_8888);
        }
        return null;
    }

    public static final Loop b(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1321248128) {
                if (iHashCode != -428309366) {
                    if (iHashCode == 3327652 && str.equals("loop")) {
                        return Loop.LOOP;
                    }
                } else if (str.equals("pingPong")) {
                    return Loop.PINGPONG;
                }
            } else if (str.equals("oneShot")) {
                return Loop.ONESHOT;
            }
        }
        return Loop.AUTO;
    }

    public static final void c(com.airbnb.lottie.j jVar, LinkedHashMap linkedHashMap, List list, List list2, int i2) {
        if (list == null || i2 > 8) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.airbnb.lottie.model.layer.f fVar = (com.airbnb.lottie.model.layer.f) it.next();
            String str = fVar.f14438c;
            String str2 = fVar.f14442g;
            ArrayList arrayListK0 = CollectionsKt.k0(str, list2);
            Layer$LayerType layer$LayerType = fVar.f14440e;
            int i3 = layer$LayerType == null ? -1 : h.f74782a[layer$LayerType.ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    c(jVar, linkedHashMap, str2 != null ? (List) jVar.f14291c.get(str2) : null, arrayListK0, 1 + i2);
                }
            } else if (str2 != null) {
                Object linkedHashSet = linkedHashMap.get(str2);
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    linkedHashMap.put(str2, linkedHashSet);
                }
                ((Set) linkedHashSet).add(arrayListK0);
            }
        }
    }
}
