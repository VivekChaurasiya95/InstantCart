package in.swiggy.android.rive;

import androidx.lifecycle.LifecycleCoroutineScope;
import app.rive.runtime.kotlin.RiveAnimationView;
import app.rive.runtime.kotlin.core.Alignment;
import app.rive.runtime.kotlin.core.Fit;
import app.rive.runtime.kotlin.core.Loop;
import com.newrelic.agent.android.logging.MessageValidator;
import defpackage.w;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final coil3.svg.internal.a f62943a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f62944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f62945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f62946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f62947f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Fit f62948g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Alignment f62949h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Loop f62950i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f62951j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f62952k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f62953l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final j f62954m;
    public final d0 n;
    public final Function1 o;
    public final Function1 p;

    public p(coil3.svg.internal.a aVar, String str, String str2, String str3, boolean z, Loop loop, List list, in.swiggy.android.analytics.newrelic.b bVar, String str4, j jVar, LifecycleCoroutineScope lifecycleCoroutineScope, c cVar, c cVar2, int i2) {
        Fit.Companion companion = Fit.INSTANCE;
        RiveAnimationView.Companion companion2 = RiveAnimationView.INSTANCE;
        Fit fitFromIndex = companion.fromIndex(companion2.getFitIndexDefault());
        Alignment alignmentFromIndex = Alignment.INSTANCE.fromIndex(companion2.getAlignmentIndexDefault());
        j jVar2 = (i2 & 4096) != 0 ? null : jVar;
        LifecycleCoroutineScope lifecycleCoroutineScope2 = (i2 & 8192) != 0 ? null : lifecycleCoroutineScope;
        c cVar3 = (i2 & 16384) != 0 ? null : cVar;
        c cVar4 = (i2 & MessageValidator.MAX_MESSAGE_LEN) == 0 ? cVar2 : null;
        fitFromIndex.getClass();
        alignmentFromIndex.getClass();
        loop.getClass();
        list.getClass();
        bVar.getClass();
        str4.getClass();
        this.f62943a = aVar;
        this.b = str;
        this.f62944c = str2;
        this.f62945d = str3;
        this.f62946e = true;
        this.f62947f = z;
        this.f62948g = fitFromIndex;
        this.f62949h = alignmentFromIndex;
        this.f62950i = loop;
        this.f62951j = list;
        this.f62952k = bVar;
        this.f62953l = str4;
        this.f62954m = jVar2;
        this.n = lifecycleCoroutineScope2;
        this.o = cVar3;
        this.p = cVar4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f62943a, pVar.f62943a) && Intrinsics.e(this.b, pVar.b) && Intrinsics.e(this.f62944c, pVar.f62944c) && Intrinsics.e(this.f62945d, pVar.f62945d) && this.f62946e == pVar.f62946e && this.f62947f == pVar.f62947f && this.f62948g == pVar.f62948g && this.f62949h == pVar.f62949h && this.f62950i == pVar.f62950i && Intrinsics.e(this.f62951j, pVar.f62951j) && Intrinsics.e(this.f62952k, pVar.f62952k) && Intrinsics.e(this.f62953l, pVar.f62953l) && Intrinsics.e(this.f62954m, pVar.f62954m) && Intrinsics.e(this.n, pVar.n) && Intrinsics.e(this.o, pVar.o) && Intrinsics.e(this.p, pVar.p);
    }

    public final int hashCode() {
        int iHashCode = this.f62943a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f62944c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f62945d;
        int iB = w.b((this.f62952k.hashCode() + androidx.camera.camera2.internal.l.d((this.f62950i.hashCode() + ((this.f62949h.hashCode() + ((this.f62948g.hashCode() + w.c(w.c((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f62946e), 31, this.f62947f)) * 31)) * 31)) * 31, 31, this.f62951j)) * 31, 31, this.f62953l);
        j jVar = this.f62954m;
        int iHashCode4 = (iB + (jVar == null ? 0 : jVar.hashCode())) * 31;
        d0 d0Var = this.n;
        int iHashCode5 = (iHashCode4 + (d0Var == null ? 0 : d0Var.hashCode())) * 31;
        Function1 function1 = this.o;
        int iHashCode6 = (iHashCode5 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1 function2 = this.p;
        return iHashCode6 + (function2 != null ? function2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RiveRemoteConfig(swiggyRiveType=");
        sb.append(this.f62943a);
        sb.append(", artboardName=");
        sb.append(this.b);
        sb.append(", animationName=");
        androidx.compose.ui.unit.a.z(sb, this.f62944c, ", stateMachineName=", this.f62945d, ", autoplay=");
        com.airbnb.lottie.compose.a.A(sb, this.f62946e, ", autoBind=", this.f62947f, ", fit=");
        sb.append(this.f62948g);
        sb.append(", alignment=");
        sb.append(this.f62949h);
        sb.append(", loop=");
        sb.append(this.f62950i);
        sb.append(", dynamicText=");
        sb.append(this.f62951j);
        sb.append(", newrelicPerformanceUtils=");
        sb.append(this.f62952k);
        sb.append(", assetUrl=");
        sb.append(this.f62953l);
        sb.append(", vmiEventHandler=");
        sb.append(this.f62954m);
        sb.append(", vmiListenerScope=");
        sb.append(this.n);
        sb.append(", onTiltThreshold=");
        sb.append(this.o);
        sb.append(", onMotionSensorAvailable=");
        sb.append(this.p);
        sb.append(")");
        return sb.toString();
    }
}
