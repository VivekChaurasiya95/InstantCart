package com.mixpanel.android.sessionreplay.tracking;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.mixpanel.android.sessionreplay.logging.LogLevel;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f23808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy f23809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy f23810e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f23811a;
    public volatile boolean b;

    static {
        g gVar = new g();
        gVar.b = true;
        f23808c = gVar;
        f23809d = LazyKt.lazy(new androidx.navigationevent.compose.c(14));
        f23810e = LazyKt.lazy(new androidx.navigationevent.compose.c(15));
    }

    public static byte[] d(g gVar, Bitmap bitmap) throws JSONException {
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        gVar.getClass();
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(compressFormat, 80, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e2) {
            ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, w.k("Failed to compress image: ", e2.getMessage()));
            com.mixpanel.android.sessionreplay.utils.a aVar = com.mixpanel.android.sessionreplay.utils.b.f23823a;
            JSONObject jSONObject = new JSONObject();
            String message = e2.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            jSONObject.put("Error", message);
            com.mixpanel.android.sessionreplay.utils.a.a(aVar, "[SR] Warn: JPEG Compression Failed", jSONObject);
            return new byte[0];
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0090, code lost:
    
        if (r8 == r1) goto L39;
     */
    /* JADX WARN: Type inference failed for: r5v2, types: [byte[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable a(View view, ContinuationImpl continuationImpl) {
        ScreenRecorder$captureScreenshot$1 screenRecorder$captureScreenshot$1;
        a aVar;
        Exception e2;
        Bitmap bitmap;
        if (continuationImpl instanceof ScreenRecorder$captureScreenshot$1) {
            screenRecorder$captureScreenshot$1 = (ScreenRecorder$captureScreenshot$1) continuationImpl;
            int i2 = screenRecorder$captureScreenshot$1.f23780e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                screenRecorder$captureScreenshot$1.f23780e = i2 - Integer.MIN_VALUE;
            } else {
                screenRecorder$captureScreenshot$1 = new ScreenRecorder$captureScreenshot$1(this, continuationImpl);
            }
        } else {
            screenRecorder$captureScreenshot$1 = new ScreenRecorder$captureScreenshot$1(this, continuationImpl);
        }
        Object objE = screenRecorder$captureScreenshot$1.f23778c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = screenRecorder$captureScreenshot$1.f23780e;
        if (i3 != 0) {
            if (i3 == 1) {
                a aVar2 = screenRecorder$captureScreenshot$1.b;
                g gVar = screenRecorder$captureScreenshot$1.f23777a;
                try {
                    l.b(objE);
                    aVar = aVar2;
                    this = gVar;
                } catch (Exception e3) {
                    e2 = e3;
                    aVar = aVar2;
                    this = gVar;
                    ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                    com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, w.k("Failed to capture screenshot: ", e2.getMessage()));
                    bitmap = null;
                }
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objE);
            }
            return (byte[]) objE;
        }
        l.b(objE);
        Context context = view.getContext();
        context.getClass();
        synchronized (this) {
            aVar = this.f23811a;
            if (aVar == null) {
                aVar = new a(context);
                this.f23811a = aVar;
            }
        }
        try {
            screenRecorder$captureScreenshot$1.f23777a = this;
            screenRecorder$captureScreenshot$1.b = aVar;
            screenRecorder$captureScreenshot$1.f23780e = 1;
            objE = e(view, aVar, screenRecorder$captureScreenshot$1);
            if (objE == coroutineSingletons) {
            }
        } catch (Exception e4) {
            e2 = e4;
            ArrayList arrayList2 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, w.k("Failed to capture screenshot: ", e2.getMessage()));
            bitmap = null;
        }
        return coroutineSingletons;
        bitmap = (Bitmap) objE;
        if (bitmap == null) {
            return null;
        }
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        ScreenRecorder$captureScreenshot$2$1 screenRecorder$captureScreenshot$2$1 = new ScreenRecorder$captureScreenshot$2$1(this, bitmap, aVar, null);
        screenRecorder$captureScreenshot$1.f23777a = null;
        screenRecorder$captureScreenshot$1.b = null;
        screenRecorder$captureScreenshot$1.f23780e = 2;
        objE = n.D(eVar, screenRecorder$captureScreenshot$2$1, screenRecorder$captureScreenshot$1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(View view, d dVar, a aVar, ContinuationImpl continuationImpl) {
        ScreenRecorder$captureUsingPixelCopy$1 screenRecorder$captureUsingPixelCopy$1;
        Bitmap bitmapA;
        if (continuationImpl instanceof ScreenRecorder$captureUsingPixelCopy$1) {
            screenRecorder$captureUsingPixelCopy$1 = (ScreenRecorder$captureUsingPixelCopy$1) continuationImpl;
            int i2 = screenRecorder$captureUsingPixelCopy$1.f23786e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                screenRecorder$captureUsingPixelCopy$1.f23786e = i2 - Integer.MIN_VALUE;
            } else {
                screenRecorder$captureUsingPixelCopy$1 = new ScreenRecorder$captureUsingPixelCopy$1(this, continuationImpl);
            }
        } else {
            screenRecorder$captureUsingPixelCopy$1 = new ScreenRecorder$captureUsingPixelCopy$1(this, continuationImpl);
        }
        Object objH = screenRecorder$captureUsingPixelCopy$1.f23784c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = screenRecorder$captureUsingPixelCopy$1.f23786e;
        if (i3 == 0) {
            l.b(objH);
            Window windowA = curtains.h.a(view);
            if (windowA == null) {
                ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, "PixelCopy failed: view has no associated Window");
                return null;
            }
            bitmapA = aVar.a(dVar.f23803a, dVar.b);
            if (bitmapA == null) {
                return null;
            }
            ScreenRecorder$captureUsingPixelCopy$2 screenRecorder$captureUsingPixelCopy$2 = new ScreenRecorder$captureUsingPixelCopy$2(windowA, bitmapA, dVar, null);
            screenRecorder$captureUsingPixelCopy$1.f23783a = aVar;
            screenRecorder$captureUsingPixelCopy$1.b = bitmapA;
            screenRecorder$captureUsingPixelCopy$1.f23786e = 1;
            objH = f0.h(300L, screenRecorder$captureUsingPixelCopy$2, screenRecorder$captureUsingPixelCopy$1);
            if (objH == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bitmapA = screenRecorder$captureUsingPixelCopy$1.b;
            aVar = screenRecorder$captureUsingPixelCopy$1.f23783a;
            l.b(objH);
        }
        e eVar = (e) objH;
        if (eVar != null) {
            return eVar;
        }
        ArrayList arrayList2 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
        com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, "PixelCopy failed or timed out");
        aVar.c(bitmapA);
        return null;
    }

    public final void c() {
        synchronized (this) {
            try {
                a aVar = this.f23811a;
                if (aVar != null) {
                    aVar.b();
                }
                this.f23811a = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
        com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.INFO, "Bitmap pool cleared");
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0167 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object e(View view, a aVar, ContinuationImpl continuationImpl) throws JSONException {
        ScreenRecorder$renderViewHierarchyAsImage$1 screenRecorder$renderViewHierarchyAsImage$1;
        com.mixpanel.android.sessionreplay.sensitive_views.d dVarB;
        d dVar;
        g gVar = this;
        View view2 = view;
        a aVar2 = aVar;
        if (continuationImpl instanceof ScreenRecorder$renderViewHierarchyAsImage$1) {
            screenRecorder$renderViewHierarchyAsImage$1 = (ScreenRecorder$renderViewHierarchyAsImage$1) continuationImpl;
            int i2 = screenRecorder$renderViewHierarchyAsImage$1.f23795g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                screenRecorder$renderViewHierarchyAsImage$1.f23795g = i2 - Integer.MIN_VALUE;
            } else {
                screenRecorder$renderViewHierarchyAsImage$1 = new ScreenRecorder$renderViewHierarchyAsImage$1(gVar, continuationImpl);
            }
        } else {
            screenRecorder$renderViewHierarchyAsImage$1 = new ScreenRecorder$renderViewHierarchyAsImage$1(gVar, continuationImpl);
        }
        Object eVar = screenRecorder$renderViewHierarchyAsImage$1.f23793e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = screenRecorder$renderViewHierarchyAsImage$1.f23795g;
        Bitmap bitmap = null;
        if (i3 == 0) {
            l.b(eVar);
            gVar.b = false;
            dVarB = com.mixpanel.android.sessionreplay.sensitive_views.c.b(view2);
            if (dVarB.b) {
                ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.INFO, "Skipping capture during screen transition");
                return null;
            }
            screenRecorder$renderViewHierarchyAsImage$1.f23790a = gVar;
            screenRecorder$renderViewHierarchyAsImage$1.b = view2;
            screenRecorder$renderViewHierarchyAsImage$1.f23791c = aVar2;
            screenRecorder$renderViewHierarchyAsImage$1.f23792d = dVarB;
            screenRecorder$renderViewHierarchyAsImage$1.f23795g = 1;
            if (view2.getWidth() <= 0 || view2.getHeight() <= 0) {
                bitmap = null;
                ArrayList arrayList2 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, w.g(view2.getWidth(), view2.getHeight(), "Invalid view dimensions: ", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR));
            } else if (view2.isAttachedToWindow()) {
                float f2 = view2.getContext().getResources().getDisplayMetrics().density;
                Float fValueOf = Float.valueOf(f2);
                if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fValueOf = null;
                }
                float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 1.0f;
                int width = (int) (view2.getWidth() / fFloatValue);
                int height = (int) (view2.getHeight() / fFloatValue);
                if (width <= 0 || height <= 0) {
                    ArrayList arrayList3 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                    int width2 = view2.getWidth();
                    int height2 = view2.getHeight();
                    StringBuilder sbU = w.u("Invalid scaled dimensions: scaledWidth=", ", scaledHeight=", width, height, " (view: ");
                    androidx.camera.camera2.internal.l.B(width2, height2, ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, ", density=", sbU);
                    com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, androidx.activity.a.h(fFloatValue, "), using original dimensions", sbU));
                    dVar = new d(1.0f, view2.getWidth(), view2.getHeight());
                } else {
                    dVar = new d(1.0f / fFloatValue, width, height);
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    eVar = gVar.b(view2, dVar, aVar2, screenRecorder$renderViewHierarchyAsImage$1);
                } else {
                    Bitmap bitmapA = aVar2.a(dVar.f23803a, dVar.b);
                    if (bitmapA != null) {
                        try {
                            Canvas canvas = new Canvas(bitmapA);
                            float f3 = dVar.f23804c;
                            canvas.scale(f3, f3);
                            view2.draw(canvas);
                            eVar = new e(bitmapA, dVar);
                        } catch (Exception e2) {
                            ArrayList arrayList4 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, w.n("Software capture failed: [", e2.getClass().getSimpleName(), "] ", e2.getMessage()));
                            aVar2.c(bitmapA);
                            eVar = bitmap;
                        }
                    }
                }
                if (eVar == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                ArrayList arrayList5 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, "View is not attached to window — cannot capture");
                bitmap = null;
            }
            eVar = bitmap;
            if (eVar == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            com.mixpanel.android.sessionreplay.sensitive_views.d dVar2 = screenRecorder$renderViewHierarchyAsImage$1.f23792d;
            a aVar3 = screenRecorder$renderViewHierarchyAsImage$1.f23791c;
            View view3 = screenRecorder$renderViewHierarchyAsImage$1.b;
            g gVar2 = screenRecorder$renderViewHierarchyAsImage$1.f23790a;
            l.b(eVar);
            aVar2 = aVar3;
            view2 = view3;
            dVarB = dVar2;
            gVar = gVar2;
            bitmap = null;
        }
        e eVar2 = (e) eVar;
        Bitmap bitmap2 = eVar2 != null ? eVar2.f23805a : bitmap;
        try {
            if (bitmap2 == null) {
                throw new IllegalStateException("createBitmapFromView returned null");
            }
            if (!dVarB.f23736a.isEmpty()) {
                if (gVar.b) {
                    if (!Intrinsics.e(dVarB.f23736a, com.mixpanel.android.sessionreplay.sensitive_views.c.b(view2).f23736a)) {
                        ArrayList arrayList6 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                        com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, "Bounds changed during capture, discarding screenshot");
                        aVar2.c(bitmap2);
                        return bitmap;
                    }
                }
                Canvas canvas2 = new Canvas(bitmap2);
                float f4 = eVar2.b.f23804c;
                canvas2.scale(f4, f4);
                LinkedHashSet linkedHashSet = com.mixpanel.android.sessionreplay.sensitive_views.c.f23729a;
                Set set = dVarB.f23736a;
                set.getClass();
                if (view2 != null) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        canvas2.drawRect((Rect) it.next(), com.mixpanel.android.sessionreplay.sensitive_views.c.f23730c);
                    }
                }
            }
            return bitmap2;
        } catch (Exception e3) {
            if (bitmap2 != null) {
                aVar2.c(bitmap2);
            }
            ArrayList arrayList7 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, w.k("Failed to render view as image: ", e3.getMessage()));
            com.mixpanel.android.sessionreplay.utils.a aVar4 = com.mixpanel.android.sessionreplay.utils.b.f23823a;
            JSONObject jSONObject = new JSONObject();
            String message = e3.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            jSONObject.put("Error", message);
            com.mixpanel.android.sessionreplay.utils.a.a(aVar4, "[SR] Warn: Window Render Failed", jSONObject);
            return bitmap;
        }
    }
}
