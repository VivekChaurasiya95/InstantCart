package in.swiggy.android.swiggylynx.plugin.addressplugin;

import in.swiggy.android.swiggylynx.plugin.location.getLocation.GPSLocationV2RequestPayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.addressplugin.AddressPlugin$processGetGPSLocationV2$1", f = "AddressPlugin.kt", l = {424, 426}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AddressPlugin$processGetGPSLocationV2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64964a;
    public final /* synthetic */ GPSLocationV2RequestPayload b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f64965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f64966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SwiggyLynxWebView f64967e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressPlugin$processGetGPSLocationV2$1(GPSLocationV2RequestPayload gPSLocationV2RequestPayload, d dVar, String str, SwiggyLynxWebView swiggyLynxWebView, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = gPSLocationV2RequestPayload;
        this.f64965c = dVar;
        this.f64966d = str;
        this.f64967e = swiggyLynxWebView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AddressPlugin$processGetGPSLocationV2$1(this.b, this.f64965c, this.f64966d, this.f64967e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddressPlugin$processGetGPSLocationV2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        if (in.swiggy.android.swiggylynx.plugin.addressplugin.d.D(r6, r8, r5, r4, r7) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        if (r6.F(r5, r4, r7) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f64964a;
        if (i2 == 0) {
            l.b(obj);
            GPSLocationV2RequestPayload gPSLocationV2RequestPayload = this.b;
            boolean z = gPSLocationV2RequestPayload.f65401a;
            SwiggyLynxWebView swiggyLynxWebView = this.f64967e;
            String str = this.f64966d;
            d dVar = this.f64965c;
            if (z) {
                this.f64964a = 1;
            } else {
                this.f64964a = 2;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
