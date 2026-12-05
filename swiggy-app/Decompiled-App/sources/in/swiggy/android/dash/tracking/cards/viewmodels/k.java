package in.swiggy.android.dash.tracking.cards.viewmodels;

import android.content.SharedPreferences;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.Card;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.MediaImageCard;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MediaImageCard f41256j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(MediaImageCard mediaImageCard, in.swiggy.android.dash.tracking.cards.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, boolean z, boolean z2, in.swiggy.android.analytics.interfaces.a aVar2, int i2, SharedPreferences sharedPreferences) {
        super(mediaImageCard, aVar, cVar, kVar, z, z2, aVar2, i2, sharedPreferences);
        aVar.getClass();
        cVar.getClass();
        kVar.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        this.f41256j = mediaImageCard;
        d(mediaImageCard.getId());
    }

    @Override // in.swiggy.android.dash.tracking.cards.viewmodels.d
    public final Card a() {
        return this.f41256j;
    }
}
