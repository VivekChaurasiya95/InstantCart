package androidx.activity.compose;

import android.view.Surface;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.animation.core.h0;
import androidx.compose.animation.core.i0;
import androidx.compose.animation.core.j1;
import androidx.compose.animation.core.k1;
import androidx.compose.animation.core.n1;
import androidx.compose.animation.core.q1;
import androidx.compose.foundation.layout.y2;
import androidx.compose.runtime.c0;
import androidx.compose.runtime.w2;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.android.dw.renderer.compose.view.a0;
import in.swiggy.android.compose.search.result.overlays.z;
import in.swiggy.android.instamart.discovery.landing.compose.screen.z0;
import in.swiggy.android.widget.grid.open.item.v4.compose.factory.y;
import java.util.WeakHashMap;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f148a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f149c;

    public /* synthetic */ l(int i2, Object obj, Object obj2) {
        this.f148a = i2;
        this.b = obj;
        this.f149c = obj2;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() {
        ObservableField observableField;
        int i2 = this.f148a;
        Object obj = this.f149c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                androidx.activity.compose.internal.c cVar = (androidx.activity.compose.internal.c) obj2;
                n nVar = (n) obj;
                if (cVar.f142a != null) {
                    nVar.b.f();
                    return;
                } else if (cVar.b != null) {
                    nVar.f151a.remove();
                    return;
                } else {
                    defpackage.e.f("Unreachable");
                    return;
                }
            case 1:
                ((i0) obj2).f2563a.j((h0) obj);
                return;
            case 2:
                ((q1) obj2).f2638j.remove((q1) obj);
                return;
            case 3:
                q1 q1Var = (q1) obj2;
                q1Var.getClass();
                j1 j1Var = (j1) ((w2) ((k1) obj).b).getValue();
                if (j1Var != null) {
                    q1Var.f2637i.remove(j1Var.f2580a);
                    return;
                }
                return;
            case 4:
                ((q1) obj2).f2637i.remove((n1) obj);
                return;
            case 5:
                y2 y2Var = (y2) obj2;
                View view = (View) obj;
                int i3 = y2Var.t - 1;
                y2Var.t = i3;
                if (i3 == 0) {
                    WeakHashMap weakHashMap = x0.f10008a;
                    o0.m(view, null);
                    x0.q(view, null);
                    view.removeOnAttachStateChangeListener(y2Var.u);
                    return;
                }
                return;
            case 6:
                ((LiveData) obj2).removeObserver((androidx.compose.runtime.livedata.a) obj);
                return;
            case 7:
                ((androidx.navigationevent.compose.a) obj2).f();
                ((androidx.navigationevent.compose.f) obj).f11248e = null;
                return;
            case 8:
                com.google.android.exoplayer2.r rVar = (com.google.android.exoplayer2.r) obj2;
                rVar.l((a0) obj);
                rVar.release();
                return;
            case 9:
                ((View) obj2).getViewTreeObserver().removeOnPreDrawListener((in.swiggy.address.utils.e) obj);
                return;
            case 10:
                ((LifecycleOwner) obj2).getLifecycle().removeObserver((in.swiggy.address.v5.utils.d) obj);
                return;
            case 11:
                in.swiggy.android.commonapp.search.compose.result.r rVar2 = (in.swiggy.android.commonapp.search.compose.result.r) obj;
                try {
                    com.swiggy.assure.v1.x0.v((in.swiggy.android.commonapp.search.compose.result.h) obj2);
                    return;
                } finally {
                    rVar2.invoke();
                }
            case 12:
                AccessibilityManager accessibilityManager = (AccessibilityManager) obj2;
                if (accessibilityManager != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener((z) obj);
                    return;
                }
                return;
            case 13:
                ((ObservableInt) obj2).y3((in.swiggy.android.composer.common.o) obj);
                return;
            case 14:
                ((ObservableField) obj2).y3((in.swiggy.android.composer.common.o) obj);
                return;
            case 15:
                ((ObservableField) obj2).y3((in.swiggy.android.composer.common.o) obj);
                return;
            case 16:
                ((LifecycleOwner) obj2).getLifecycle().removeObserver((z0) obj);
                return;
            case 17:
                ((LifecycleOwner) obj2).getLifecycle().removeObserver((in.swiggy.android.widget.animated.carousel.compose.m) obj);
                return;
            case 18:
                AccessibilityManager accessibilityManager2 = (AccessibilityManager) obj2;
                if (accessibilityManager2 != null) {
                    accessibilityManager2.removeAccessibilityStateChangeListener((in.swiggy.android.widget.animated.carousel.compose.l) obj);
                    return;
                }
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((LifecycleOwner) obj2).getLifecycle().removeObserver((in.swiggy.android.widget.animated.carousel.compose.m) obj);
                return;
            case 20:
                AccessibilityManager accessibilityManager3 = (AccessibilityManager) obj2;
                if (accessibilityManager3 != null) {
                    accessibilityManager3.removeAccessibilityStateChangeListener((in.swiggy.android.widget.discovery.card.compose.a) obj);
                    return;
                }
                return;
            case 21:
                com.google.android.exoplayer2.r rVar3 = (com.google.android.exoplayer2.r) obj2;
                rVar3.l((in.swiggy.android.widget.discovery.card.compose.j) obj);
                rVar3.release();
                return;
            case 22:
                ((LifecycleOwner) obj2).getLifecycle().removeObserver((in.swiggy.android.widget.animated.carousel.compose.m) obj);
                return;
            case 23:
                AccessibilityManager accessibilityManager4 = (AccessibilityManager) obj2;
                if (accessibilityManager4 != null) {
                    accessibilityManager4.removeTouchExplorationStateChangeListener((z) obj);
                    return;
                }
                return;
            case 24:
                ((LifecycleOwner) obj2).getLifecycle().removeObserver((in.swiggy.android.widget.animated.carousel.compose.m) obj);
                return;
            case 25:
                Surface surface = (Surface) obj2;
                if (surface != null) {
                    ((y) obj).b(surface);
                    return;
                }
                return;
            case 26:
                ((Lifecycle) obj2).removeObserver((in.swiggy.address.v5.utils.d) obj);
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((LifecycleOwner) obj2).getLifecycle().removeObserver((in.swiggy.android.widget.horizontal.menu.item.compose.e) obj);
                return;
            default:
                in.swiggy.android.widget.multisizemxn.item.d dVar = (in.swiggy.android.widget.multisizemxn.item.d) obj2;
                if (dVar != null && (observableField = dVar.f75923i) != null) {
                    observableField.y3((in.swiggy.android.composer.common.m) obj);
                }
                if (dVar != null) {
                    dVar.a();
                    return;
                }
                return;
        }
    }
}
