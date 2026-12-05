package in.swiggy.android.activities;

import androidx.lifecycle.ViewModelProvider;
import in.swiggy.android.dagger.q4;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class s0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchLocationActivityV3 f29870a;
    public final /* synthetic */ kotlin.jvm.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SearchLocationActivityV3 f29871c;

    public s0(SearchLocationActivityV3 searchLocationActivityV3, kotlin.jvm.internal.f fVar, SearchLocationActivityV3 searchLocationActivityV4) {
        this.f29870a = searchLocationActivityV3;
        this.b = fVar;
        this.f29871c = searchLocationActivityV4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        q4 q4Var = this.f29871c.s;
        if (q4Var != null) {
            return new ViewModelProvider(this.f29870a, new in.swiggy.android.mvvm.utils.i(q4Var)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
