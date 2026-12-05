package in.swiggy.android.menupage.subpages.egrigiouscart;

import androidx.lifecycle.ViewModelProvider;
import com.facebook.appevents.internal.e;
import in.swiggy.android.dagger.k2;
import in.swiggy.android.mvvm.utils.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EgregiousCartHalfCardFragment f56582a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ EgregiousCartHalfCardFragment f56583c;

    public c(EgregiousCartHalfCardFragment egregiousCartHalfCardFragment, f fVar, EgregiousCartHalfCardFragment egregiousCartHalfCardFragment2) {
        this.f56582a = egregiousCartHalfCardFragment;
        this.b = fVar;
        this.f56583c = egregiousCartHalfCardFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        k2 k2Var = this.f56583c.O;
        if (k2Var != null) {
            return new ViewModelProvider(this.f56582a, new i(k2Var)).get(e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
