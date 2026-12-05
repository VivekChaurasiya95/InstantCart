package in.swiggy.address.formV2.statemanagers;

import in.swiggy.address.formV2.data.PoiLabellingXpVariant;
import in.swiggy.address.formV2.statemanagers.common.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.statemanagers.LocationDetailsStateManager$_isValidState$1", f = "LocationDetailsStateManager.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/address/formV2/statemanagers/common/a;", "addressLine1", "addressLine2", "floorState", "", "<anonymous>", "(Lin/swiggy/address/formV2/statemanagers/common/a;Lin/swiggy/address/formV2/statemanagers/common/a;Lin/swiggy/address/formV2/statemanagers/common/a;)Z"}, k = 3, mv = {2, 2, 0})
final class LocationDetailsStateManager$_isValidState$1 extends SuspendLambda implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ in.swiggy.address.formV2.statemanagers.common.a f27881a;
    public /* synthetic */ in.swiggy.address.formV2.statemanagers.common.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ in.swiggy.address.formV2.statemanagers.common.a f27882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PoiLabellingXpVariant f27883d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationDetailsStateManager$_isValidState$1(PoiLabellingXpVariant poiLabellingXpVariant, kotlin.coroutines.d dVar) {
        super(4, dVar);
        this.f27883d = poiLabellingXpVariant;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        LocationDetailsStateManager$_isValidState$1 locationDetailsStateManager$_isValidState$1 = new LocationDetailsStateManager$_isValidState$1(this.f27883d, (kotlin.coroutines.d) obj4);
        locationDetailsStateManager$_isValidState$1.f27881a = (in.swiggy.address.formV2.statemanagers.common.a) obj;
        locationDetailsStateManager$_isValidState$1.b = (in.swiggy.address.formV2.statemanagers.common.a) obj2;
        locationDetailsStateManager$_isValidState$1.f27882c = (in.swiggy.address.formV2.statemanagers.common.a) obj3;
        return locationDetailsStateManager$_isValidState$1.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.address.formV2.statemanagers.common.a aVar = this.f27881a;
        in.swiggy.address.formV2.statemanagers.common.a aVar2 = this.b;
        in.swiggy.address.formV2.statemanagers.common.a aVar3 = this.f27882c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        return Boolean.valueOf(aVar.f27961a.length() > 0 && (aVar.f27967h instanceof y) && (this.f27883d == PoiLabellingXpVariant.CONTROL || (aVar3.f27961a.length() > 0 && (aVar3.f27967h instanceof y))) && (aVar2.f27967h instanceof y));
    }
}
