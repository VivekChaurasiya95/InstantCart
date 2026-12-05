package in.swiggy.android.dash.tracking.cards.viewmodels;

import android.content.SharedPreferences;
import androidx.databinding.ObservableArrayList;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.Card;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.MediaCollectionCard;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.MediaImageCard;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.MediaVideoCard;
import io.reactivex.internal.operators.flowable.b0;
import io.reactivex.internal.operators.flowable.e0;
import io.reactivex.s;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MediaCollectionCard f41247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.tracking.b f41248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f41249g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f41250h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f41251i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final io.reactivex.disposables.a f41252j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f41253k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f41254l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableArrayList f41255m;
    public final i n;
    public final int o;
    public final io.reactivex.processors.c p;
    public final in.swiggy.android.dash.tracking.m q;
    public boolean r;
    public int s;
    public int t;
    public int u;
    public int v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(MediaCollectionCard mediaCollectionCard, in.swiggy.android.tejas.feature.tracking.b bVar, String str, in.swiggy.android.dash.tracking.cards.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, io.reactivex.disposables.a aVar2, in.swiggy.android.analytics.interfaces.a aVar3, int i2, SharedPreferences sharedPreferences, in.swiggy.android.analytics.newrelic.b bVar2) {
        super(mediaCollectionCard, aVar, aVar3, i2, sharedPreferences);
        bVar.getClass();
        aVar.getClass();
        cVar.getClass();
        kVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        sharedPreferences.getClass();
        bVar2.getClass();
        this.f41247e = mediaCollectionCard;
        this.f41248f = bVar;
        this.f41249g = str;
        this.f41250h = cVar;
        this.f41251i = kVar;
        this.f41252j = aVar2;
        this.f41253k = bVar2;
        HashMap mapE = p0.e(new Pair("id", mediaCollectionCard.getId()));
        String icon = mediaCollectionCard.getIcon();
        this.f41254l = icon != null ? in.swiggy.android.commons.utils.contextservice.c.a(cVar, icon, mapE) : null;
        this.f41255m = new ObservableArrayList();
        this.n = new i(this, aVar3);
        List<CardContainer> cards = mediaCollectionCard.getCards();
        this.o = cards != null ? cards.size() : 0;
        this.p = new io.reactivex.processors.c();
        int i3 = 1;
        this.q = new in.swiggy.android.dash.tracking.m(this, i3);
        this.r = true;
        this.s = -1;
        this.t = -1;
        this.u = -1;
        this.v = -1;
        d(mediaCollectionCard.getId());
        List<CardContainer> cards2 = mediaCollectionCard.getCards();
        if (cards2 != null) {
            int i4 = 0;
            for (Object obj : cards2) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    a0.p();
                    throw null;
                }
                Card card = ((CardContainer) obj).getCard();
                if (card instanceof MediaImageCard) {
                    MediaImageCard mediaImageCard = (MediaImageCard) card;
                    int i6 = this.o;
                    boolean z = i4 == 0;
                    boolean z2 = z;
                    this.f41255m.add(new k(mediaImageCard, this.f41224a, this.f41250h, this.f41251i, z2, i6 > 1, this.b, i4, this.f41226d));
                } else if (card instanceof MediaVideoCard) {
                    MediaVideoCard mediaVideoCard = (MediaVideoCard) card;
                    int i7 = this.o;
                    boolean z3 = i4 == 0;
                    boolean z4 = z3;
                    this.f41255m.add(new m(mediaVideoCard, this.f41224a, this.f41250h, this.f41251i, z4, i7 > 1, this.b, i4, this.f41226d, this.f41253k));
                }
                i4 = i5;
            }
        }
        io.reactivex.disposables.a aVar4 = this.f41252j;
        io.reactivex.processors.c cVar2 = this.p;
        cVar2.getClass();
        b0 b0VarJ = new e0(cVar2, 1).j();
        s sVar = io.reactivex.schedulers.f.f86927c;
        aVar4.b(b0VarJ.p(sVar).i(sVar).l(new in.swiggy.android.dash.timeline.list.viewModel.component.n(new in.swiggy.android.commonsui.ui.arch.c(this, 28), i3), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(14), 16)));
    }

    @Override // in.swiggy.android.dash.tracking.cards.viewmodels.d
    public final Card a() {
        return this.f41247e;
    }

    public final void e(boolean z, int i2, int i3, int i4, int i5) {
        int i6 = 0;
        for (Object obj : this.f41255m) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.dash.c cVar = (in.swiggy.android.dash.c) obj;
            if (cVar instanceof m) {
                int i8 = z ? i5 : i3;
                int i9 = z ? i4 : i2;
                if (i8 != -1) {
                    if (i6 == i8) {
                        ((m) cVar).f41261l.f(LifeCycleVideoViewConstants.ON_APPEARED);
                    } else {
                        ((m) cVar).f41261l.f(LifeCycleVideoViewConstants.ON_DISAPPEARED);
                    }
                } else if (i6 == i9) {
                    ((m) cVar).f41261l.f(LifeCycleVideoViewConstants.ON_APPEARED);
                } else {
                    ((m) cVar).f41261l.f(LifeCycleVideoViewConstants.ON_DISAPPEARED);
                }
            }
            i6 = i7;
        }
    }
}
