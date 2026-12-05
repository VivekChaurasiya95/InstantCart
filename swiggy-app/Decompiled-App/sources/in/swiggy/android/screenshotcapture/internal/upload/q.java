package in.swiggy.android.screenshotcapture.internal.upload;

import android.app.Application;
import android.content.Context;
import androidx.work.e0;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Result;
import kotlin.Unit;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f63312a;
    public final dagger.a b;

    public q(Application application, dagger.a aVar) {
        application.getClass();
        aVar.getClass();
        this.f63312a = application;
        this.b = aVar;
    }

    public final void a() {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            Object objB = b();
            if (objB instanceof androidx.work.multiprocess.p) {
                ((androidx.work.multiprocess.p) objB).a("swiggy-screenshot-upload");
            } else if (objB instanceof e0) {
                androidx.work.impl.utils.d.d((androidx.work.impl.q) ((e0) objB), "swiggy-screenshot-upload");
            }
            failure = Unit.f87273a;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            LogInstrumentation.w("ScreenshotUpload", "could not cancel background upload", thA);
        }
    }

    public final Object b() {
        Context applicationContext = this.f63312a.getApplicationContext();
        applicationContext.getClass();
        Object obj = this.b.get();
        obj.getClass();
        String value = ((IFeatureFlags) obj).getValue("use_remote_work");
        boolean zO = com.facebook.appevents.j.O("true", true);
        if (value != null) {
            zO = StringsKt.T(value) ? false : com.facebook.appevents.j.O(value, zO);
        }
        if (zO) {
            return androidx.work.multiprocess.p.c(applicationContext);
        }
        androidx.work.impl.q qVarE = androidx.work.impl.q.e(applicationContext);
        qVarE.getClass();
        return qVarE;
    }
}
