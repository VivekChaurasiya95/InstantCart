package in.swiggy.android.dash.tracking.cards.viewmodels;

import android.content.SharedPreferences;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CTA;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.Card;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.DecoratedCard;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.text.x;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DecoratedCard f41228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f41229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Boolean f41230g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f41231h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f41232i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f41233j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(DecoratedCard decoratedCard, in.swiggy.android.dash.tracking.cards.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.analytics.interfaces.a aVar2, int i2, SharedPreferences sharedPreferences) {
        Boolean boolValueOf;
        super(decoratedCard, aVar, aVar2, i2, sharedPreferences);
        aVar.getClass();
        cVar.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        this.f41228e = decoratedCard;
        this.f41229f = new ArrayList();
        String image = decoratedCard.getImage();
        if (image != null) {
            boolValueOf = Boolean.valueOf(image.length() > 0);
        } else {
            boolValueOf = null;
        }
        this.f41230g = boolValueOf;
        this.f41231h = decoratedCard.getCta() != null;
        HashMap mapE = p0.e(new Pair("id", decoratedCard.getId()));
        String icon = decoratedCard.getIcon();
        this.f41232i = icon != null ? in.swiggy.android.commons.utils.contextservice.c.a(cVar, icon, mapE) : null;
        String image2 = decoratedCard.getImage();
        this.f41233j = image2 != null ? in.swiggy.android.commons.utils.contextservice.c.a(cVar, image2, mapE) : null;
        d(decoratedCard.getId());
        List<String> bulletPoints = decoratedCard.getBulletPoints();
        if (bulletPoints != null) {
            Iterator<T> it = bulletPoints.iterator();
            while (it.hasNext()) {
                this.f41229f.add(new e((String) it.next()));
            }
        }
    }

    @Override // in.swiggy.android.dash.tracking.cards.viewmodels.d
    public final Card a() {
        return this.f41228e;
    }

    @Override // in.swiggy.android.dash.tracking.cards.viewmodels.d
    public final void c() {
        String link;
        CTA cta = this.f41228e.getCta();
        if (cta == null || (link = cta.getLink()) == null) {
            return;
        }
        String[] strArr = {"SWIGGY_SUPER", "SWIGGY_RENEWAL"};
        for (int i2 = 0; i2 < 2; i2++) {
            if (x.q(strArr[i2], link, true)) {
                this.f41224a.a();
                b();
                return;
            }
        }
    }
}
