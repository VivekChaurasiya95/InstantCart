package androidx.compose.ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class a2 implements androidx.compose.ui.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7995a;
    public androidx.concurrent.futures.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.runtime.q2 f7996c = androidx.compose.runtime.j.o(1.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kotlinx.coroutines.u1 f7997d;

    public a2(Context context) {
        this.f7995a = context;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(kotlin.coroutines.h hVar) {
        return kotlin.coroutines.g.a(this, hVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(kotlin.coroutines.h hVar) {
        return kotlin.coroutines.g.b(this, hVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return kotlin.coroutines.g.c(this, coroutineContext);
    }

    @Override // androidx.compose.ui.r
    public final float u() {
        kotlinx.coroutines.flow.p0 p0Var;
        if (this.f7997d == null) {
            Context context = this.f7995a;
            androidx.collection.p0 p0Var2 = c3.f8011a;
            synchronized (p0Var2) {
                try {
                    Object objG = p0Var2.g(context);
                    if (objG == null) {
                        ContentResolver contentResolver = context.getContentResolver();
                        Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                        kotlinx.coroutines.channels.b bVarA = kotlinx.coroutines.channels.l.a(-1, 6, null);
                        objG = kotlinx.coroutines.flow.i.u(new kotlinx.coroutines.flow.f0(new WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1(contentResolver, uriFor, new b3(bVarA, com.facebook.appevents.internal.e.k(Looper.getMainLooper())), bVarA, context, null)), kotlinx.coroutines.n.c(), kotlinx.coroutines.flow.l0.a(), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                        p0Var2.m(context, objG);
                    }
                    p0Var = (kotlinx.coroutines.flow.p0) objG;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f7996c.j(((Number) p0Var.getValue()).floatValue());
            androidx.concurrent.futures.q qVar = this.b;
            if (qVar == null) {
                defpackage.e.f("MotionDurationScale scale factor requested before recomposer loop start");
                return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            this.f7997d = kotlinx.coroutines.n.w(qVar, null, null, new MotionDurationScaleImpl$startObservingSystemScaleFactor$1(p0Var, this, null), 3);
        }
        return this.f7996c.i();
    }
}
