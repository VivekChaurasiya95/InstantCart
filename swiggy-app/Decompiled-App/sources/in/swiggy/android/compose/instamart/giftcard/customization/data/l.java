package in.swiggy.android.compose.instamart.giftcard.customization.data;

import in.swiggy.android.compose.screen.host.CustomizeItemWidget;
import in.swiggy.android.tejas.im.configs.CustomizeItemCardEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.e f33218a;
    public final in.swiggy.koordinates.compass.core.b b;

    public l(in.swiggy.android.instamart.repository.e eVar, in.swiggy.koordinates.compass.core.b bVar) {
        eVar.getClass();
        bVar.getClass();
        this.f33218a = eVar;
        this.b = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(k kVar, ContinuationImpl continuationImpl) {
        GetGiftCardCustomizationMndUseCase$invoke$1 getGiftCardCustomizationMndUseCase$invoke$1;
        if (continuationImpl instanceof GetGiftCardCustomizationMndUseCase$invoke$1) {
            getGiftCardCustomizationMndUseCase$invoke$1 = (GetGiftCardCustomizationMndUseCase$invoke$1) continuationImpl;
            int i2 = getGiftCardCustomizationMndUseCase$invoke$1.f33188c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                getGiftCardCustomizationMndUseCase$invoke$1.f33188c = i2 - Integer.MIN_VALUE;
            } else {
                getGiftCardCustomizationMndUseCase$invoke$1 = new GetGiftCardCustomizationMndUseCase$invoke$1(this, continuationImpl);
            }
        } else {
            getGiftCardCustomizationMndUseCase$invoke$1 = new GetGiftCardCustomizationMndUseCase$invoke$1(this, continuationImpl);
        }
        Object objK = getGiftCardCustomizationMndUseCase$invoke$1.f33187a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = getGiftCardCustomizationMndUseCase$invoke$1.f33188c;
        if (i3 == 0) {
            kotlin.l.b(objK);
            in.swiggy.koordinates.compass.impl.c cVar = (in.swiggy.koordinates.compass.impl.c) this.b;
            kotlinx.coroutines.flow.n nVarD = in.swiggy.android.instamart.repository.e.d(this.f33218a, "mxn", ((in.swiggy.koordinates.compass.core.dataModels.j) cVar.f85010f.getValue()).f84864a.f85061a, ((in.swiggy.koordinates.compass.core.dataModels.j) cVar.f85010f.getValue()).f84864a.b, null, null, null, "gift_card_customization", null, kotlin.collections.p0.g(new Pair("mxn.product_customization.spin_id", kVar.f33214a), new Pair("mxn.product_customization.product_type", "PRODUCT_TYPE_DIGITAL_GIFT_CARD")), 568);
            getGiftCardCustomizationMndUseCase$invoke$1.f33188c = 1;
            objK = kotlinx.coroutines.flow.i.k(nVarD, getGiftCardCustomizationMndUseCase$invoke$1);
            if (objK == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objK);
        }
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objK;
        if (!(fVar instanceof in.swiggy.android.tejas.h)) {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            kotlin.k kVar2 = Result.b;
            in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
            return new Result.Failure(new GetGiftCardCustomizationMndUseCase$GiftCardCustomizationException(gVar.a(), gVar.c()));
        }
        List listI = ((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c()).i();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listI) {
            if (obj instanceof CustomizeItemCardEntity) {
                arrayList.add(obj);
            }
        }
        CustomizeItemCardEntity customizeItemCardEntity = (CustomizeItemCardEntity) CollectionsKt.firstOrNull(arrayList);
        if (customizeItemCardEntity == null) {
            kotlin.k kVar3 = Result.b;
            return new Result.Failure(new Exception("No gift card customization payload in response"));
        }
        String data = customizeItemCardEntity.getData();
        try {
            kotlin.k kVar4 = Result.b;
            CustomizeItemWidget customizeItemWidgetA = s.a(data);
            if (customizeItemWidgetA != null) {
                return customizeItemWidgetA;
            }
            throw new Exception("Invalid gift card customization payload");
        } catch (Throwable th) {
            kotlin.k kVar5 = Result.b;
            return new Result.Failure(th);
        }
    }
}
