package in.swiggy.android.reels.fragment;

import android.os.Bundle;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.imshoppinglist.databinding.f;
import in.swiggy.android.perfkit.jankstats.i;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.feature.home.model.m;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import in.swiggy.koordinates.compass.core.dataModels.j;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.reels.fragment.ReelsViewModel$makeApiCall$1", f = "ReelsViewModel.kt", l = {318}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ReelsViewModel$makeApiCall$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62447a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f62448c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReelsViewModel$makeApiCall$1(e eVar, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = eVar;
        this.f62448c = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ReelsViewModel$makeApiCall$1(this.b, this.f62448c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReelsViewModel$makeApiCall$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r55v0, types: [java.lang.Throwable, kotlin.coroutines.CoroutineContext, kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v22 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String string;
        Throwable th;
        Object objA;
        String string2;
        String string3;
        String string4;
        List listF;
        Throwable th2;
        Map<String, String> metaData;
        String string5;
        String string6;
        String string7;
        String requestId;
        ReelsViewModel$makeApiCall$1 reelsViewModel$makeApiCall$1 = this;
        e eVar = reelsViewModel$makeApiCall$1.b;
        String str = eVar.f62458f;
        ObservableBoolean observableBoolean = eVar.E;
        Lazy lazy = eVar.S;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = reelsViewModel$makeApiCall$1.f62447a;
        if (i2 == 0) {
            l.b(obj);
            f fVar = eVar.f62456d;
            Bundle bundle = eVar.f57508a;
            if (bundle == null || (string = bundle.getString("collection_id")) == null) {
                string = "";
            }
            Bundle bundle2 = eVar.f57508a;
            String str2 = (bundle2 == null || (string4 = bundle2.getString("bitesPrimaryFilter")) == null) ? "" : string4;
            String str3 = ((in.swiggy.android.pagination.d) lazy.getF87262a()).f61615l;
            Bundle bundle3 = eVar.f57508a;
            String string8 = bundle3 != null ? bundle3.getString("business_line") : null;
            Bundle bundle4 = eVar.f57508a;
            String str4 = (bundle4 == null || (string3 = bundle4.getString("tags")) == null) ? "" : string3;
            Map map = ((in.swiggy.android.pagination.d) lazy.getF87262a()).n;
            Bundle bundle5 = eVar.f57508a;
            in.swiggy.android.tejas.feature.restaurant.model.d dVar = new in.swiggy.android.tejas.feature.restaurant.model.d(str3, null, map, null, null, null, null, false, null, str4, null, null, null, null, null, null, null, string8, null, null, null, null, null, null, null, null, false, null, false, null, null, (bundle5 == null || (string2 = bundle5.getString("itemId")) == null) ? "" : string2, null, null, null, null, 2147352058, 15);
            reelsViewModel$makeApiCall$1.f62447a = 1;
            fVar.getClass();
            boolean zE = Intrinsics.e(dVar.getBusinessLine(), "BUSINESS_LINE_REGULAR");
            in.swiggy.android.discovery.collection.b bVar = (in.swiggy.android.discovery.collection.b) fVar.b;
            if (zE) {
                in.swiggy.android.tejas.feature.landing.a aVar = bVar.f41695a;
                in.swiggy.koordinates.compass.impl.c cVar = (in.swiggy.koordinates.compass.impl.c) bVar.b;
                th = null;
                objA = aVar.e(string, String.valueOf(((j) cVar.f85010f.getValue()).f84864a.f85061a), String.valueOf(((j) cVar.f85010f.getValue()).f84864a.b), str2, dVar, reelsViewModel$makeApiCall$1);
                reelsViewModel$makeApiCall$1 = this;
            } else {
                String str5 = string;
                th = null;
                in.swiggy.android.tejas.feature.landing.a aVar2 = bVar.f41695a;
                in.swiggy.koordinates.compass.impl.c cVar2 = (in.swiggy.koordinates.compass.impl.c) bVar.b;
                reelsViewModel$makeApiCall$1 = this;
                objA = aVar2.a(str5, String.valueOf(((j) cVar2.f85010f.getValue()).f84864a.f85061a), String.valueOf(((j) cVar2.f85010f.getValue()).f84864a.b), str2, dVar, reelsViewModel$makeApiCall$1);
            }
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
            th = null;
        }
        in.swiggy.android.tejas.f fVar2 = (in.swiggy.android.tejas.f) objA;
        ArrayList arrayList = new ArrayList();
        eVar.G.f(false);
        boolean z = fVar2 instanceof h;
        boolean z2 = reelsViewModel$makeApiCall$1.f62448c;
        if (z) {
            h hVar = (h) fVar2;
            int i3 = 0;
            for (Object obj2 : ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i()) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    Throwable th3 = th;
                    a0.p();
                    throw th3;
                }
                ListingCardEntity listingCardEntity = (ListingCardEntity) obj2;
                RequestContextMetadata contextMetadata = listingCardEntity.getContextMetadata();
                if ((contextMetadata != null ? contextMetadata.getMetaData() : th) == null) {
                    RequestContextMetadata contextMetadata2 = listingCardEntity.getContextMetadata();
                    listingCardEntity.setContextMetadata(new RequestContextMetadata((contextMetadata2 == null || (requestId = contextMetadata2.getRequestId()) == null) ? "" : requestId, null, new LinkedHashMap(), null, 8, null));
                }
                RequestContextMetadata contextMetadata3 = listingCardEntity.getContextMetadata();
                if (contextMetadata3 == null || (metaData = contextMetadata3.getMetaData()) == null) {
                    th2 = th;
                } else {
                    Bundle bundle6 = eVar.f57508a;
                    th2 = th;
                    if (bundle6 != null && (string7 = bundle6.getString("veg_mode_state")) != null && string7.length() > 0) {
                        metaData.put("veg_mode_state", string7);
                    }
                    Bundle bundle7 = eVar.f57508a;
                    if (bundle7 != null && (string6 = bundle7.getString("filter_state")) != null && string6.length() > 0) {
                        metaData.put("filter_state", string6);
                    }
                    Bundle bundle8 = eVar.f57508a;
                    if (bundle8 != null && (string5 = bundle8.getString("filter_applied")) != null && string5.length() > 0) {
                        metaData.put("filter_applied", string5);
                    }
                }
                dagger.a aVar3 = eVar.M;
                if (aVar3 == null) {
                    Intrinsics.l("viewModelFactory");
                    throw th2;
                }
                Object obj3 = aVar3.get();
                obj3.getClass();
                in.swiggy.android.mvvm.base.a aVarB = in.swiggy.android.viewmodelfactoryutils.e.b((in.swiggy.android.viewmodelfactoryutils.e) obj3, i3, listingCardEntity, arrayList, (HashMap) eVar.P.getF87262a(), null, null, null, 112);
                ArrayList arrayList2 = arrayList;
                if (aVarB != null) {
                    arrayList2.add(aVarB);
                }
                i3 = i4;
                arrayList = arrayList2;
                th = th2;
            }
            ?? r55 = th;
            ArrayList arrayList3 = arrayList;
            eVar.R.addAll(arrayList3);
            m mVarG = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).g();
            if (mVarG != null) {
                ((in.swiggy.android.pagination.d) lazy.getF87262a()).d(mVarG, ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i(), true);
            }
            if (z2 && !arrayList3.isEmpty()) {
                observableBoolean.f(false);
                eVar.R3(in.swiggy.android.reels.model.d.f62469a);
                Bundle bundle9 = eVar.f57508a;
                if (Intrinsics.e(bundle9 != null ? bundle9.getString("business_line") : r55, "BUSINESS_LINE_REGULAR")) {
                    in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
                    LambdaSubscriber lambdaSubscriber = eVar.q;
                    if (lambdaSubscriber != null) {
                        boolean zIsDisposed = lambdaSubscriber.isDisposed();
                        ?? r5 = lambdaSubscriber;
                        if (zIsDisposed) {
                            r5 = r55;
                        }
                        if (r5 != 0) {
                            SubscriptionHelper.cancel(r5);
                        }
                    }
                    dagger.a aVar4 = eVar.r;
                    if (aVar4 == null) {
                        Intrinsics.l("listingRefreshUtils");
                        throw r55;
                    }
                    in.swiggy.android.apputils.l lVar2 = (in.swiggy.android.apputils.l) aVar4.get();
                    Integer numC = lVar.c();
                    lVar2.getClass();
                    long jIntValue = numC != null ? numC.intValue() : 0L;
                    if (jIntValue <= 0) {
                        jIntValue = ((Number) lVar2.f30343c.getF87262a()).longValue();
                    }
                    io.reactivex.disposables.b bVarL = io.reactivex.d.q(jIntValue, TimeUnit.SECONDS, eVar.n).l(new in.swiggy.android.payment.services.eligibility.a(new d(eVar, 1), 14), new in.swiggy.android.perfkit.perfprofiling.network.a(3, new i(28)));
                    eVar.q = (LambdaSubscriber) bVarL;
                    eVar.o.b(bVarL);
                }
            } else if (z2 && arrayList3.isEmpty()) {
                eVar.a4(new q("Something went wrong", null, null, null, null, 30));
            }
            Bundle bundle10 = eVar.f57508a;
            if (Intrinsics.e(bundle10 != null ? bundle10.getString("business_line") : r55, "BUSINESS_LINE_REGULAR") && (listF = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).f()) != null && !listF.isEmpty()) {
                HomeConfig homeConfig = (HomeConfig) listF.get(0);
                if (homeConfig instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.f) {
                    in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar3 = (in.swiggy.android.tejas.feature.home.model.pageconfig.f) homeConfig;
                    eVar.I = fVar3;
                    fVar3.y(str);
                    n.w(ViewModelKt.getViewModelScope(eVar), r55, r55, new ReelsViewModel$makeApiCall$1$3$1(eVar, r55), 3);
                }
            }
        } else if ((fVar2 instanceof g) && z2) {
            eVar.a4(((g) fVar2).a());
            observableBoolean.f(true);
        }
        eVar.Q = false;
        if (!eVar.x && z2 && ((Boolean) eVar.y.getF87262a()).booleanValue()) {
            in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(str, (Map) new HashMap(), false));
            eVar.x = true;
        }
        return Unit.f87273a;
    }
}
