package in.swiggy.android.feature.rating.sampling.viewmodel;

import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.feature.rating.sampling.data.e;
import in.swiggy.android.feature.rating.sampling.data.g;
import in.swiggy.android.feature.rating.viewmodel.i;
import in.swiggy.android.feature.rating.viewmodel.j;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.h;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.rating.sampling.viewmodel.RatingSampleHalfCardViewModel$fetchSamples$1", f = "RatingSampleHalfCardViewModel.kt", l = {136}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RatingSampleHalfCardViewModel$fetchSamples$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49953a;
    public final /* synthetic */ c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RatingSampleHalfCardViewModel$fetchSamples$1(c cVar, d dVar) {
        super(2, dVar);
        this.b = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new RatingSampleHalfCardViewModel$fetchSamples$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RatingSampleHalfCardViewModel$fetchSamples$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0116  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objA;
        boolean z;
        String spinId;
        e itemRating;
        String orderId;
        Integer rating;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f49953a;
        boolean z2 = true;
        final c cVar = this.b;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.feature.rating.sampling.repository.b bVar = cVar.f49962d;
            this.f49953a = 1;
            objA = bVar.a(this);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            objA = obj;
        }
        f fVar = (f) objA;
        int i3 = 0;
        cVar.p.f(false);
        if (fVar instanceof h) {
            g gVar = (g) ((h) fVar).c();
            ObservableArrayList observableArrayList = cVar.r;
            String str = gVar.getIn.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer.TITLE java.lang.String();
            String subtitle = gVar.getSubtitle();
            cVar.f49969k.f(str == null ? "" : str);
            cVar.f49970l.f(subtitle == null ? "" : subtitle);
            cVar.f49971m.f(!(str == null || StringsKt.T(str)));
            cVar.n.f(!(subtitle == null || StringsKt.T(subtitle)));
            List<in.swiggy.android.feature.rating.sampling.data.h> sections = gVar.getSections();
            observableArrayList.clear();
            LinkedHashMap linkedHashMap = cVar.B;
            linkedHashMap.clear();
            List list = sections;
            if (list != null && !list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (in.swiggy.android.feature.rating.sampling.data.h hVar : sections) {
                    String heading = hVar.getHeading();
                    if (heading != null) {
                        if (StringsKt.T(heading)) {
                            heading = null;
                        }
                        if (heading != null) {
                            arrayList.add(new j(heading));
                        }
                    }
                    List entities = hVar.getEntities();
                    if (entities == null) {
                        entities = EmptyList.f87280a;
                    }
                    List list2 = entities;
                    int i4 = i3;
                    for (Object obj2 : list2) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            a0.p();
                            throw null;
                        }
                        in.swiggy.android.feature.rating.sampling.data.b bVar2 = (in.swiggy.android.feature.rating.sampling.data.b) obj2;
                        e itemRating2 = bVar2.getItemRating();
                        if (itemRating2 == null || (spinId = itemRating2.getSpinId()) == null) {
                            z = z2;
                        } else {
                            if (StringsKt.T(spinId)) {
                                spinId = null;
                            }
                            if (spinId == null || (itemRating = bVar2.getItemRating()) == null || (orderId = itemRating.getOrderId()) == null) {
                                z = z2;
                            } else {
                                if (StringsKt.T(orderId)) {
                                    orderId = null;
                                }
                                if (orderId == null) {
                                    z = z2;
                                } else {
                                    in.swiggy.android.feature.rating.sampling.data.d itemDetail = bVar2.getItemDetail();
                                    String productId = itemDetail != null ? itemDetail.getProductId() : null;
                                    z = z2;
                                    e itemRating3 = bVar2.getItemRating();
                                    String review = itemRating3 != null ? itemRating3.getReview() : null;
                                    linkedHashMap.put(spinId, new b(orderId, productId, review == null ? "" : review));
                                    in.swiggy.android.feature.rating.sampling.data.d itemDetail2 = bVar2.getItemDetail();
                                    String itemName = itemDetail2 != null ? itemDetail2.getItemName() : null;
                                    e itemRating4 = bVar2.getItemRating();
                                    Float fValueOf = Float.valueOf((itemRating4 == null || (rating = itemRating4.getRating()) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : rating.intValue());
                                    in.swiggy.android.feature.rating.sampling.data.d itemDetail3 = bVar2.getItemDetail();
                                    String str2 = itemDetail3 != null ? itemDetail3.getIn.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE java.lang.String() : null;
                                    e itemRating5 = bVar2.getItemRating();
                                    String str3 = spinId;
                                    String str4 = productId;
                                    arrayList.add(new i(new in.swiggy.android.feature.rating.viewmodel.g(str3, itemName, Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE), "", fValueOf, str2, itemRating5 != null ? itemRating5.getReview() : null, str4), in.swiggy.android.commonsui.utils.dls.j.a(cVar.f49964f, BusinessLine.Instamart, null, null, false, false, 1022), cVar.f49966h, cVar.f49967i, i4 == list2.size() + (-1) ? z : false, cVar.f49968j, new Function2() { // from class: in.swiggy.android.feature.rating.sampling.viewmodel.a
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj3, Object obj4) {
                                            Integer num;
                                            String str5 = (String) obj3;
                                            float fFloatValue = ((Float) obj4).floatValue();
                                            str5.getClass();
                                            int i6 = (int) fFloatValue;
                                            c cVar2 = cVar;
                                            LinkedHashMap linkedHashMap2 = cVar2.C;
                                            if (i6 > 0) {
                                                linkedHashMap2.put(str5, Integer.valueOf(i6));
                                            } else {
                                                linkedHashMap2.remove(str5);
                                            }
                                            cVar2.o.f(!linkedHashMap2.isEmpty());
                                            c.a4(cVar2, false, 3);
                                            if (i6 > 0) {
                                                LinkedHashMap linkedHashMap3 = cVar2.F;
                                                b bVar3 = (b) cVar2.B.get(str5);
                                                if (bVar3 != null && (num = (Integer) linkedHashMap2.get(str5)) != null) {
                                                    in.swiggy.android.feature.rating.sampling.data.f fVar2 = new in.swiggy.android.feature.rating.sampling.data.f(num.intValue(), str5, bVar3.f49960a, "");
                                                    g1 g1Var = (g1) linkedHashMap3.get(str5);
                                                    if (g1Var != null) {
                                                        p.c(g1Var);
                                                    }
                                                    linkedHashMap3.put(str5, n.w(ViewModelKt.getViewModelScope(cVar2), cVar2.H, null, new RatingSampleHalfCardViewModel$autoSubmitRating$1(cVar2, fVar2, null), 2));
                                                }
                                            }
                                            return Unit.f87273a;
                                        }
                                    }, new androidx.compose.animation.core.a(cVar, str3, orderId, str4, 24), cVar.f49965g, "sample-rating-half-card-instamart", "SAMPLING"));
                                }
                            }
                        }
                        i4 = i5;
                        z2 = z;
                        i3 = 0;
                    }
                }
                observableArrayList.addAll(arrayList);
                if (!observableArrayList.isEmpty()) {
                    Object objC0 = CollectionsKt.c0(observableArrayList);
                    objC0.getClass();
                    in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) objC0;
                    k kVar = cVar.f49966h;
                    in.swiggy.android.commonsui.padding.a aVar2 = aVar instanceof in.swiggy.android.commonsui.padding.a ? (in.swiggy.android.commonsui.padding.a) aVar : null;
                    if (aVar2 != null) {
                        aVar2.a(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    }
                    in.swiggy.android.commonsui.cornerradius.a aVar3 = aVar instanceof in.swiggy.android.commonsui.cornerradius.a ? (in.swiggy.android.commonsui.cornerradius.a) aVar : null;
                    if (aVar3 != null) {
                        float fS = kVar.s(in.swiggy.android.dls.h.corner_radius_medium);
                        aVar3.b(fS, fS);
                    }
                }
            }
            if (observableArrayList.isEmpty()) {
                c.Y3(cVar, new in.swiggy.android.tejas.g(new q("Empty response", null, null, null, null, 30), null, null, 22));
            } else {
                cVar.q.f(false);
            }
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            c.Y3(cVar, (in.swiggy.android.tejas.g) fVar);
        }
        return Unit.f87273a;
    }
}
