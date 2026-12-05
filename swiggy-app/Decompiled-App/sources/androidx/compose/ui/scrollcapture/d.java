package androidx.compose.ui.scrollcapture;

import android.graphics.Point;
import android.view.ScrollCaptureTarget;
import androidx.camera.camera2.internal.m1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import androidx.compose.ui.layout.c0;
import androidx.compose.ui.platform.u;
import androidx.compose.ui.semantics.v;
import com.facebook.internal.x;
import java.util.Arrays;
import java.util.function.Consumer;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h1 f8210a = t.p(Boolean.FALSE);

    public final void a(u uVar, v vVar, CoroutineContext coroutineContext, Consumer consumer) {
        androidx.compose.runtime.collection.c cVar = new androidx.compose.runtime.collection.c(new e[16]);
        f.a(vVar.a(), 0, new ScrollCapture$onScrollCaptureSearch$1(cVar));
        Arrays.sort(cVar.f6310a, 0, cVar.f6311c, kotlin.comparisons.a.a(ScrollCapture$onScrollCaptureSearch$2.b, ScrollCapture$onScrollCaptureSearch$3.b));
        int i2 = cVar.f6311c;
        e eVar = (e) (i2 == 0 ? null : cVar.f6310a[i2 - 1]);
        if (eVar == null) {
            return;
        }
        a aVar = new a(eVar.b(), eVar.c(), n.a(coroutineContext), this, uVar);
        c0 c0VarA = eVar.a();
        androidx.compose.ui.geometry.c cVarG = x.O(c0VarA).G(c0VarA, true);
        long jB = eVar.c().b();
        ScrollCaptureTarget scrollCaptureTargetB = m1.b(uVar, com.facebook.appevents.c.B0(x.y0(cVarG)), new Point((int) (jB >> 32), (int) (jB & 4294967295L)), aVar);
        scrollCaptureTargetB.setScrollBounds(com.facebook.appevents.c.B0(eVar.c()));
        consumer.accept(scrollCaptureTargetB);
    }
}
