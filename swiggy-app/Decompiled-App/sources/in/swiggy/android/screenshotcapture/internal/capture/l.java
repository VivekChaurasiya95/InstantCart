package in.swiggy.android.screenshotcapture.internal.capture;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Build;
import android.view.Window;
import androidx.work.impl.model.p;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.screenshotcapture.kit.FailureReason;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mxn_common.helpers.b f63051a;
    public final com.google.android.play.core.integrity.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f63052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f63053d;

    public l(in.swiggy.android.mxn_common.helpers.b bVar, com.google.android.play.core.integrity.d dVar) {
        in.swiggy.android.commons.utils.e eVar = in.swiggy.android.commons.utils.e.f31961a;
        this.f63051a = bVar;
        this.b = dVar;
        this.f63052c = LazyKt.lazy(new in.swiggy.android.pnrscan_kit.l(9));
        this.f63053d = LazyKt.lazy(new in.swiggy.android.nux.loginsignup.ui.otp.a(this, 19));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Window window, Bitmap bitmap, ContinuationImpl continuationImpl) {
        WindowFrameGrabber$copyViaPixelCopy$1 windowFrameGrabber$copyViaPixelCopy$1;
        if (continuationImpl instanceof WindowFrameGrabber$copyViaPixelCopy$1) {
            windowFrameGrabber$copyViaPixelCopy$1 = (WindowFrameGrabber$copyViaPixelCopy$1) continuationImpl;
            int i2 = windowFrameGrabber$copyViaPixelCopy$1.f63012c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                windowFrameGrabber$copyViaPixelCopy$1.f63012c = i2 - Integer.MIN_VALUE;
            } else {
                windowFrameGrabber$copyViaPixelCopy$1 = new WindowFrameGrabber$copyViaPixelCopy$1(this, continuationImpl);
            }
        } else {
            windowFrameGrabber$copyViaPixelCopy$1 = new WindowFrameGrabber$copyViaPixelCopy$1(this, continuationImpl);
        }
        Object objH = windowFrameGrabber$copyViaPixelCopy$1.f63011a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = windowFrameGrabber$copyViaPixelCopy$1.f63012c;
        if (i3 == 0) {
            kotlin.l.b(objH);
            WindowFrameGrabber$copyViaPixelCopy$2 windowFrameGrabber$copyViaPixelCopy$2 = new WindowFrameGrabber$copyViaPixelCopy$2(window, bitmap, this, null);
            windowFrameGrabber$copyViaPixelCopy$1.f63012c = 1;
            objH = f0.h(UIConstant.DOUBLE_CLICK_TIME_INTERVAL, windowFrameGrabber$copyViaPixelCopy$2, windowFrameGrabber$copyViaPixelCopy$1);
            if (objH == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objH);
        }
        Boolean bool = (Boolean) objH;
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:47:0x0110  */
    /* JADX WARN: Code duplicated, block: B:49:0x0128  */
    /* JADX WARN: Code duplicated, block: B:54:0x0163  */
    /* JADX WARN: Code duplicated, block: B:59:0x019a  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:67:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:77:0x021d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a1, code lost:
    
        if (r2 == r6) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0153, code lost:
    
        if (r2 == r6) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x018e, code lost:
    
        if (r2 == r6) goto L63;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x01c9 -> B:65:0x01d0). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Activity activity, int i2, ContinuationImpl continuationImpl) {
        WindowFrameGrabber$grab$1 windowFrameGrabber$grab$1;
        i iVar;
        Bitmap bitmap;
        Iterator it;
        j jVar;
        Bitmap bitmapCreateBitmap;
        boolean zBooleanValue;
        int i3;
        i iVar2;
        Iterator it2;
        Bitmap bitmap2;
        WindowFrameGrabber$grab$1 windowFrameGrabber$grab$2;
        j jVar2;
        kotlinx.coroutines.scheduling.e eVar;
        Bitmap bitmap3;
        i iVar3;
        WindowFrameGrabber$grab$2 windowFrameGrabber$grab$3;
        j jVar3;
        Bitmap bitmap4;
        Window window;
        l lVar = this;
        int i4 = i2;
        if (continuationImpl instanceof WindowFrameGrabber$grab$1) {
            windowFrameGrabber$grab$1 = (WindowFrameGrabber$grab$1) continuationImpl;
            int i5 = windowFrameGrabber$grab$1.f63025i;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                windowFrameGrabber$grab$1.f63025i = i5 - Integer.MIN_VALUE;
            } else {
                windowFrameGrabber$grab$1 = new WindowFrameGrabber$grab$1(lVar, continuationImpl);
            }
        } else {
            windowFrameGrabber$grab$1 = new WindowFrameGrabber$grab$1(lVar, continuationImpl);
        }
        Object objD = windowFrameGrabber$grab$1.f63023g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i6 = windowFrameGrabber$grab$1.f63025i;
        com.google.android.play.core.integrity.d dVar = lVar.b;
        int i7 = 2;
        if (i6 != 0) {
            if (i6 == 1) {
                i4 = windowFrameGrabber$grab$1.f63022f;
                kotlin.l.b(objD);
            } else {
                if (i6 == 2) {
                    i4 = windowFrameGrabber$grab$1.f63022f;
                    bitmapCreateBitmap = windowFrameGrabber$grab$1.f63021e;
                    jVar = windowFrameGrabber$grab$1.f63020d;
                    it = windowFrameGrabber$grab$1.f63019c;
                    bitmap = windowFrameGrabber$grab$1.b;
                    iVar = windowFrameGrabber$grab$1.f63018a;
                    kotlin.l.b(objD);
                    if (((Boolean) objD).booleanValue()) {
                        dVar.l("screenshot_pixel_copy", o0.b(new Pair("status", "pixel_copy")));
                        Iterator it3 = it;
                        i3 = i4;
                        iVar2 = iVar;
                        it2 = it3;
                        bitmap2 = bitmap;
                        zBooleanValue = true;
                        windowFrameGrabber$grab$2 = windowFrameGrabber$grab$1;
                        jVar2 = jVar;
                        if (!zBooleanValue) {
                            bitmapCreateBitmap.recycle();
                            bitmap2.recycle();
                            return new b(FailureReason.FRAME_GRAB_FAILED, null);
                        }
                        eVar = in.swiggy.android.commons.utils.e.f31963d;
                        bitmap3 = bitmapCreateBitmap;
                        iVar3 = iVar2;
                        windowFrameGrabber$grab$3 = new WindowFrameGrabber$grab$2(lVar, bitmap3, jVar2, iVar3, null);
                        windowFrameGrabber$grab$2.f63018a = iVar3;
                        windowFrameGrabber$grab$2.b = bitmap2;
                        windowFrameGrabber$grab$2.f63019c = it2;
                        windowFrameGrabber$grab$2.f63020d = jVar2;
                        windowFrameGrabber$grab$2.f63021e = bitmap3;
                        windowFrameGrabber$grab$2.f63022f = i3;
                        windowFrameGrabber$grab$2.f63025i = 5;
                        if (n.D(eVar, windowFrameGrabber$grab$3, windowFrameGrabber$grab$2) != coroutineSingletons) {
                            jVar3 = jVar2;
                            i4 = i3;
                            windowFrameGrabber$grab$1 = windowFrameGrabber$grab$2;
                            it = it2;
                            bitmap = bitmap2;
                            iVar = iVar3;
                            bitmap4 = bitmap3;
                        }
                    } else {
                        dVar.l("screenshot_pixel_copy", o0.b(new Pair("status", "software_fallback")));
                        float f2 = iVar.f63038a;
                        windowFrameGrabber$grab$1.f63018a = iVar;
                        windowFrameGrabber$grab$1.b = bitmap;
                        windowFrameGrabber$grab$1.f63019c = it;
                        windowFrameGrabber$grab$1.f63020d = jVar;
                        windowFrameGrabber$grab$1.f63021e = bitmapCreateBitmap;
                        windowFrameGrabber$grab$1.f63022f = i4;
                        windowFrameGrabber$grab$1.f63025i = 3;
                        objD = n.D(in.swiggy.android.commons.utils.e.b, new WindowFrameGrabber$copyViaSoftwareCanvas$2(bitmapCreateBitmap, f2, jVar, null), windowFrameGrabber$grab$1);
                    }
                    return coroutineSingletons;
                }
                if (i6 == 3) {
                    i4 = windowFrameGrabber$grab$1.f63022f;
                    bitmapCreateBitmap = windowFrameGrabber$grab$1.f63021e;
                    jVar = windowFrameGrabber$grab$1.f63020d;
                    it = windowFrameGrabber$grab$1.f63019c;
                    bitmap = windowFrameGrabber$grab$1.b;
                    iVar = windowFrameGrabber$grab$1.f63018a;
                    kotlin.l.b(objD);
                    zBooleanValue = ((Boolean) objD).booleanValue();
                    Iterator it4 = it;
                    i3 = i4;
                    iVar2 = iVar;
                    it2 = it4;
                    bitmap2 = bitmap;
                    windowFrameGrabber$grab$2 = windowFrameGrabber$grab$1;
                    jVar2 = jVar;
                    if (!zBooleanValue) {
                        bitmapCreateBitmap.recycle();
                        bitmap2.recycle();
                        return new b(FailureReason.FRAME_GRAB_FAILED, null);
                    }
                    eVar = in.swiggy.android.commons.utils.e.f31963d;
                    bitmap3 = bitmapCreateBitmap;
                    iVar3 = iVar2;
                    windowFrameGrabber$grab$3 = new WindowFrameGrabber$grab$2(lVar, bitmap3, jVar2, iVar3, null);
                    windowFrameGrabber$grab$2.f63018a = iVar3;
                    windowFrameGrabber$grab$2.b = bitmap2;
                    windowFrameGrabber$grab$2.f63019c = it2;
                    windowFrameGrabber$grab$2.f63020d = jVar2;
                    windowFrameGrabber$grab$2.f63021e = bitmap3;
                    windowFrameGrabber$grab$2.f63022f = i3;
                    windowFrameGrabber$grab$2.f63025i = 5;
                    if (n.D(eVar, windowFrameGrabber$grab$3, windowFrameGrabber$grab$2) != coroutineSingletons) {
                        jVar3 = jVar2;
                        i4 = i3;
                        windowFrameGrabber$grab$1 = windowFrameGrabber$grab$2;
                        it = it2;
                        bitmap = bitmap2;
                        iVar = iVar3;
                        bitmap4 = bitmap3;
                    }
                    return coroutineSingletons;
                }
                if (i6 == 4) {
                    i4 = windowFrameGrabber$grab$1.f63022f;
                    bitmapCreateBitmap = windowFrameGrabber$grab$1.f63021e;
                    jVar = windowFrameGrabber$grab$1.f63020d;
                    it = windowFrameGrabber$grab$1.f63019c;
                    bitmap = windowFrameGrabber$grab$1.b;
                    iVar = windowFrameGrabber$grab$1.f63018a;
                    kotlin.l.b(objD);
                    zBooleanValue = ((Boolean) objD).booleanValue();
                    Iterator it5 = it;
                    i3 = i4;
                    iVar2 = iVar;
                    it2 = it5;
                    bitmap2 = bitmap;
                    windowFrameGrabber$grab$2 = windowFrameGrabber$grab$1;
                    jVar2 = jVar;
                    if (!zBooleanValue) {
                        bitmapCreateBitmap.recycle();
                        bitmap2.recycle();
                        return new b(FailureReason.FRAME_GRAB_FAILED, null);
                    }
                    eVar = in.swiggy.android.commons.utils.e.f31963d;
                    bitmap3 = bitmapCreateBitmap;
                    iVar3 = iVar2;
                    windowFrameGrabber$grab$3 = new WindowFrameGrabber$grab$2(lVar, bitmap3, jVar2, iVar3, null);
                    windowFrameGrabber$grab$2.f63018a = iVar3;
                    windowFrameGrabber$grab$2.b = bitmap2;
                    windowFrameGrabber$grab$2.f63019c = it2;
                    windowFrameGrabber$grab$2.f63020d = jVar2;
                    windowFrameGrabber$grab$2.f63021e = bitmap3;
                    windowFrameGrabber$grab$2.f63022f = i3;
                    windowFrameGrabber$grab$2.f63025i = 5;
                    if (n.D(eVar, windowFrameGrabber$grab$3, windowFrameGrabber$grab$2) != coroutineSingletons) {
                        jVar3 = jVar2;
                        i4 = i3;
                        windowFrameGrabber$grab$1 = windowFrameGrabber$grab$2;
                        it = it2;
                        bitmap = bitmap2;
                        iVar = iVar3;
                        bitmap4 = bitmap3;
                    }
                    return coroutineSingletons;
                }
                if (i6 != 5) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i4 = windowFrameGrabber$grab$1.f63022f;
                bitmap4 = windowFrameGrabber$grab$1.f63021e;
                jVar3 = windowFrameGrabber$grab$1.f63020d;
                it = windowFrameGrabber$grab$1.f63019c;
                bitmap = windowFrameGrabber$grab$1.b;
                iVar = windowFrameGrabber$grab$1.f63018a;
                kotlin.l.b(objD);
            }
            if (jVar3.f63049h > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                new Canvas(bitmap).drawColor(Color.argb((int) (jVar3.f63049h * 255.0f), 0, 0, 0));
            }
            new Canvas(bitmap).drawBitmap(bitmap4, jVar3.f63046e, jVar3.f63047f, (Paint) null);
            bitmap4.recycle();
            i7 = 2;
            lVar = this;
            if (!it.hasNext()) {
                return new c(bitmap, iVar.f63040d, iVar.f63041e);
            }
            try {
                jVar = (j) it.next();
                bitmapCreateBitmap = Bitmap.createBitmap(jVar.f63044c, jVar.f63045d, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                window = jVar.f63043a;
                if (window != null || Build.VERSION.SDK_INT < 26) {
                    dVar.l("screenshot_pixel_copy", o0.b(new Pair("status", "software_only_root")));
                    windowFrameGrabber$grab$1.f63018a = iVar;
                    windowFrameGrabber$grab$1.b = bitmap;
                    windowFrameGrabber$grab$1.f63019c = it;
                    windowFrameGrabber$grab$1.f63020d = jVar;
                    windowFrameGrabber$grab$1.f63021e = bitmapCreateBitmap;
                    windowFrameGrabber$grab$1.f63022f = i4;
                    windowFrameGrabber$grab$1.f63025i = 4;
                    objD = n.D(in.swiggy.android.commons.utils.e.b, new WindowFrameGrabber$copyViaSoftwareCanvas$2(bitmapCreateBitmap, 1.0f, jVar, null), windowFrameGrabber$grab$1);
                } else {
                    windowFrameGrabber$grab$1.f63018a = iVar;
                    windowFrameGrabber$grab$1.b = bitmap;
                    windowFrameGrabber$grab$1.f63019c = it;
                    windowFrameGrabber$grab$1.f63020d = jVar;
                    windowFrameGrabber$grab$1.f63021e = bitmapCreateBitmap;
                    windowFrameGrabber$grab$1.f63022f = i4;
                    windowFrameGrabber$grab$1.f63025i = i7;
                    objD = lVar.a(window, bitmapCreateBitmap, windowFrameGrabber$grab$1);
                    if (objD != coroutineSingletons) {
                        if (((Boolean) objD).booleanValue()) {
                            dVar.l("screenshot_pixel_copy", o0.b(new Pair("status", "pixel_copy")));
                            Iterator it6 = it;
                            i3 = i4;
                            iVar2 = iVar;
                            it2 = it6;
                            bitmap2 = bitmap;
                            zBooleanValue = true;
                            windowFrameGrabber$grab$2 = windowFrameGrabber$grab$1;
                            jVar2 = jVar;
                            if (!zBooleanValue) {
                                bitmapCreateBitmap.recycle();
                                bitmap2.recycle();
                                return new b(FailureReason.FRAME_GRAB_FAILED, null);
                            }
                            eVar = in.swiggy.android.commons.utils.e.f31963d;
                            bitmap3 = bitmapCreateBitmap;
                            iVar3 = iVar2;
                            windowFrameGrabber$grab$3 = new WindowFrameGrabber$grab$2(lVar, bitmap3, jVar2, iVar3, null);
                            windowFrameGrabber$grab$2.f63018a = iVar3;
                            windowFrameGrabber$grab$2.b = bitmap2;
                            windowFrameGrabber$grab$2.f63019c = it2;
                            windowFrameGrabber$grab$2.f63020d = jVar2;
                            windowFrameGrabber$grab$2.f63021e = bitmap3;
                            windowFrameGrabber$grab$2.f63022f = i3;
                            windowFrameGrabber$grab$2.f63025i = 5;
                            if (n.D(eVar, windowFrameGrabber$grab$3, windowFrameGrabber$grab$2) != coroutineSingletons) {
                                jVar3 = jVar2;
                                i4 = i3;
                                windowFrameGrabber$grab$1 = windowFrameGrabber$grab$2;
                                it = it2;
                                bitmap = bitmap2;
                                iVar = iVar3;
                                bitmap4 = bitmap3;
                                if (jVar3.f63049h > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    new Canvas(bitmap).drawColor(Color.argb((int) (jVar3.f63049h * 255.0f), 0, 0, 0));
                                }
                                new Canvas(bitmap).drawBitmap(bitmap4, jVar3.f63046e, jVar3.f63047f, (Paint) null);
                                bitmap4.recycle();
                                i7 = 2;
                                lVar = this;
                                if (!it.hasNext()) {
                                    return new c(bitmap, iVar.f63040d, iVar.f63041e);
                                }
                                jVar = (j) it.next();
                                bitmapCreateBitmap = Bitmap.createBitmap(jVar.f63044c, jVar.f63045d, Bitmap.Config.ARGB_8888);
                                bitmapCreateBitmap.getClass();
                                window = jVar.f63043a;
                                if (window != null) {
                                    dVar.l("screenshot_pixel_copy", o0.b(new Pair("status", "software_only_root")));
                                    windowFrameGrabber$grab$1.f63018a = iVar;
                                    windowFrameGrabber$grab$1.b = bitmap;
                                    windowFrameGrabber$grab$1.f63019c = it;
                                    windowFrameGrabber$grab$1.f63020d = jVar;
                                    windowFrameGrabber$grab$1.f63021e = bitmapCreateBitmap;
                                    windowFrameGrabber$grab$1.f63022f = i4;
                                    windowFrameGrabber$grab$1.f63025i = 4;
                                    objD = n.D(in.swiggy.android.commons.utils.e.b, new WindowFrameGrabber$copyViaSoftwareCanvas$2(bitmapCreateBitmap, 1.0f, jVar, null), windowFrameGrabber$grab$1);
                                } else {
                                    dVar.l("screenshot_pixel_copy", o0.b(new Pair("status", "software_only_root")));
                                    windowFrameGrabber$grab$1.f63018a = iVar;
                                    windowFrameGrabber$grab$1.b = bitmap;
                                    windowFrameGrabber$grab$1.f63019c = it;
                                    windowFrameGrabber$grab$1.f63020d = jVar;
                                    windowFrameGrabber$grab$1.f63021e = bitmapCreateBitmap;
                                    windowFrameGrabber$grab$1.f63022f = i4;
                                    windowFrameGrabber$grab$1.f63025i = 4;
                                    objD = n.D(in.swiggy.android.commons.utils.e.b, new WindowFrameGrabber$copyViaSoftwareCanvas$2(bitmapCreateBitmap, 1.0f, jVar, null), windowFrameGrabber$grab$1);
                                }
                            }
                        } else {
                            dVar.l("screenshot_pixel_copy", o0.b(new Pair("status", "software_fallback")));
                            float f3 = iVar.f63038a;
                            windowFrameGrabber$grab$1.f63018a = iVar;
                            windowFrameGrabber$grab$1.b = bitmap;
                            windowFrameGrabber$grab$1.f63019c = it;
                            windowFrameGrabber$grab$1.f63020d = jVar;
                            windowFrameGrabber$grab$1.f63021e = bitmapCreateBitmap;
                            windowFrameGrabber$grab$1.f63022f = i4;
                            windowFrameGrabber$grab$1.f63025i = 3;
                            objD = n.D(in.swiggy.android.commons.utils.e.b, new WindowFrameGrabber$copyViaSoftwareCanvas$2(bitmapCreateBitmap, f3, jVar, null), windowFrameGrabber$grab$1);
                        }
                    }
                }
                return coroutineSingletons;
            } catch (Exception e2) {
                bitmap.recycle();
                return new b(FailureReason.UNKNOWN, e2);
            } catch (OutOfMemoryError e3) {
                bitmap.recycle();
                return new b(FailureReason.OUT_OF_MEMORY, e3);
            }
        }
        kotlin.l.b(objD);
        kotlinx.coroutines.android.d dVar2 = in.swiggy.android.commons.utils.e.b;
        WindowFrameGrabber$grab$prepared$outcome$1 windowFrameGrabber$grab$prepared$outcome$1 = new WindowFrameGrabber$grab$prepared$outcome$1(lVar, activity, i4, null);
        windowFrameGrabber$grab$1.f63022f = i4;
        windowFrameGrabber$grab$1.f63025i = 1;
        objD = n.D(dVar2, windowFrameGrabber$grab$prepared$outcome$1, windowFrameGrabber$grab$1);
        h hVar = (h) objD;
        if (hVar instanceof g) {
            return ((g) hVar).f63037a;
        }
        if (!(hVar instanceof f)) {
            p.j();
            return null;
        }
        i iVar4 = ((f) hVar).f63036a;
        try {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iVar4.b, iVar4.f63039c, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap2.getClass();
            iVar = iVar4;
            bitmap = bitmapCreateBitmap2;
            it = iVar4.f63042f.iterator();
            if (!it.hasNext()) {
                return new c(bitmap, iVar.f63040d, iVar.f63041e);
            }
            jVar = (j) it.next();
            bitmapCreateBitmap = Bitmap.createBitmap(jVar.f63044c, jVar.f63045d, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.getClass();
            window = jVar.f63043a;
            if (window != null) {
                dVar.l("screenshot_pixel_copy", o0.b(new Pair("status", "software_only_root")));
                windowFrameGrabber$grab$1.f63018a = iVar;
                windowFrameGrabber$grab$1.b = bitmap;
                windowFrameGrabber$grab$1.f63019c = it;
                windowFrameGrabber$grab$1.f63020d = jVar;
                windowFrameGrabber$grab$1.f63021e = bitmapCreateBitmap;
                windowFrameGrabber$grab$1.f63022f = i4;
                windowFrameGrabber$grab$1.f63025i = 4;
                objD = n.D(in.swiggy.android.commons.utils.e.b, new WindowFrameGrabber$copyViaSoftwareCanvas$2(bitmapCreateBitmap, 1.0f, jVar, null), windowFrameGrabber$grab$1);
            } else {
                dVar.l("screenshot_pixel_copy", o0.b(new Pair("status", "software_only_root")));
                windowFrameGrabber$grab$1.f63018a = iVar;
                windowFrameGrabber$grab$1.b = bitmap;
                windowFrameGrabber$grab$1.f63019c = it;
                windowFrameGrabber$grab$1.f63020d = jVar;
                windowFrameGrabber$grab$1.f63021e = bitmapCreateBitmap;
                windowFrameGrabber$grab$1.f63022f = i4;
                windowFrameGrabber$grab$1.f63025i = 4;
                objD = n.D(in.swiggy.android.commons.utils.e.b, new WindowFrameGrabber$copyViaSoftwareCanvas$2(bitmapCreateBitmap, 1.0f, jVar, null), windowFrameGrabber$grab$1);
            }
            return coroutineSingletons;
        } catch (Exception e4) {
            return new b(FailureReason.UNKNOWN, e4);
        } catch (OutOfMemoryError e5) {
            return new b(FailureReason.OUT_OF_MEMORY, e5);
        }
    }
}
