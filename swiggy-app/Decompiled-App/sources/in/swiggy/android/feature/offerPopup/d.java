package in.swiggy.android.feature.offerPopup;

import androidx.lifecycle.ViewModelProvider;
import com.facebook.appevents.internal.e;
import in.swiggy.android.mvvm.utils.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OfferInfoPopupFragment f49633a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ OfferInfoPopupFragment f49634c;

    public d(OfferInfoPopupFragment offerInfoPopupFragment, f fVar, OfferInfoPopupFragment offerInfoPopupFragment2) {
        this.f49633a = offerInfoPopupFragment;
        this.b = fVar;
        this.f49634c = offerInfoPopupFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        javax.inject.a aVar = this.f49634c.O;
        if (aVar != null) {
            return new ViewModelProvider(this.f49633a, new i(aVar)).get(e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
