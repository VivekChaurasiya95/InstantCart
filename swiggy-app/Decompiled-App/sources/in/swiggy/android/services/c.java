package in.swiggy.android.services;

import android.content.Context;
import androidx.concurrent.futures.q;
import androidx.work.multiprocess.p;
import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.feature.edm.model.EdmPostableRating;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f64348a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j0 f64349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j0 f64350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f64351e;

    public c(Context context, IFeatureFlags iFeatureFlags) {
        context.getClass();
        iFeatureFlags.getClass();
        this.f64348a = context;
        this.b = iFeatureFlags;
        j0 j0VarB = k.b(1, 0, null, 6);
        this.f64349c = j0VarB;
        this.f64350d = j0VarB;
        w1 w1VarD = n.d();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f64351e = n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.scheduling.d.f88225a));
    }

    public final void a(String str) {
        str.getClass();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        n.w(this.f64351e, kotlinx.coroutines.scheduling.d.f88225a, null, new FeedbackService$emitHideRatingCroutonEvent$1(str, this, null), 2);
    }

    public final void b(EdmPostableRating edmPostableRating) {
        Object objE;
        Context applicationContext = this.f64348a.getApplicationContext();
        applicationContext.getClass();
        IFeatureFlags iFeatureFlags = this.b;
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("use_remote_work");
        boolean zO = j.O("true", true);
        if (value != null) {
            zO = StringsKt.T(value) ? false : j.O(value, zO);
        }
        if (zO) {
            objE = p.c(applicationContext);
        } else {
            objE = androidx.work.impl.q.e(applicationContext);
            objE.getClass();
        }
        in.swiggy.android.dodineoutwidgets.di.a.Q(objE, edmPostableRating);
    }

    public final void c(in.swiggy.android.tejas.feature.edm.model.e eVar) {
        Object objE;
        Context applicationContext = this.f64348a.getApplicationContext();
        applicationContext.getClass();
        IFeatureFlags iFeatureFlags = this.b;
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("use_remote_work");
        boolean zO = j.O("true", true);
        if (value != null) {
            zO = StringsKt.T(value) ? false : j.O(value, zO);
        }
        if (zO) {
            objE = p.c(applicationContext);
        } else {
            objE = androidx.work.impl.q.e(applicationContext);
            objE.getClass();
        }
        in.swiggy.android.dovoucher.di.a.B(objE, eVar);
    }
}
