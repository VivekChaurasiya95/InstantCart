package androidx.activity;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Trace;
import android.view.ActionMode;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.camera.core.a1;
import androidx.camera.core.g1;
import androidx.camera.core.processing.SurfaceProcessorNode$Out;
import androidx.camera.core.processing.concurrent.DualSurfaceProcessorNode$Out;
import androidx.camera.core.q0;
import androidx.camera.core.t0;
import androidx.camera.core.x0;
import androidx.fragment.app.r1;
import com.appsflyer.internal.AFa1tSDK;
import com.appsflyer.internal.AFc1dSDK;
import com.appsflyer.internal.AFd1mSDK;
import com.google.mlkit.genai.common.GenAiException;
import java.io.ByteArrayInputStream;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f178a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o(Object obj, int i2) {
        this.f178a = i2;
        this.b = obj;
    }

    private final void a() {
        androidx.emoji2.text.r rVar = (androidx.emoji2.text.r) this.b;
        synchronized (rVar.f10590d) {
            try {
                if (rVar.f10594h == null) {
                    return;
                }
                try {
                    androidx.core.provider.h hVarC = rVar.c();
                    int i2 = hVarC.f9832f;
                    if (i2 == 2) {
                        synchronized (rVar.f10590d) {
                        }
                    }
                    if (i2 != 0) {
                        throw new RuntimeException("fetchFonts result is not OK. (" + i2 + ")");
                    }
                    try {
                        int i3 = androidx.core.os.l.f9807a;
                        Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        in.swiggy.android.commonsui.ui.fragment.e eVar = rVar.f10589c;
                        Context context = rVar.f10588a;
                        eVar.getClass();
                        Typeface typefaceA = androidx.core.graphics.h.a(context, new androidx.core.provider.h[]{hVarC}, 0);
                        MappedByteBuffer mappedByteBufferM = kotlin.jvm.internal.m.M(rVar.f10588a, hVarC.f9828a);
                        if (mappedByteBufferM == null || typefaceA == null) {
                            throw new RuntimeException("Unable to open file.");
                        }
                        try {
                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                            androidx.appcompat.view.f fVar = new androidx.appcompat.view.f(typefaceA, in.swiggy.android.dish.dishviewmodels.s.Z(mappedByteBufferM));
                            Trace.endSection();
                            Trace.endSection();
                            synchronized (rVar.f10590d) {
                                try {
                                    in.swiggy.android.discovery.viewmodels.l lVar = rVar.f10594h;
                                    if (lVar != null) {
                                        lVar.D(fVar);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            rVar.b();
                        } catch (Throwable th2) {
                            int i4 = androidx.core.os.l.f9807a;
                            Trace.endSection();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        int i5 = androidx.core.os.l.f9807a;
                        Trace.endSection();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    synchronized (rVar.f10590d) {
                        try {
                            in.swiggy.android.discovery.viewmodels.l lVar2 = rVar.f10594h;
                            if (lVar2 != null) {
                                lVar2.C(th4);
                            }
                            rVar.b();
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f178a) {
            case 0:
                p pVar = (p) this.b;
                Runnable runnable = pVar.b;
                if (runnable != null) {
                    runnable.run();
                    pVar.b = null;
                    return;
                }
                return;
            case 1:
                t.a((t) this.b);
                return;
            case 2:
                androidx.camera.camera2.internal.compat.a.o(((androidx.camera.camera2.internal.compat.q) this.b).b);
                return;
            case 3:
                androidx.camera.camera2.interop.c cVar = (androidx.camera.camera2.interop.c) this.b;
                androidx.concurrent.futures.j jVar = (androidx.concurrent.futures.j) cVar.f1288g;
                if (jVar != null) {
                    jVar.b(null);
                    cVar.f1288g = null;
                    return;
                }
                return;
            case 4:
                androidx.camera.core.o0 o0Var = (androidx.camera.core.o0) this.b;
                synchronized (o0Var.u) {
                    try {
                        o0Var.w = null;
                        x0 x0Var = o0Var.v;
                        if (x0Var != null) {
                            o0Var.v = null;
                            o0Var.f(x0Var);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            case 5:
                ((g1) this.b).p();
                return;
            case 6:
                androidx.camera.core.imagecapture.o oVar = (androidx.camera.core.imagecapture.o) ((androidx.camera.core.imagecapture.k) ((a1) this.b).b).f1365c;
                if (oVar != null) {
                    oVar.f1388g.b();
                    return;
                }
                return;
            case 7:
                q0 q0Var = ((androidx.camera.core.imagecapture.f) this.b).f1353c;
                if (q0Var != null) {
                    q0Var.onCaptureProcessProgressed(100);
                    return;
                }
                return;
            case 8:
                ((androidx.camera.camera2.internal.a0) this.b).a();
                return;
            case 9:
                ((androidx.camera.camera2.internal.b0) this.b).a();
                return;
            case 10:
                ((androidx.concurrent.futures.m) this.b).cancel(true);
                return;
            case 11:
                ((androidx.camera.core.processing.n) this.b).close();
                return;
            case 12:
                androidx.camera.core.processing.d dVar = (androidx.camera.core.processing.d) this.b;
                dVar.f1776j = true;
                dVar.c();
                return;
            case 13:
                SurfaceProcessorNode$Out surfaceProcessorNode$Out = (SurfaceProcessorNode$Out) ((org.jose4j.jwa.e) this.b).f90187d;
                if (surfaceProcessorNode$Out != null) {
                    Iterator<androidx.camera.core.processing.m> it = surfaceProcessorNode$Out.values().iterator();
                    while (it.hasNext()) {
                        it.next().b();
                    }
                    return;
                }
                return;
            case 14:
                androidx.camera.core.processing.concurrent.e eVar = (androidx.camera.core.processing.concurrent.e) this.b;
                eVar.f1757f = true;
                eVar.c();
                return;
            case 15:
                DualSurfaceProcessorNode$Out dualSurfaceProcessorNode$Out = (DualSurfaceProcessorNode$Out) ((androidx.camera.core.imagecapture.k) this.b).b;
                if (dualSurfaceProcessorNode$Out != null) {
                    Iterator<androidx.camera.core.processing.m> it2 = dualSurfaceProcessorNode$Out.values().iterator();
                    while (it2.hasNext()) {
                        it2.next().b();
                    }
                    return;
                }
                return;
            case 16:
                ((t0) this.b).d();
                return;
            case 17:
                ((androidx.camera.core.impl.i0) this.b).d();
                return;
            case 18:
                ActionMode actionMode = ((androidx.compose.foundation.text.contextmenu.internal.h) this.b).f4618h;
                if (actionMode != null) {
                    actionMode.finish();
                    return;
                }
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                androidx.compose.material.ripple.e.setRippleState$lambda$2((androidx.compose.material.ripple.e) this.b);
                return;
            case 20:
                androidx.core.view.insets.e eVar2 = ((androidx.core.view.insets.g) this.b).f9950a;
                ViewParent parent = eVar2.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(eVar2);
                    return;
                }
                return;
            case 21:
                a();
                return;
            case 22:
                r1.d(4, (ArrayList) this.b);
                return;
            case 23:
                ((AtomicBoolean) this.b).set(true);
                return;
            case 24:
                ((io.reactivex.disposables.b) this.b).dispose();
                return;
            case 25:
                com.airbnb.lottie.utils.k.b((ByteArrayInputStream) this.b);
                return;
            case 26:
                ((com.airbnb.lottie.d0) this.b).c();
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((com.amazon.android.apay.commonlibrary.commonlib.service.a) this.b).b.shutdown();
                return;
            case 28:
                AFa1tSDK.getRevenue((AFc1dSDK) this.b);
                return;
            default:
                ((AFd1mSDK) this.b).getMonetizationNetwork();
                return;
        }
    }
}
