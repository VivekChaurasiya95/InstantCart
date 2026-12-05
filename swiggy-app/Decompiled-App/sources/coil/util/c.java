package coil.util;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.appcompat.app.d0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import coil.size.Scale;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    /* JADX WARN: Code duplicated, block: B:30:0x0078  */
    /* JADX WARN: Code duplicated, block: B:38:0x008a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(Lifecycle lifecycle, ContinuationImpl continuationImpl) throws Throwable {
        Lifecycles$awaitStarted$1 lifecycles$awaitStarted$1;
        Lifecycle lifecycle2;
        Ref$ObjectRef ref$ObjectRef;
        Throwable th;
        LifecycleObserver lifecycleObserver;
        LifecycleObserver lifecycleObserver2;
        if (continuationImpl instanceof Lifecycles$awaitStarted$1) {
            lifecycles$awaitStarted$1 = (Lifecycles$awaitStarted$1) continuationImpl;
            int i2 = lifecycles$awaitStarted$1.f13415d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lifecycles$awaitStarted$1.f13415d = i2 - Integer.MIN_VALUE;
            } else {
                lifecycles$awaitStarted$1 = new Lifecycles$awaitStarted$1(continuationImpl);
            }
        } else {
            lifecycles$awaitStarted$1 = new Lifecycles$awaitStarted$1(continuationImpl);
        }
        Object obj = lifecycles$awaitStarted$1.f13414c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = lifecycles$awaitStarted$1.f13415d;
        if (i3 != 0) {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef = lifecycles$awaitStarted$1.b;
            lifecycle2 = lifecycles$awaitStarted$1.f13413a;
            try {
                kotlin.l.b(obj);
                lifecycleObserver2 = (LifecycleObserver) ref$ObjectRef.f87429a;
                if (lifecycleObserver2 != null) {
                    lifecycle2.removeObserver(lifecycleObserver2);
                }
                return Unit.f87273a;
            } catch (Throwable th2) {
                th = th2;
                lifecycleObserver = (LifecycleObserver) ref$ObjectRef.f87429a;
                if (lifecycleObserver != null) {
                    lifecycle2.removeObserver(lifecycleObserver);
                }
                throw th;
            }
        }
        kotlin.l.b(obj);
        if (lifecycle.getState().isAtLeast(Lifecycle.State.STARTED)) {
            return Unit.f87273a;
        }
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        try {
            lifecycles$awaitStarted$1.f13413a = lifecycle;
            lifecycles$awaitStarted$1.b = ref$ObjectRef2;
            lifecycles$awaitStarted$1.f13415d = 1;
            kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(lifecycles$awaitStarted$1));
            mVar.t();
            b bVar = new b(mVar, 0);
            ref$ObjectRef2.f87429a = bVar;
            lifecycle.addObserver(bVar);
            if (mVar.s() == coroutineSingletons) {
                return coroutineSingletons;
            }
            lifecycle2 = lifecycle;
            ref$ObjectRef = ref$ObjectRef2;
            lifecycleObserver2 = (LifecycleObserver) ref$ObjectRef.f87429a;
            if (lifecycleObserver2 != null) {
                lifecycle2.removeObserver(lifecycleObserver2);
            }
            return Unit.f87273a;
        } catch (Throwable th3) {
            lifecycle2 = lifecycle;
            ref$ObjectRef = ref$ObjectRef2;
            th = th3;
            lifecycleObserver = (LifecycleObserver) ref$ObjectRef.f87429a;
            if (lifecycleObserver != null) {
                lifecycle2.removeObserver(lifecycleObserver);
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        if (in.swiggy.android.discovery.b.s(r9, r1, kotlin.jvm.internal.Intrinsics.e(r7, r2) ? r0.getWidth() : coil.util.h.e(r7.f13400a, r8), kotlin.jvm.internal.Intrinsics.e(r7, r2) ? r0.getHeight() : coil.util.h.e(r7.b, r8), r8) == 1.0d) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap b(Drawable drawable, Bitmap.Config config, coil.size.f fVar, Scale scale, boolean z) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap3 = ((BitmapDrawable) drawable).getBitmap();
            if (bitmap3.getConfig() == ((config == null || d0.x(config)) ? Bitmap.Config.ARGB_8888 : config)) {
                if (!z) {
                    int width = bitmap3.getWidth();
                    int height = bitmap3.getHeight();
                    coil.size.f fVar2 = coil.size.f.f13399c;
                }
                return bitmap3;
            }
        }
        Drawable drawableMutate = drawable.mutate();
        Bitmap.Config[] configArr = h.f13422a;
        boolean z2 = drawableMutate instanceof BitmapDrawable;
        Integer numValueOf = null;
        BitmapDrawable bitmapDrawable = z2 ? (BitmapDrawable) drawableMutate : null;
        Integer numValueOf2 = (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) ? null : Integer.valueOf(bitmap.getWidth());
        int intrinsicWidth = numValueOf2 == null ? drawableMutate.getIntrinsicWidth() : numValueOf2.intValue();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = 512;
        }
        BitmapDrawable bitmapDrawable2 = z2 ? (BitmapDrawable) drawableMutate : null;
        if (bitmapDrawable2 != null && (bitmap2 = bitmapDrawable2.getBitmap()) != null) {
            numValueOf = Integer.valueOf(bitmap2.getHeight());
        }
        int intrinsicHeight = numValueOf == null ? drawableMutate.getIntrinsicHeight() : numValueOf.intValue();
        int i2 = intrinsicHeight > 0 ? intrinsicHeight : 512;
        coil.size.f fVar3 = coil.size.f.f13399c;
        double dS = in.swiggy.android.discovery.b.s(intrinsicWidth, i2, Intrinsics.e(fVar, fVar3) ? intrinsicWidth : h.e(fVar.f13400a, scale), Intrinsics.e(fVar, fVar3) ? i2 : h.e(fVar.b, scale), scale);
        int iA = kotlin.math.c.a(((double) intrinsicWidth) * dS);
        int iA2 = kotlin.math.c.a(dS * ((double) i2));
        if (config == null || d0.x(config)) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iA, iA2, config);
        bitmapCreateBitmap.getClass();
        Rect bounds = drawableMutate.getBounds();
        int i3 = bounds.left;
        int i4 = bounds.top;
        int i5 = bounds.right;
        int i6 = bounds.bottom;
        drawableMutate.setBounds(0, 0, iA, iA2);
        drawableMutate.draw(new Canvas(bitmapCreateBitmap));
        drawableMutate.setBounds(i3, i4, i5, i6);
        return bitmapCreateBitmap;
    }

    public static final List c(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? Collections.unmodifiableList(new ArrayList(list)) : Collections.singletonList(CollectionsKt.U(list));
        }
        return EmptyList.f87280a;
    }

    public static final Map d(Map map) {
        int size = map.size();
        if (size == 0) {
            return p0.c();
        }
        if (size != 1) {
            return Collections.unmodifiableMap(new LinkedHashMap(map));
        }
        Map.Entry entry = (Map.Entry) CollectionsKt.T(map.entrySet());
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }
}
