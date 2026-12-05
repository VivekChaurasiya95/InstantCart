package in.swiggy.android.searchlanding;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.PreSearchSuggestions;
import com.swiggy.gandalf.widgets.v2.Suggestions;
import com.swiggy.platform.shared.marketplace.v1.BusinessLine;
import com.swiggy.sf.foundation.gateway.v1.OverlayResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f63669a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.overlays.preSearchOverlay.a f63670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f63671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f63672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f63673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f63674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData f63675h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f63676i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f63677j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.home.model.pageconfig.l f63678k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f63679l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.nux.login.b f63680m;
    public final in.swiggy.android.overlays.preSearchOverlay.d n;
    public final boolean o;

    /* JADX WARN: Code duplicated, block: B:41:0x00db  */
    public g(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.overlays.preSearchOverlay.a aVar, dagger.a aVar2, in.swiggy.android.analytics.interfaces.a aVar3) {
        PreSearchSuggestions preSearchSuggestions;
        OverlayResponse.Overlay overlay;
        List<Card> cards;
        Card card;
        List<OverlayResponse.Overlay> overlays;
        Object next;
        List<Card> cards2;
        Card card2;
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.f63669a = cVar;
        this.b = kVar;
        this.f63670c = aVar;
        this.f63671d = aVar2;
        this.f63672e = aVar3;
        this.f63673f = new ObservableInt(0);
        MutableLiveData mutableLiveData = new MutableLiveData(i.f63698a);
        this.f63674g = mutableLiveData;
        this.f63675h = mutableLiveData;
        this.f63676i = new ObservableField("");
        this.f63677j = -1;
        this.f63679l = -1.0f;
        this.f63680m = new in.swiggy.android.nux.login.b(this, 19);
        in.swiggy.android.overlays.network.h hVar = (in.swiggy.android.overlays.network.h) ((in.swiggy.android.overlays.impl.a) ((in.swiggy.android.overlays.preSearchOverlay.b) aVar).f61438a).f61425c.getValue();
        in.swiggy.android.overlays.preSearchOverlay.d dVar = null;
        if (hVar == null || !(hVar instanceof in.swiggy.android.overlays.network.g)) {
            preSearchSuggestions = null;
        } else {
            OverlayResponse.PageOverlay pageOverlay = (OverlayResponse.PageOverlay) CollectionsKt.firstOrNull(((in.swiggy.android.overlays.network.g) hVar).f61432a);
            if (pageOverlay == null || (overlays = pageOverlay.getOverlays()) == null) {
                overlay = null;
            } else {
                Iterator<T> it = overlays.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    OverlayResponse.Overlay overlay2 = (OverlayResponse.Overlay) next;
                    AnyMessage card3 = (overlay2 == null || (cards2 = overlay2.getCards()) == null || (card2 = (Card) CollectionsKt.firstOrNull(cards2)) == null) ? null : card2.getCard();
                    if (Intrinsics.e(overlay2.getName(), OverlayResponse.OverlayName.OVERLAY_NAME_PRE_SEARCH_OVERLAY.INSTANCE) && card3 != null && card3.unpackOrNull(PreSearchSuggestions.ADAPTER) != null) {
                        break;
                    }
                }
                overlay = (OverlayResponse.Overlay) next;
            }
            AnyMessage card4 = (overlay == null || (cards = overlay.getCards()) == null || (card = (Card) CollectionsKt.firstOrNull(cards)) == null) ? null : card.getCard();
            if (card4 != null) {
                ProtoAdapter<PreSearchSuggestions> protoAdapter = PreSearchSuggestions.ADAPTER;
                if (card4.unpackOrNull(protoAdapter) != null) {
                    preSearchSuggestions = (PreSearchSuggestions) card4.unpack(protoAdapter);
                } else {
                    preSearchSuggestions = null;
                }
            } else {
                preSearchSuggestions = null;
            }
        }
        if (preSearchSuggestions != null) {
            String title = preSearchSuggestions.getTitle();
            List<Suggestions> suggestions = preSearchSuggestions.getSuggestions();
            ArrayList arrayList = new ArrayList(b0.q(suggestions, 10));
            for (Suggestions suggestions2 : suggestions) {
                arrayList.add(new in.swiggy.android.overlays.preSearchOverlay.c(suggestions2.getIcon(), suggestions2.getText()));
            }
            dVar = new in.swiggy.android.overlays.preSearchOverlay.d(preSearchSuggestions.getSuggestion_text_truncate_limit(), title, in.swiggy.android.tejas.extensions.a.b(preSearchSuggestions.getBusiness_line()), arrayList);
        }
        if (dVar != null) {
            this.n = dVar;
            this.o = Intrinsics.e(dVar.f61443c, in.swiggy.android.tejas.extensions.a.b(BusinessLine.BUSINESS_LINE_GIFTING.INSTANCE));
        }
    }

    public final in.swiggy.android.nux.login.b a() {
        return this.f63680m;
    }

    public final ObservableInt b() {
        return this.f63673f;
    }

    public final ObservableField c() {
        return this.f63676i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ContinuationImpl continuationImpl) {
        PreSearchOverlayDataHolder$init$1 preSearchOverlayDataHolder$init$1;
        g gVar;
        if (continuationImpl instanceof PreSearchOverlayDataHolder$init$1) {
            preSearchOverlayDataHolder$init$1 = (PreSearchOverlayDataHolder$init$1) continuationImpl;
            int i2 = preSearchOverlayDataHolder$init$1.f63596d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                preSearchOverlayDataHolder$init$1.f63596d = i2 - Integer.MIN_VALUE;
            } else {
                preSearchOverlayDataHolder$init$1 = new PreSearchOverlayDataHolder$init$1(this, continuationImpl);
            }
        } else {
            preSearchOverlayDataHolder$init$1 = new PreSearchOverlayDataHolder$init$1(this, continuationImpl);
        }
        Object obj = preSearchOverlayDataHolder$init$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = preSearchOverlayDataHolder$init$1.f63596d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            preSearchOverlayDataHolder$init$1.f63594a = this;
            preSearchOverlayDataHolder$init$1.f63596d = 1;
            ((in.swiggy.android.overlays.preSearchOverlay.b) this.f63670c).a(preSearchOverlayDataHolder$init$1);
            if (coroutineSingletons == null) {
                return coroutineSingletons;
            }
            gVar = this;
            obj = null;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gVar = preSearchOverlayDataHolder$init$1.f63594a;
            kotlin.l.b(obj);
        }
        gVar.f63678k = (in.swiggy.android.tejas.feature.home.model.pageconfig.l) obj;
        in.swiggy.android.tejas.feature.home.model.pageconfig.l lVar = this.f63678k;
        String strD = lVar != null ? lVar.d() : null;
        if (strD != null) {
            in.swiggy.android.commons.utils.contextservice.c cVar = this.f63669a;
            this.f63676i.f(in.swiggy.android.commons.utils.contextservice.c.i(((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d(), -1, 224, cVar, null, strD, false, false));
            in.swiggy.android.tejas.feature.home.model.pageconfig.l lVar2 = this.f63678k;
            if (lVar2 != null) {
                this.f63679l = lVar2.h();
            }
        }
        return Unit.f87273a;
    }
}
