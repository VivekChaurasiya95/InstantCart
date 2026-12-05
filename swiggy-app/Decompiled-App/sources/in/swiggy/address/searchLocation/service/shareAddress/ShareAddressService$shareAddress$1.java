package in.swiggy.address.searchLocation.service.shareAddress;

import defpackage.e;
import in.swiggy.android.commons.exceptions.NetworkConnectionException;
import in.swiggy.android.tejas.shareaddress.b;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;

/* JADX INFO: loaded from: classes5.dex */
@c(c = "in.swiggy.address.searchLocation.service.shareAddress.ShareAddressService$shareAddress$1", f = "ShareAddressService.kt", l = {47, 49, 53, 58}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ShareAddressService$shareAddress$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28550a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f28551c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareAddressService$shareAddress$1(a aVar, String str, d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f28551c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new ShareAddressService$shareAddress$1(this.b, this.f28551c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShareAddressService$shareAddress$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x006d, code lost:
    
        if (in.swiggy.address.searchLocation.service.shareAddress.a.a(r6, "Oops! Something went wrong. Please try again later.", in.swiggy.address.searchLocation.service.shareAddress.state.a.b, r7) == r0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007a, code lost:
    
        if (in.swiggy.address.searchLocation.service.shareAddress.a.a(r6, "Looks like you are offline. Please check your internet connection and try again.", in.swiggy.address.searchLocation.service.shareAddress.state.b.b, r7) == r0) goto L35;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        b bVar;
        String message;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f28550a;
        a aVar = this.b;
        try {
            if (i2 == 0) {
                l.b(obj);
                in.swiggy.android.tejas.shareaddress.a aVar2 = (in.swiggy.android.tejas.shareaddress.a) aVar.b.get();
                String str = this.f28551c;
                this.f28550a = 1;
                obj = aVar2.a(str, this);
                if (obj == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                l.b(obj);
            } else {
                if (i2 != 2 && i2 != 3 && i2 != 4) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
            in.swiggy.android.tejas.commons.api.models.a aVar3 = (in.swiggy.android.tejas.commons.api.models.a) obj;
            if (aVar3 != null && (bVar = (b) aVar3.getData()) != null && (message = bVar.getMessage()) != null) {
                j0 j0Var = aVar.f28554d;
                in.swiggy.address.searchLocation.service.shareAddress.state.c cVar = new in.swiggy.address.searchLocation.service.shareAddress.state.c(message);
                this.f28550a = 2;
                if (j0Var.emit(cVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.f87273a;
            }
            return Unit.f87273a;
        } catch (NetworkConnectionException unused) {
            this.f28550a = 3;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused2) {
            this.f28550a = 4;
        }
    }
}
