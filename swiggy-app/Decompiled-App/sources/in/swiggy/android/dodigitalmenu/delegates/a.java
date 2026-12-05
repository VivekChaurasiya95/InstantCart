package in.swiggy.android.dodigitalmenu.delegates;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.listingkit.handlers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function1 f45896a;

    @Override // in.swiggy.android.listingkit.handlers.a
    public final void Q0(ListingCardEntity listingCardEntity) {
        listingCardEntity.getClass();
        Function1 function1 = this.f45896a;
        if (function1 != null) {
            function1.invoke(listingCardEntity);
        }
    }
}
