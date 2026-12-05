package in.swiggy.android.searchresults;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.payu.threedsui.constants.UIConstant;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchresults.NetworkStatusListener$doActionOnConnectionEstablished$1", f = "NetworkStatusListener.kt", l = {PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class NetworkStatusListener$doActionOnConnectionEstablished$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63881a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.analytics.interfaces.a f63882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f63883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f63884e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkStatusListener$doActionOnConnectionEstablished$1(boolean z, in.swiggy.android.analytics.interfaces.a aVar, String str, Function0 function0, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f63882c = aVar;
        this.f63883d = str;
        this.f63884e = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new NetworkStatusListener$doActionOnConnectionEstablished$1(this.b, this.f63882c, this.f63883d, this.f63884e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NetworkStatusListener$doActionOnConnectionEstablished$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63881a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f63881a = 1;
            if (kotlinx.coroutines.n.l(UIConstant.DOUBLE_CLICK_TIME_INTERVAL, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        if (this.b) {
            AtomicBoolean atomicBoolean = in.swiggy.android.apputils.network.f.f30374a;
            if (!(in.swiggy.android.apputils.network.f.b() instanceof in.swiggy.android.apputils.network.a)) {
                ConnectivityManager connectivityManager = in.swiggy.android.apputils.network.f.f30375c;
                boolean zHasCapability = false;
                if (connectivityManager != null && (activeNetwork = connectivityManager.getActiveNetwork()) != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null) {
                    zHasCapability = networkCapabilities.hasCapability(16);
                }
                if (!zHasCapability) {
                    return Unit.f87273a;
                }
            }
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.f63882c;
        aVar.a(aVar.t(this.f63883d, "impression-auto-retry", "-", 9999));
        this.f63884e.invoke();
        return Unit.f87273a;
    }
}
