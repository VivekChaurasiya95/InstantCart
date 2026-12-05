package in.swiggy.android.dash.tracking.cards.viewmodels;

import android.content.SharedPreferences;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CTA;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.Card;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.LargeCard;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LargeCard f41239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f41240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f41241g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f41242h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f41243i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f41244j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f41245k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(LargeCard largeCard, in.swiggy.android.dash.tracking.cards.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.analytics.interfaces.a aVar2, int i2, SharedPreferences sharedPreferences) {
        super(largeCard, aVar, aVar2, i2, sharedPreferences);
        aVar.getClass();
        cVar.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        this.f41239e = largeCard;
        HashMap mapE = p0.e(new Pair("id", largeCard.getId()));
        String icon = largeCard.getIcon();
        this.f41240f = icon != null ? in.swiggy.android.commons.utils.contextservice.c.a(cVar, icon, mapE) : null;
        String image = largeCard.getImage();
        this.f41241g = image != null ? ((in.swiggy.android.commons.utils.contextservice.b) cVar).A(((in.swiggy.android.commons.utils.contextservice.b) cVar).r(), image) : null;
        CTA cta = largeCard.getCta();
        boolean zV0 = com.google.android.play.core.appupdate.b.v0(cta != null ? cta.getTitle() : null);
        this.f41242h = zV0;
        CTA cta2 = largeCard.getCta();
        boolean zV1 = com.google.android.play.core.appupdate.b.v0(cta2 != null ? cta2.getSubtitle() : null);
        this.f41243i = zV1;
        this.f41244j = zV0 || zV1;
        this.f41245k = com.google.android.play.core.appupdate.b.v0(largeCard.getSubtext());
        d(largeCard.getId());
    }

    @Override // in.swiggy.android.dash.tracking.cards.viewmodels.d
    public final Card a() {
        return this.f41239e;
    }
}
