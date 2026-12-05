package in.swiggy.android.rating.compose.screen;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.f0;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.rating.compose.screen.RatingScreenViewModel$fetchRatingMetaData$1", f = "RatingScreenViewModel.kt", l = {189}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/rating/b;", "response", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class RatingScreenViewModel$fetchRatingMetaData$1 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62370a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f62371c;

    /* JADX INFO: renamed from: in.swiggy.android.rating.compose.screen.RatingScreenViewModel$fetchRatingMetaData$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.rating.compose.screen.RatingScreenViewModel$fetchRatingMetaData$1$1", f = "RatingScreenViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.tejas.f f62372a;
        public final /* synthetic */ p b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(in.swiggy.android.tejas.f fVar, p pVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f62372a = fVar;
            this.b = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f62372a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object next;
            in.swiggy.android.tejas.rating.b bVar;
            String str;
            Throwable th;
            Object next2;
            h0 h0Var;
            h0 h0Var2;
            String str2;
            int rating;
            String productId;
            String review;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            in.swiggy.android.tejas.f fVar = this.f62372a;
            boolean z = fVar instanceof in.swiggy.android.tejas.h;
            p pVar = this.b;
            if (z) {
                in.swiggy.android.tejas.rating.b bVar2 = (in.swiggy.android.tejas.rating.b) ((in.swiggy.android.tejas.h) fVar).c();
                LinkedHashMap linkedHashMap = pVar.J;
                LinkedHashMap linkedHashMap2 = pVar.F;
                LinkedHashMap linkedHashMap3 = pVar.E;
                LinkedHashMap linkedHashMap4 = pVar.D;
                if (!pVar.C) {
                    pVar.C = true;
                    in.swiggy.android.perfmetrics.b bVar3 = in.swiggy.android.perfmetrics.h.f62120a;
                    in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(2, "compose-rating", p0.i(new Pair("ordId", pVar.f62413a.f34555a))));
                }
                pVar.y = bVar2;
                linkedHashMap4.clear();
                linkedHashMap3.clear();
                linkedHashMap2.clear();
                linkedHashMap.clear();
                List modules = bVar2.getModules();
                ArrayList<in.swiggy.android.tejas.rating.a> arrayList = new ArrayList();
                Iterator it = modules.iterator();
                while (it.hasNext()) {
                    f0.u(((in.swiggy.android.tejas.rating.c) it.next()).getEntities(), arrayList);
                }
                for (in.swiggy.android.tejas.rating.a aVar : arrayList) {
                    in.swiggy.android.tejas.feature.edm.model.i reviewInfo = aVar.getReviewInfo();
                    if (reviewInfo != null && (review = reviewInfo.getReview()) != null) {
                        String str3 = review.length() > 0 ? review : null;
                        if (str3 != null) {
                            linkedHashMap.put(aVar.getEntity().getEntityId(), str3);
                        }
                    }
                    in.swiggy.android.tejas.feature.edm.model.f instamartInfo = aVar.getEntity().getInstamartInfo();
                    if (instamartInfo != null && (productId = instamartInfo.getProductId()) != null) {
                        linkedHashMap2.put(aVar.getEntity().getEntityId(), productId);
                    }
                }
                in.swiggy.android.mvvm.services.f fVar2 = (in.swiggy.android.mvvm.services.f) pVar.f62414c.b;
                ListBuilder listBuilderB = z.b();
                Iterator it2 = bVar2.getModules().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.e(((in.swiggy.android.tejas.rating.c) next).getModuleType(), "MODULE_TYPE_DELIVERY_RATING"));
                in.swiggy.android.tejas.rating.c cVar = (in.swiggy.android.tejas.rating.c) next;
                String str4 = "";
                if (cVar != null) {
                    ListBuilder listBuilderB2 = z.b();
                    listBuilderB2.add(new in.swiggy.android.widget.rating.header.compose.kit.a("header_".concat("MODULE_TYPE_DELIVERY_RATING"), cVar.getHeading()));
                    int i2 = a0.i(cVar.getEntities());
                    Iterator it3 = cVar.getEntities().iterator();
                    int i3 = 0;
                    while (it3.hasNext()) {
                        Object next3 = it3.next();
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            a0.p();
                            throw null;
                        }
                        in.swiggy.android.tejas.rating.a aVar2 = (in.swiggy.android.tejas.rating.a) next3;
                        in.swiggy.android.tejas.feature.edm.model.i reviewInfo2 = aVar2.getReviewInfo();
                        if (reviewInfo2 != null) {
                            str2 = null;
                            rating = (int) reviewInfo2.getRating();
                        } else {
                            str2 = null;
                            rating = 0;
                        }
                        String entityId = aVar2.getEntity().getEntityId();
                        in.swiggy.android.tejas.feature.edm.model.f instamartInfo2 = aVar2.getEntity().getInstamartInfo();
                        String text = instamartInfo2 != null ? instamartInfo2.getText() : str2;
                        String str5 = text == null ? str4 : text;
                        String strK = com.google.android.play.core.appupdate.b.K(aVar2.getEntity().getEntityName());
                        String str6 = str5.length() > 0 ? " " : str4;
                        Iterator it4 = it3;
                        StringBuilder sb = new StringBuilder();
                        String str7 = str4;
                        sb.append(str5);
                        sb.append(str6);
                        sb.append(strK);
                        listBuilderB2.add(new in.swiggy.android.widget.delivery.rating.compose.kit.d(entityId, StringsKt.u0(sb.toString()).toString(), "InstamartAssets/scooter.png", (in.swiggy.android.dls.imageloading.a) ((Lazy) fVar2.f57923c).getF87262a(), rating, k.a.u(aVar2, rating), i3 == i2 ? 16 : 0));
                        i3 = i4;
                        bVar2 = bVar2;
                        it3 = it4;
                        str4 = str7;
                    }
                    bVar = bVar2;
                    str = str4;
                    th = null;
                    listBuilderB.addAll(z.a(listBuilderB2));
                } else {
                    bVar = bVar2;
                    str = "";
                    th = null;
                }
                Iterator it5 = bVar.getModules().iterator();
                do {
                    if (!it5.hasNext()) {
                        next2 = th;
                        break;
                    }
                    next2 = it5.next();
                } while (!Intrinsics.e(((in.swiggy.android.tejas.rating.c) next2).getModuleType(), "MODULE_TYPE_SPIN_RATING"));
                in.swiggy.android.tejas.rating.c cVar2 = (in.swiggy.android.tejas.rating.c) next2;
                if (cVar2 != null) {
                    ListBuilder listBuilderB3 = z.b();
                    String heading = cVar2.getHeading();
                    if (StringsKt.T(heading)) {
                        heading = "Rate the items in your order";
                    }
                    listBuilderB3.add(new in.swiggy.android.widget.rating.header.compose.kit.a("header_".concat("MODULE_TYPE_SPIN_RATING"), heading));
                    int i5 = a0.i(cVar2.getEntities());
                    Iterator it6 = cVar2.getEntities().iterator();
                    int i6 = 0;
                    while (it6.hasNext()) {
                        Object next4 = it6.next();
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            a0.p();
                            throw th;
                        }
                        in.swiggy.android.tejas.rating.a aVar3 = (in.swiggy.android.tejas.rating.a) next4;
                        boolean z2 = i6 == i5;
                        String entityId2 = aVar3.getEntity().getEntityId();
                        String entityName = aVar3.getEntity().getEntityName();
                        in.swiggy.android.tejas.feature.edm.model.f instamartInfo3 = aVar3.getEntity().getInstamartInfo();
                        double amount = instamartInfo3 != null ? instamartInfo3.getAmount() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                        int i8 = i5;
                        Iterator it7 = it6;
                        double d2 = amount / 100.0d;
                        StringBuilder sb2 = new StringBuilder();
                        if (d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                            sb2.append("₹" + ((int) d2));
                        }
                        in.swiggy.android.tejas.feature.edm.model.f instamartInfo4 = aVar3.getEntity().getInstamartInfo();
                        String quantity = instamartInfo4 != null ? instamartInfo4.getQuantity() : th;
                        if (quantity != 0 && quantity.length() != 0) {
                            if (sb2.length() > 0) {
                                sb2.append(" • ");
                            }
                            sb2.append(quantity);
                        }
                        String string = sb2.toString();
                        String entityIcon = aVar3.getEntity().getEntityIcon();
                        in.swiggy.android.dls.imageloading.a aVar4 = (in.swiggy.android.dls.imageloading.a) ((Lazy) fVar2.f57924d).getF87262a();
                        in.swiggy.android.tejas.feature.edm.model.i reviewInfo3 = aVar3.getReviewInfo();
                        int rating2 = reviewInfo3 != null ? (int) reviewInfo3.getRating() : 0;
                        in.swiggy.android.tejas.feature.edm.model.i reviewInfo4 = aVar3.getReviewInfo();
                        Object review2 = reviewInfo4 != null ? reviewInfo4.getReview() : th;
                        listBuilderB3.add(new in.swiggy.android.widget.rating.item.compose.kit.d(entityId2, entityName, string, entityIcon, aVar4, rating2, review2 == null ? str : review2, "Share additional details", !z2, z2 ? 16 : 0, z2 ? 20 : 0));
                        i6 = i7;
                        i5 = i8;
                        it6 = it7;
                    }
                    listBuilderB.addAll(z.a(listBuilderB3));
                }
                ListBuilder listBuilderA = z.a(listBuilderB);
                in.swiggy.android.tejas.rating.d orderInfo = bVar.getOrderInfo();
                Object title = orderInfo != null ? orderInfo.getTitle() : th;
                String str8 = title == null ? str : title;
                StringBuilder sb3 = new StringBuilder();
                in.swiggy.android.tejas.rating.d orderInfo2 = bVar.getOrderInfo();
                if (orderInfo2 != null) {
                    int itemCount = orderInfo2.getItemCount();
                    sb3.append(itemCount + " " + (itemCount == 1 ? "Item" : "Items"));
                }
                in.swiggy.android.tejas.rating.d orderInfo3 = bVar.getOrderInfo();
                if (orderInfo3 != null) {
                    int orderTotal = orderInfo3.getOrderTotal();
                    if (sb3.length() > 0) {
                        sb3.append(" • ");
                    }
                    sb3.append("₹" + orderTotal);
                }
                c cVar3 = new c(str8, sb3.toString());
                listBuilderA.getClass();
                q0 q0Var = pVar.p;
                q0Var.getClass();
                q0Var.l(th, cVar3);
                q0 q0Var2 = pVar.r;
                ArrayList arrayList2 = new ArrayList(b0.q(listBuilderA, 10));
                ListIterator listIterator = listBuilderA.listIterator(0);
                while (true) {
                    kotlin.collections.builders.d dVar = (kotlin.collections.builders.d) listIterator;
                    if (!dVar.hasNext()) {
                        break;
                    }
                    c2 c2Var = (c2) dVar.next();
                    q0 q0VarA = kotlinx.coroutines.flow.i.a(c2Var);
                    if (c2Var instanceof in.swiggy.android.widget.delivery.rating.compose.kit.d) {
                        linkedHashMap4.put(((in.swiggy.android.widget.delivery.rating.compose.kit.d) c2Var).f70237c, q0VarA);
                        h0Var2 = new h0(q0VarA, new o(pVar, 0), new n(pVar, 1), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
                    } else {
                        if (c2Var instanceof in.swiggy.android.widget.rating.item.compose.kit.d) {
                            in.swiggy.android.widget.rating.item.compose.kit.d dVar2 = (in.swiggy.android.widget.rating.item.compose.kit.d) c2Var;
                            linkedHashMap3.put(dVar2.f76577c, q0VarA);
                            h0Var = new h0(q0VarA, new o(pVar, 1), new in.swiggy.android.payment.utility.placeorder.e(3, pVar, dVar2), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
                        } else {
                            h0Var = new h0(q0VarA, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, 65534);
                        }
                        h0Var2 = h0Var;
                    }
                    arrayList2.add(h0Var2);
                }
                q0Var2.k(org.slf4j.helpers.g.j0(arrayList2));
                q0 q0Var3 = pVar.n;
                q0Var3.getClass();
                q0Var3.l(null, j.f62408a);
            } else if (fVar instanceof in.swiggy.android.tejas.g) {
                p.J3(pVar, ((in.swiggy.android.tejas.g) fVar).c());
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RatingScreenViewModel$fetchRatingMetaData$1(p pVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f62371c = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        RatingScreenViewModel$fetchRatingMetaData$1 ratingScreenViewModel$fetchRatingMetaData$1 = new RatingScreenViewModel$fetchRatingMetaData$1(this.f62371c, dVar);
        ratingScreenViewModel$fetchRatingMetaData$1.b = obj;
        return ratingScreenViewModel$fetchRatingMetaData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RatingScreenViewModel$fetchRatingMetaData$1) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f62370a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(fVar, this.f62371c, null);
            this.b = null;
            this.f62370a = 1;
            if (kotlinx.coroutines.n.D(dVar, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
