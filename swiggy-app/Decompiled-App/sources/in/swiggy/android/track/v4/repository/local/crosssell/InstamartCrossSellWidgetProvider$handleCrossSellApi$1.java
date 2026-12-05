package in.swiggy.android.track.v4.repository.local.crosssell;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.CardList;
import com.swiggy.gandalf.widgets.v2.GridElements;
import com.swiggy.gandalf.widgets.v2.GridWidget;
import com.swiggy.im.v1.Item;
import com.swiggy.im.v1.ItemCollectionCard;
import com.swiggy.im.v1.Variation;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.instamart_base.store.m;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.h;
import in.swiggy.android.track.v4.viewmodels.p;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.repository.local.crosssell.InstamartCrossSellWidgetProvider$handleCrossSellApi$1", f = "InstamartCrossSellWidgetProvider.kt", l = {84, 134}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartCrossSellWidgetProvider$handleCrossSellApi$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f66984a;
    public j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f66985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f66986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f66987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.trackv4.a f66988f;

    /* JADX INFO: renamed from: in.swiggy.android.track.v4.repository.local.crosssell.InstamartCrossSellWidgetProvider$handleCrossSellApi$1$4, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.repository.local.crosssell.InstamartCrossSellWidgetProvider$handleCrossSellApi$1$4", f = "InstamartCrossSellWidgetProvider.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass4 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e f66989a;
        public final /* synthetic */ ArrayList b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(e eVar, ArrayList arrayList, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f66989a = eVar;
            this.b = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass4(this.f66989a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<Card> cards;
            AnyMessage info_with_style;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            CardList cardList = this.f66989a.n;
            if (cardList == null || (cards = cardList.getCards()) == null) {
                return null;
            }
            for (Card card : cards) {
                AnyMessage card2 = card.getCard();
                if ((card2 != null ? (GridWidget) card2.unpackOrNull(GridWidget.ADAPTER) : null) != null) {
                    AnyMessage card3 = card.getCard();
                    card3.getClass();
                    GridWidget gridWidget = (GridWidget) card3.unpack(GridWidget.ADAPTER);
                    GridElements grid_elements = gridWidget.getGrid_elements();
                    if (((grid_elements == null || (info_with_style = grid_elements.getInfo_with_style()) == null) ? null : (ItemCollectionCard) info_with_style.unpackOrNull(ItemCollectionCard.ADAPTER)) != null) {
                        GridElements grid_elements2 = gridWidget.getGrid_elements();
                        grid_elements2.getClass();
                        AnyMessage info_with_style2 = grid_elements2.getInfo_with_style();
                        info_with_style2.getClass();
                        for (Item item : ((ItemCollectionCard) info_with_style2.unpack(ItemCollectionCard.ADAPTER)).getItems()) {
                            if (!item.getVariations().isEmpty()) {
                                this.b.add(((Variation) CollectionsKt.U(item.getVariations())).getSku_id());
                            }
                        }
                    }
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCrossSellWidgetProvider$handleCrossSellApi$1(e eVar, in.swiggy.android.tejas.feature.trackv4.a aVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f66987e = eVar;
        this.f66988f = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartCrossSellWidgetProvider$handleCrossSellApi$1(this.f66987e, this.f66988f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartCrossSellWidgetProvider$handleCrossSellApi$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        m mVar;
        j jVar;
        ArrayList arrayList;
        e eVar = this.f66987e;
        k kVar = eVar.f67001g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f66986d;
        in.swiggy.android.tejas.feature.trackv4.a aVar = this.f66988f;
        if (i2 == 0) {
            l.b(obj);
            kotlinx.coroutines.scheduling.d dVar = eVar.f67004j;
            InstamartCrossSellWidgetProvider$handleCrossSellApi$1$crossSellApiResponse$1 instamartCrossSellWidgetProvider$handleCrossSellApi$1$crossSellApiResponse$1 = new InstamartCrossSellWidgetProvider$handleCrossSellApi$1$crossSellApiResponse$1(eVar, aVar, null);
            this.f66986d = 1;
            obj = n.D(dVar, instamartCrossSellWidgetProvider$handleCrossSellApi$1$crossSellApiResponse$1, this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList = this.f66985c;
            jVar = this.b;
            mVar = this.f66984a;
            l.b(obj);
        }
        a aVar2 = new a(mVar, jVar, arrayList);
        p pVar = (p) eVar.f66996a.u1();
        pVar.getClass();
        pVar.W4();
        ((in.swiggy.android.track.v4.viewmodels.crosssell.a) pVar.e2.getF87262a()).a(aVar2);
        return Unit.f87273a;
        f fVar = (f) obj;
        if (fVar instanceof h) {
            h hVar = (h) fVar;
            eVar.n = ((b) hVar.c()).f66994a;
            List listJ = ((b) hVar.c()).b.j();
            String strE = ((b) hVar.c()).b.e();
            if (strE != null && !StringsKt.T(strE)) {
                kVar.i(strE);
            }
            m mVarL = in.swiggy.android.discovery.viewmodels.l.L(listJ);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : listJ) {
                StoreType storeType = ((in.swiggy.android.instamart_base.store.l) obj2).f54250h;
                Object arrayList2 = linkedHashMap.get(storeType);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(storeType, arrayList2);
                }
                ((List) arrayList2).add(obj2);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                Iterable iterable = (Iterable) entry.getValue();
                ArrayList arrayList3 = new ArrayList(b0.q(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((in.swiggy.android.instamart_base.store.l) it.next()).f54244a);
                }
                kVar.j(arrayList3, (StoreType) entry.getKey());
            }
            j jVar2 = new j(new in.swiggy.koordinates.core.e(aVar.b(), aVar.c()), new in.swiggy.koordinates.compass.core.dataModels.l(aVar.a()));
            eVar.f67000f.J(mVarL, jVar2, "track_v4");
            ArrayList arrayList4 = new ArrayList();
            kotlinx.coroutines.scheduling.e eVar2 = eVar.f67003i;
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(eVar, arrayList4, null);
            this.f66984a = mVarL;
            this.b = jVar2;
            this.f66985c = arrayList4;
            this.f66986d = 2;
            if (n.D(eVar2, anonymousClass4, this) != coroutineSingletons) {
                mVar = mVarL;
                jVar = jVar2;
                arrayList = arrayList4;
                a aVar3 = new a(mVar, jVar, arrayList);
                p pVar2 = (p) eVar.f66996a.u1();
                pVar2.getClass();
                pVar2.W4();
                ((in.swiggy.android.track.v4.viewmodels.crosssell.a) pVar2.e2.getF87262a()).a(aVar3);
            }
            return coroutineSingletons;
        }
        return Unit.f87273a;
    }
}
