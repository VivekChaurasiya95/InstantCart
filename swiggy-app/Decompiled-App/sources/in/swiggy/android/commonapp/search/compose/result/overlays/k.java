package in.swiggy.android.commonapp.search.compose.result.overlays;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.contextualtriggerkit.models.ContextualTriggerState;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.textview.TextColor;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c f31639a;
    public final in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f31640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f31641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.discovery.contextualtrigger.triggers.l f31642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.discovery.trackers.b f31643f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f31644g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f31645h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f31646i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ContextualTriggerState f31647j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f31648k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.contextualtriggerkit.models.a f31649l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public AutoCloseable f31650m;
    public Function0 n;
    public final q0 o;
    public final e0 p;
    public final List q;
    public final androidx.databinding.b r;

    public k(in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c cVar, in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.commonsui.utils.dls.i iVar, String str, in.swiggy.android.discovery.contextualtrigger.triggers.l lVar, in.swiggy.android.discovery.trackers.b bVar) {
        str.getClass();
        this.f31639a = cVar;
        this.b = aVar;
        this.f31640c = aVar2;
        this.f31641d = str;
        this.f31642e = lVar;
        this.f31643f = bVar;
        int iQ = com.bumptech.glide.d.Q();
        this.f31644g = iQ;
        this.f31645h = new in.swiggy.android.dls.imageloading.a(new in.swiggy.android.commonapp.search.compose.result.filters.i(4), iVar.a(BucketKey$BucketKeyValue.AGGRESSIVE, Integer.valueOf(iQ)));
        this.f31647j = ContextualTriggerState.Hidden;
        this.n = new in.swiggy.android.cappingsdk.periodic.module.b(15);
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new in.swiggy.android.compose.search.result.overlays.e0());
        this.o = q0VarA;
        this.p = kotlinx.coroutines.flow.i.d(q0VarA);
        List listJ = a0.j(cVar.n, cVar.f41772m, cVar.o);
        this.q = listJ;
        this.r = new androidx.databinding.b(this, 5);
        Iterator it = listJ.iterator();
        while (it.hasNext()) {
            ((androidx.databinding.n) it.next()).z(this.r);
        }
        d();
        this.f31639a.init();
    }

    public final boolean a() {
        if (this.f31646i || this.f31647j != ContextualTriggerState.Shown) {
            return false;
        }
        q0 q0Var = this.o;
        return ((in.swiggy.android.compose.search.result.overlays.e0) q0Var.getValue()).f37029e && ((in.swiggy.android.compose.search.result.overlays.e0) q0Var.getValue()).f37030f && ((Boolean) this.n.invoke()).booleanValue();
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        boolean zIsTerminated;
        if (this.f31646i) {
            return;
        }
        k();
        this.f31646i = true;
        AutoCloseable autoCloseable = this.f31650m;
        if (autoCloseable != null) {
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
            } else if (autoCloseable instanceof ExecutorService) {
                ExecutorService executorService = (ExecutorService) autoCloseable;
                if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                    executorService.shutdown();
                    boolean z = false;
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused) {
                            if (!z) {
                                executorService.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            } else if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
            } else if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
            } else {
                if (!(autoCloseable instanceof MediaDrm)) {
                    kotlinx.io.a.w();
                    return;
                }
                ((MediaDrm) autoCloseable).release();
            }
        }
        Iterator it = this.q.iterator();
        while (it.hasNext()) {
            ((androidx.databinding.n) it.next()).y3(this.r);
        }
        in.swiggy.android.compose.search.result.overlays.e0 e0Var = new in.swiggy.android.compose.search.result.overlays.e0();
        q0 q0Var = this.o;
        q0Var.getClass();
        q0Var.l(null, e0Var);
    }

    public final void d() {
        in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c cVar = this.f31639a;
        q((in.swiggy.android.contextualtriggerkit.models.a) cVar.n.b);
        q0 q0Var = this.o;
        in.swiggy.android.compose.search.result.overlays.e0 e0Var = (in.swiggy.android.compose.search.result.overlays.e0) q0Var.getValue();
        boolean z = cVar.f41772m.b;
        Float f2 = (Float) cVar.o.b;
        in.swiggy.android.compose.search.result.overlays.e0 e0VarA = in.swiggy.android.compose.search.result.overlays.e0.a(e0Var, null, false, false, false, false, z, f2 != null ? f2.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 31);
        q0Var.getClass();
        q0Var.l(null, e0VarA);
    }

    public final void e() {
        this.f31647j = ContextualTriggerState.Dismissed;
        q0 q0Var = this.o;
        in.swiggy.android.compose.search.result.overlays.e0 e0VarA = in.swiggy.android.compose.search.result.overlays.e0.a((in.swiggy.android.compose.search.result.overlays.e0) q0Var.getValue(), null, false, false, false, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 125);
        q0Var.getClass();
        q0Var.l(null, e0VarA);
        this.f31639a.u.invoke(this.f31647j);
    }

    public final void k() {
        if (this.f31646i) {
            return;
        }
        q0 q0Var = this.o;
        in.swiggy.android.compose.search.result.overlays.e0 e0VarA = in.swiggy.android.compose.search.result.overlays.e0.a((in.swiggy.android.compose.search.result.overlays.e0) q0Var.getValue(), null, false, false, false, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 111);
        q0Var.getClass();
        q0Var.l(null, e0VarA);
        this.f31639a.l();
    }

    public final void q(in.swiggy.android.contextualtriggerkit.models.a aVar) {
        if (aVar != null) {
            CardThemeColor cardThemeColor = aVar.r;
            in.swiggy.android.dls.cardcontainer.p kVar = aVar.f39067g;
            if (aVar.equals(this.f31649l)) {
                return;
            }
            this.f31649l = aVar;
            boolean z = aVar.w;
            q0 q0Var = this.o;
            in.swiggy.android.compose.search.result.overlays.e0 e0Var = (in.swiggy.android.compose.search.result.overlays.e0) q0Var.getValue();
            String str = aVar.f39062a;
            String str2 = aVar.b;
            String str3 = aVar.f39063c;
            TextColor textColor = aVar.f39065e;
            TextColor textColor2 = aVar.f39064d;
            TextColor textColor3 = aVar.f39066f;
            in.swiggy.android.dls.cardcontainer.f fVar = in.swiggy.android.dls.cardcontainer.f.f44051l;
            in.swiggy.android.dls.cardcontainer.h hVar = in.swiggy.android.dls.cardcontainer.h.f44054a;
            in.swiggy.android.dls.cardcontainer.a aVar2 = new in.swiggy.android.dls.cardcontainer.a(kVar, fVar, hVar, cardThemeColor, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48);
            if (z) {
                kVar = new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_BACKGROUND_PRIMARY_INVERSE);
            }
            in.swiggy.android.dls.cardcontainer.p pVar = kVar;
            if (z) {
                cardThemeColor = CardThemeColor.COLOR_BACKGROUND_PRIMARY_INVERSE;
            }
            in.swiggy.android.compose.search.result.overlays.e0 e0VarA = in.swiggy.android.compose.search.result.overlays.e0.a(e0Var, new in.swiggy.android.compose.search.result.overlays.q(str, str2, str3, textColor, textColor2, textColor3, aVar2, new in.swiggy.android.dls.cardcontainer.a(pVar, in.swiggy.android.dls.cardcontainer.e.f44049l, hVar, cardThemeColor, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48), com.facebook.appevents.internal.e.Q(aVar.f39068h, 0), this.f31641d, aVar.f39069i, aVar.f39070j, z, aVar.x, aVar.q, this.f31645h, this.f31644g), false, false, false, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 126);
            q0Var.getClass();
            q0Var.l(null, e0VarA);
        }
    }
}
