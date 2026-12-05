package in.swiggy.android;

import android.annotation.SuppressLint;
import in.juspay.airborne.ota.Constants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/SwiggyApplication;", "Lin/swiggy/android/CommonAppApplication;", "<init>", "()V", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"DefaultLocale", "VisibleForTests"})
public class SwiggyApplication extends CommonAppApplication {
    public static final /* synthetic */ int e1 = 0;
    public dagger.android.c A0;
    public dagger.a C0;
    public final Lazy c1 = LazyKt.lazy(new j(this, 3));

    @Override // dagger.android.d
    public final dagger.android.b t() {
        r();
        dagger.android.c cVar = this.A0;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("dispatchingAndroidInjector");
        throw null;
    }

    public final in.swiggy.android.dagger.i u() {
        return (in.swiggy.android.dagger.i) this.c1.getF87262a();
    }
}
