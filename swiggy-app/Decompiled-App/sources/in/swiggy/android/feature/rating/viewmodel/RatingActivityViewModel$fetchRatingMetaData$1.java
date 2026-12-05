package in.swiggy.android.feature.rating.viewmodel;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.error.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.rating.viewmodel.RatingActivityViewModel$fetchRatingMetaData$1", f = "RatingActivityViewModel.kt", l = {194}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/rating/b;", "response", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class RatingActivityViewModel$fetchRatingMetaData$1 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49990a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f49991c;

    /* JADX INFO: renamed from: in.swiggy.android.feature.rating.viewmodel.RatingActivityViewModel$fetchRatingMetaData$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.rating.viewmodel.RatingActivityViewModel$fetchRatingMetaData$1$1", f = "RatingActivityViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f49992a;
        public final /* synthetic */ in.swiggy.android.tejas.f b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(f fVar, in.swiggy.android.tejas.f fVar2, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f49992a = fVar;
            this.b = fVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f49992a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v0 */
        /* JADX WARN: Type inference failed for: r10v1, types: [in.swiggy.android.commonsui.cornerradius.a] */
        /* JADX WARN: Type inference failed for: r10v16 */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4, types: [in.swiggy.android.commonsui.padding.a] */
        /* JADX WARN: Type inference failed for: r22v0 */
        /* JADX WARN: Type inference failed for: r22v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r22v2 */
        /* JADX WARN: Type inference failed for: r24v1 */
        /* JADX WARN: Type inference failed for: r24v2, types: [java.lang.Float] */
        /* JADX WARN: Type inference failed for: r24v3 */
        /* JADX WARN: Type inference failed for: r26v1 */
        /* JADX WARN: Type inference failed for: r26v2, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r26v3 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            in.swiggy.android.tejas.rating.c cVar;
            in.swiggy.android.tejas.rating.c cVar2;
            String str;
            int i2;
            Throwable th;
            String review;
            String productId;
            String quantity;
            String review2;
            Object next;
            Object next2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            f fVar = this.f49992a;
            in.swiggy.android.mvvm.services.k kVar = fVar.f50015d;
            int i3 = 0;
            fVar.y.f(false);
            in.swiggy.android.tejas.f fVar2 = this.b;
            if (fVar2 instanceof in.swiggy.android.tejas.h) {
                in.swiggy.android.tejas.rating.b bVar = (in.swiggy.android.tejas.rating.b) ((in.swiggy.android.tejas.h) fVar2).c();
                LinkedHashMap linkedHashMap = fVar.M;
                ObservableArrayList observableArrayList = fVar.s;
                int i4 = 2;
                int i5 = 1;
                if (!fVar.O) {
                    fVar.O = true;
                    in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
                    in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(2, "rating", p0.i(new Pair("ordId", fVar.C))));
                }
                fVar.B = bVar;
                observableArrayList.clear();
                ObservableField observableField = fVar.u;
                String title = bVar.getTitle();
                if (title == null) {
                    title = "Rate your order";
                }
                observableField.f(title);
                fVar.v.f(bVar.getDescription());
                ObservableField observableField2 = fVar.w;
                in.swiggy.android.tejas.rating.d orderInfo = bVar.getOrderInfo();
                observableField2.f(orderInfo != null ? orderInfo.getTitle() : null);
                StringBuilder sb = new StringBuilder();
                in.swiggy.android.tejas.rating.d orderInfo2 = bVar.getOrderInfo();
                if (orderInfo2 != null) {
                    int itemCount = orderInfo2.getItemCount();
                    sb.append(itemCount + " " + (itemCount == 1 ? "Item" : "Items"));
                }
                in.swiggy.android.tejas.rating.d orderInfo3 = bVar.getOrderInfo();
                if (orderInfo3 != null) {
                    int orderTotal = orderInfo3.getOrderTotal();
                    if (sb.length() > 0) {
                        sb.append(" • ");
                    }
                    sb.append("₹" + orderTotal);
                }
                fVar.x.f(sb.toString());
                fVar.K.clear();
                fVar.L.clear();
                linkedHashMap.clear();
                List modules = bVar.getModules();
                if (modules != null) {
                    Iterator it = modules.iterator();
                    do {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                    } while (!Intrinsics.e(((in.swiggy.android.tejas.rating.c) next2).getModuleType(), "MODULE_TYPE_DELIVERY_RATING"));
                    cVar = (in.swiggy.android.tejas.rating.c) next2;
                } else {
                    cVar = null;
                }
                List modules2 = bVar.getModules();
                if (modules2 != null) {
                    Iterator it2 = modules2.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!Intrinsics.e(((in.swiggy.android.tejas.rating.c) next).getModuleType(), "MODULE_TYPE_SPIN_RATING"));
                    cVar2 = (in.swiggy.android.tejas.rating.c) next;
                } else {
                    cVar2 = null;
                }
                String str2 = "";
                if (cVar != null) {
                    if (fVar.E) {
                        observableArrayList.add(new k(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_16dp)));
                    }
                    String heading = cVar.getHeading();
                    if (heading == null) {
                        heading = "";
                    }
                    observableArrayList.add(new j(heading));
                    if (cVar.getEntities() != null && !cVar.getEntities().isEmpty()) {
                        for (in.swiggy.android.tejas.rating.a aVar : cVar.getEntities()) {
                            in.swiggy.android.tejas.feature.edm.model.f instamartInfo = aVar.getEntity().getInstamartInfo();
                            String text = instamartInfo != null ? instamartInfo.getText() : null;
                            if (text == null) {
                                text = str2;
                            }
                            String strO = com.payu.crashlogger.e.o(aVar.getEntity().getEntityName());
                            String string = StringsKt.u0(text + (text.length() > 0 ? " " : str2) + strO).toString();
                            String entityId = aVar.getEntity().getEntityId();
                            String str3 = fVar.C;
                            String entityIcon = aVar.getEntity().getEntityIcon();
                            in.swiggy.android.tejas.feature.edm.model.g ratingDisposition = aVar.getEntity().getRatingDisposition();
                            List dispositions = ratingDisposition != null ? ratingDisposition.getDispositions() : null;
                            in.swiggy.android.tejas.feature.edm.model.i reviewInfo = aVar.getReviewInfo();
                            in.swiggy.android.feature.rating.data.a aVar2 = new in.swiggy.android.feature.rating.data.a(entityId, string, str3, entityIcon, reviewInfo != null ? Float.valueOf(reviewInfo.getRating()) : null, dispositions);
                            in.swiggy.android.tejas.feature.edm.model.i reviewInfo2 = aVar.getReviewInfo();
                            if (reviewInfo2 != null && (review2 = reviewInfo2.getReview()) != null && review2.length() > 0) {
                                linkedHashMap.put(aVar.getEntity().getEntityId(), review2);
                            }
                            i3 = 0;
                            observableArrayList.add(new b(aVar2, fVar.f50017f, fVar.f50016e, fVar.f50015d, fVar.f50021j, new e(fVar, i4), new in.swiggy.android.feature.menuv2.viewmodel.c(3), new e(fVar, 3), new e(fVar, 4), new e(fVar, 0)));
                            i5 = i5;
                            str2 = str2;
                            i4 = 2;
                        }
                    }
                    str = str2;
                    i2 = i5;
                    th = null;
                    Object objC0 = CollectionsKt.c0(observableArrayList);
                    objC0.getClass();
                    in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) objC0;
                    in.swiggy.android.commonsui.cornerradius.a aVar4 = aVar3 instanceof in.swiggy.android.commonsui.cornerradius.a ? (in.swiggy.android.commonsui.cornerradius.a) aVar3 : null;
                    if (aVar4 != null) {
                        float fS = kVar.s(in.swiggy.android.dls.h.corner_radius_medium);
                        aVar4.b(fS, fS);
                    }
                    observableArrayList.add(new k(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_16dp)));
                } else {
                    str = "";
                    i2 = 1;
                    th = null;
                }
                if (cVar2 != null) {
                    String heading2 = cVar2.getHeading();
                    if (heading2 == null) {
                        heading2 = "Rate the items in your order";
                    }
                    observableArrayList.add(new j(heading2));
                    if (cVar2.getEntities() != null && !cVar2.getEntities().isEmpty()) {
                        List<in.swiggy.android.tejas.rating.a> entities = cVar2.getEntities();
                        ArrayList arrayList = new ArrayList();
                        for (in.swiggy.android.tejas.rating.a aVar5 : entities) {
                            String entityId2 = aVar5.getEntity().getEntityId();
                            String entityName = aVar5.getEntity().getEntityName();
                            in.swiggy.android.tejas.feature.edm.model.f instamartInfo2 = aVar5.getEntity().getInstamartInfo();
                            Double dValueOf = Double.valueOf(instamartInfo2 != null ? instamartInfo2.getAmount() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                            in.swiggy.android.tejas.feature.edm.model.f instamartInfo3 = aVar5.getEntity().getInstamartInfo();
                            String str4 = (instamartInfo3 == null || (quantity = instamartInfo3.getQuantity()) == null) ? str : quantity;
                            in.swiggy.android.tejas.feature.edm.model.i reviewInfo3 = aVar5.getReviewInfo();
                            ?? ValueOf = reviewInfo3 != null ? Float.valueOf(reviewInfo3.getRating()) : th;
                            String entityIcon2 = aVar5.getEntity().getEntityIcon();
                            in.swiggy.android.tejas.feature.edm.model.i reviewInfo4 = aVar5.getReviewInfo();
                            ?? review3 = reviewInfo4 != null ? reviewInfo4.getReview() : th;
                            in.swiggy.android.tejas.feature.edm.model.f instamartInfo4 = aVar5.getEntity().getInstamartInfo();
                            g gVar = new g(entityId2, entityName, dValueOf, str4, ValueOf, entityIcon2, review3, (instamartInfo4 == null || (productId = instamartInfo4.getProductId()) == null) ? str : productId);
                            in.swiggy.android.tejas.feature.edm.model.i reviewInfo5 = aVar5.getReviewInfo();
                            if (reviewInfo5 != null && (review = reviewInfo5.getReview()) != null && review.length() > 0) {
                                linkedHashMap.put(aVar5.getEntity().getEntityId(), review);
                            }
                            arrayList.add(gVar);
                        }
                        int i6 = i3;
                        for (Object obj2 : arrayList) {
                            int i7 = i6 + 1;
                            if (i6 < 0) {
                                a0.p();
                                throw th;
                            }
                            g gVar2 = (g) obj2;
                            observableArrayList.add(new i(gVar2, in.swiggy.android.commonsui.utils.dls.j.a(fVar.f50016e, BusinessLine.Instamart, null, null, false, false, 1022), fVar.f50015d, fVar.f50021j, i6 == arrayList.size() + (-1) ? i2 : i3, fVar.f50022k, new e(fVar, i2), new in.swiggy.android.dls.span.d(10, fVar, gVar2), fVar.f50017f, "store-rating-instamart", null));
                            i6 = i7;
                        }
                    }
                    Object objC1 = CollectionsKt.c0(observableArrayList);
                    objC1.getClass();
                    in.swiggy.android.mvvm.base.a aVar6 = (in.swiggy.android.mvvm.base.a) objC1;
                    ?? r1 = aVar6 instanceof in.swiggy.android.commonsui.padding.a ? (in.swiggy.android.commonsui.padding.a) aVar6 : th;
                    if (r1 != 0) {
                        r1.a(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    }
                    ?? r10 = aVar6 instanceof in.swiggy.android.commonsui.cornerradius.a ? (in.swiggy.android.commonsui.cornerradius.a) aVar6 : th;
                    if (r10 != 0) {
                        float fS2 = kVar.s(in.swiggy.android.dls.h.corner_radius_medium);
                        r10.b(fS2, fS2);
                    }
                    observableArrayList.add(new k(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_16dp)));
                }
            } else if (fVar2 instanceof in.swiggy.android.tejas.g) {
                f.R3(fVar, new q("", null, null, null, null, 30), ((in.swiggy.android.tejas.g) fVar2).c());
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RatingActivityViewModel$fetchRatingMetaData$1(f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f49991c = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        RatingActivityViewModel$fetchRatingMetaData$1 ratingActivityViewModel$fetchRatingMetaData$1 = new RatingActivityViewModel$fetchRatingMetaData$1(this.f49991c, dVar);
        ratingActivityViewModel$fetchRatingMetaData$1.b = obj;
        return ratingActivityViewModel$fetchRatingMetaData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RatingActivityViewModel$fetchRatingMetaData$1) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f49990a;
        if (i2 == 0) {
            l.b(obj);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar = m.f88127a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f49991c, fVar, null);
            this.b = null;
            this.f49990a = 1;
            if (n.D(dVar, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
