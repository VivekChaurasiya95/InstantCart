package androidx.camera.core.processing.concurrent;

import android.graphics.drawable.Drawable;
import android.os.Trace;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.camera.core.imagecapture.k;
import androidx.camera.core.impl.v;
import androidx.camera.core.processing.m;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.h;
import androidx.compose.ui.unit.LayoutDirection;
import com.amazon.android.apay.commonlibrary.instrumentationlib.logger.KuberMetricEventsLogger;
import in.juspay.hypersdk.core.SdkTracker;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1762a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f1766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f1767g;

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i2) {
        this.f1762a = i2;
        this.b = obj;
        this.f1763c = obj2;
        this.f1764d = obj3;
        this.f1765e = obj4;
        this.f1766f = obj5;
        this.f1767g = obj6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        androidx.compose.runtime.snapshots.b bVarC;
        int i2 = this.f1762a;
        Object obj = this.f1767g;
        Object obj2 = this.f1766f;
        Object obj3 = this.f1765e;
        Object obj4 = this.f1764d;
        Object obj5 = this.f1763c;
        Object obj6 = this.b;
        switch (i2) {
            case 0:
                ((k) obj6).m((v) obj5, (v) obj4, (m) obj3, (m) obj2, (Map.Entry) obj);
                return;
            case 1:
                b1 b1Var = (b1) obj6;
                LayoutDirection layoutDirection = (LayoutDirection) obj5;
                List list = (List) obj4;
                h hVar = (h) obj3;
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) obj2;
                androidx.compose.ui.text.font.h hVar2 = (androidx.compose.ui.text.font.h) obj;
                Trace.beginSection("BackgroundTextMeasurement");
                try {
                    androidx.compose.runtime.snapshots.f fVarJ = androidx.compose.runtime.snapshots.m.j();
                    androidx.compose.runtime.snapshots.b bVar = fVarJ instanceof androidx.compose.runtime.snapshots.b ? (androidx.compose.runtime.snapshots.b) fVarJ : null;
                    if (bVar == null || (bVarC = bVar.C(null, null)) == null) {
                        throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                    }
                    try {
                        androidx.compose.runtime.snapshots.f fVarJ2 = bVarC.j();
                        try {
                            b1 b1VarS = com.facebook.appevents.c.S(b1Var, layoutDirection);
                            if (list == null) {
                                list = EmptyList.f87280a;
                            }
                            androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b(hVar, b1VarS, list, dVar, hVar2);
                            bVar2.b();
                            bVar2.c();
                            androidx.compose.runtime.snapshots.f.q(fVarJ2);
                            bVarC.w().f();
                            bVarC.c();
                            Trace.endSection();
                            return;
                        } catch (Throwable th) {
                            androidx.compose.runtime.snapshots.f.q(fVarJ2);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            bVarC.c();
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    Trace.endSection();
                    throw th4;
                }
            case 2:
                KuberMetricEventsLogger.a((String) obj6, (String) obj5, (KuberMetricEventsLogger) obj4, (String) obj3, (String) obj2, (String) obj);
                return;
            case 3:
                ((SdkTracker) obj6).lambda$trackException$13((String) obj5, (String) obj4, (String) obj3, (String) obj2, (Throwable) obj);
                return;
            case 4:
                SdkTracker.lambda$trackAndLogBootException$5((String) obj6, (String) obj5, (Throwable) obj4, (String) obj3, (String) obj2, (String) obj);
                return;
            default:
                LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) obj6;
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(linearLayoutCompat.getContext(), in.swiggy.android.filters.b.slide_left_with_alpha);
                animationLoadAnimation.setAnimationListener(new in.swiggy.android.e(linearLayoutCompat, (View) obj5, (Drawable) obj4, (String) obj3, (Drawable) obj2, (String) obj));
                linearLayoutCompat.startAnimation(animationLoadAnimation);
                return;
        }
    }
}
