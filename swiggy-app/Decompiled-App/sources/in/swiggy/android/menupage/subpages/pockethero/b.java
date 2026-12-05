package in.swiggy.android.menupage.subpages.pockethero;

import androidx.lifecycle.ViewModelProvider;
import dagger.internal.e;
import in.swiggy.android.mvvm.utils.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PocketHeroOfferPopUpFragment f56652a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PocketHeroOfferPopUpFragment f56653c;

    public b(PocketHeroOfferPopUpFragment pocketHeroOfferPopUpFragment, f fVar, PocketHeroOfferPopUpFragment pocketHeroOfferPopUpFragment2) {
        this.f56652a = pocketHeroOfferPopUpFragment;
        this.b = fVar;
        this.f56653c = pocketHeroOfferPopUpFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        e eVar = this.f56653c.O;
        if (eVar != null) {
            return new ViewModelProvider(this.f56652a, new i(eVar)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
