package in.swiggy.android.tejas.feature.relayvendor.repository;

import defpackage.e;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.relayvendor.RelayVendorRequest;
import in.swiggy.android.tejas.feature.relayvendor.RelayVerificationOrderRequest;
import in.swiggy.android.tejas.feature.relayvendor.api.IRelayVendorApi;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    public static final String TAG = "CallToDoctorRepository";

    @NotNull
    private final IRelayVendorApi relayVendorApi;

    public b(IRelayVendorApi iRelayVendorApi) {
        this.relayVendorApi = iRelayVendorApi;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(RelayVendorRequest relayVendorRequest, ContinuationImpl continuationImpl) {
        RelayVendorRepository$callRelayVendorApi$1 relayVendorRepository$callRelayVendorApi$1;
        boolean zIsSuccessful;
        if (continuationImpl instanceof RelayVendorRepository$callRelayVendorApi$1) {
            relayVendorRepository$callRelayVendorApi$1 = (RelayVendorRepository$callRelayVendorApi$1) continuationImpl;
            int i2 = relayVendorRepository$callRelayVendorApi$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                relayVendorRepository$callRelayVendorApi$1.label = i2 - Integer.MIN_VALUE;
            } else {
                relayVendorRepository$callRelayVendorApi$1 = new RelayVendorRepository$callRelayVendorApi$1(this, continuationImpl);
            }
        } else {
            relayVendorRepository$callRelayVendorApi$1 = new RelayVendorRepository$callRelayVendorApi$1(this, continuationImpl);
        }
        Object objCallRelayVendorApi = relayVendorRepository$callRelayVendorApi$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = relayVendorRepository$callRelayVendorApi$1.label;
        try {
            if (i3 == 0) {
                l.b(objCallRelayVendorApi);
                if (relayVendorRequest == null) {
                    return Boolean.FALSE;
                }
                IRelayVendorApi iRelayVendorApi = this.relayVendorApi;
                relayVendorRepository$callRelayVendorApi$1.L$0 = null;
                relayVendorRepository$callRelayVendorApi$1.label = 1;
                objCallRelayVendorApi = iRelayVendorApi.callRelayVendorApi(relayVendorRequest, relayVendorRepository$callRelayVendorApi$1);
                if (objCallRelayVendorApi == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objCallRelayVendorApi);
            }
            zIsSuccessful = ((Response) objCallRelayVendorApi).isSuccessful();
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            w.l(TAG, e3);
            zIsSuccessful = false;
        }
        return Boolean.valueOf(zIsSuccessful);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(RelayVerificationOrderRequest relayVerificationOrderRequest, ContinuationImpl continuationImpl) {
        RelayVendorRepository$callRelayVerificationOrderApi$1 relayVendorRepository$callRelayVerificationOrderApi$1;
        boolean zIsSuccessful;
        if (continuationImpl instanceof RelayVendorRepository$callRelayVerificationOrderApi$1) {
            relayVendorRepository$callRelayVerificationOrderApi$1 = (RelayVendorRepository$callRelayVerificationOrderApi$1) continuationImpl;
            int i2 = relayVendorRepository$callRelayVerificationOrderApi$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                relayVendorRepository$callRelayVerificationOrderApi$1.label = i2 - Integer.MIN_VALUE;
            } else {
                relayVendorRepository$callRelayVerificationOrderApi$1 = new RelayVendorRepository$callRelayVerificationOrderApi$1(this, continuationImpl);
            }
        } else {
            relayVendorRepository$callRelayVerificationOrderApi$1 = new RelayVendorRepository$callRelayVerificationOrderApi$1(this, continuationImpl);
        }
        Object objCallRelayVerificationOrderApi = relayVendorRepository$callRelayVerificationOrderApi$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = relayVendorRepository$callRelayVerificationOrderApi$1.label;
        try {
            if (i3 == 0) {
                l.b(objCallRelayVerificationOrderApi);
                if (relayVerificationOrderRequest == null) {
                    return Boolean.FALSE;
                }
                IRelayVendorApi iRelayVendorApi = this.relayVendorApi;
                relayVendorRepository$callRelayVerificationOrderApi$1.L$0 = null;
                relayVendorRepository$callRelayVerificationOrderApi$1.label = 1;
                objCallRelayVerificationOrderApi = iRelayVendorApi.callRelayVerificationOrderApi(relayVerificationOrderRequest, relayVendorRepository$callRelayVerificationOrderApi$1);
                if (objCallRelayVerificationOrderApi == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objCallRelayVerificationOrderApi);
            }
            zIsSuccessful = ((Response) objCallRelayVerificationOrderApi).isSuccessful();
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            w.l(TAG, e3);
            zIsSuccessful = false;
        }
        return Boolean.valueOf(zIsSuccessful);
    }
}
