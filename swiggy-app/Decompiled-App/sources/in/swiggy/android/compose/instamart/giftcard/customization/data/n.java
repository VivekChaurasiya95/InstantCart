package in.swiggy.android.compose.instamart.giftcard.customization.data;

import in.swiggy.android.compose.instamart.giftcard.customization.GiftCardCustomizationLaunchParams;
import in.swiggy.android.compose.screen.host.CustomizeItemWidget;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f33220a;

    public n(l lVar) {
        this.f33220a = lVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(GiftCardCustomizationLaunchParams giftCardCustomizationLaunchParams, ContinuationImpl continuationImpl) {
        GiftCardCustomizationRepository$fetch$1 giftCardCustomizationRepository$fetch$1;
        if (continuationImpl instanceof GiftCardCustomizationRepository$fetch$1) {
            giftCardCustomizationRepository$fetch$1 = (GiftCardCustomizationRepository$fetch$1) continuationImpl;
            int i2 = giftCardCustomizationRepository$fetch$1.f33190c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                giftCardCustomizationRepository$fetch$1.f33190c = i2 - Integer.MIN_VALUE;
            } else {
                giftCardCustomizationRepository$fetch$1 = new GiftCardCustomizationRepository$fetch$1(this, continuationImpl);
            }
        } else {
            giftCardCustomizationRepository$fetch$1 = new GiftCardCustomizationRepository$fetch$1(this, continuationImpl);
        }
        Object obj = giftCardCustomizationRepository$fetch$1.f33189a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = giftCardCustomizationRepository$fetch$1.f33190c;
        if (i3 != 0) {
            if (i3 == 1) {
                kotlin.l.b(obj);
                return ((Result) obj).f87264a;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        CustomizeItemWidget customizeItemWidget = giftCardCustomizationLaunchParams.f33177c;
        if (customizeItemWidget != null) {
            kotlin.k kVar = Result.b;
            return customizeItemWidget;
        }
        String str = giftCardCustomizationLaunchParams.f33176a;
        giftCardCustomizationRepository$fetch$1.f33190c = 1;
        Object objB = b(str, giftCardCustomizationRepository$fetch$1);
        return objB == obj2 ? obj2 : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, ContinuationImpl continuationImpl) {
        GiftCardCustomizationRepository$fetchFromApi$1 giftCardCustomizationRepository$fetchFromApi$1;
        if (continuationImpl instanceof GiftCardCustomizationRepository$fetchFromApi$1) {
            giftCardCustomizationRepository$fetchFromApi$1 = (GiftCardCustomizationRepository$fetchFromApi$1) continuationImpl;
            int i2 = giftCardCustomizationRepository$fetchFromApi$1.f33192c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                giftCardCustomizationRepository$fetchFromApi$1.f33192c = i2 - Integer.MIN_VALUE;
            } else {
                giftCardCustomizationRepository$fetchFromApi$1 = new GiftCardCustomizationRepository$fetchFromApi$1(this, continuationImpl);
            }
        } else {
            giftCardCustomizationRepository$fetchFromApi$1 = new GiftCardCustomizationRepository$fetchFromApi$1(this, continuationImpl);
        }
        Object obj = giftCardCustomizationRepository$fetchFromApi$1.f33191a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = giftCardCustomizationRepository$fetchFromApi$1.f33192c;
        if (i3 != 0) {
            if (i3 == 1) {
                kotlin.l.b(obj);
                return ((Result) obj).f87264a;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        k kVar = new k(str);
        giftCardCustomizationRepository$fetchFromApi$1.f33192c = 1;
        Object objA = this.f33220a.a(kVar, giftCardCustomizationRepository$fetchFromApi$1);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
