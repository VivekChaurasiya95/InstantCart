package in.swiggy.android.feature.rating.ui;

import androidx.lifecycle.ViewModelProvider;
import in.swiggy.android.dagger.v3;
import in.swiggy.android.mvvm.utils.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InstamartRatingActivity f49976a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InstamartRatingActivity f49977c;

    public b(InstamartRatingActivity instamartRatingActivity, f fVar, InstamartRatingActivity instamartRatingActivity2) {
        this.f49976a = instamartRatingActivity;
        this.b = fVar;
        this.f49977c = instamartRatingActivity2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        v3 v3Var = this.f49977c.f49972k;
        if (v3Var != null) {
            return new ViewModelProvider(this.f49976a, new i(v3Var)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
