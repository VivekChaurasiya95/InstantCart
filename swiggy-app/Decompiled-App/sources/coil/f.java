package coil;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.commons.utils.w;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.text.StringsKt;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.b0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends kotlin.coroutines.a implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13182a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i2) {
        super(a0.f87708a);
        this.f13182a = i2;
        switch (i2) {
            case 4:
                super(a0.f87708a);
                break;
            case 5:
                super(a0.f87708a);
                break;
            case 6:
                super(a0.f87708a);
                break;
            case 7:
                super(a0.f87708a);
                break;
            case 8:
                super(a0.f87708a);
                break;
            case 15:
                super(a0.f87708a);
                break;
            default:
                break;
        }
    }

    @Override // kotlinx.coroutines.b0
    public final void I(Throwable th, CoroutineContext coroutineContext) {
        int iMin;
        switch (this.f13182a) {
            case 2:
                String message = th.getMessage();
                if (message != null && message.length() != 0) {
                    int length = message.length();
                    int i2 = 0;
                    while (i2 < length) {
                        int iQ = StringsKt.Q(message, '\n', i2, 4);
                        if (iQ == -1) {
                            iQ = length;
                        }
                        while (true) {
                            iMin = Math.min(iQ, i2 + 4000);
                            if (Log.isLoggable("PAYU", 2)) {
                                LogInstrumentation.v("PAYU", message.substring(i2, iMin));
                            }
                            if (iMin < iQ) {
                                i2 = iMin;
                            }
                            break;
                        }
                        i2 = iMin + 1;
                    }
                    break;
                }
                break;
            case 4:
                w.l("DeepLinkActivity", th);
                break;
            case 5:
                w.l("DeepLinkActivity", th);
                break;
            case 8:
                w.l("IMLauncherActivity", th);
                break;
            case 9:
                String message2 = th.getMessage();
                w.e("GIFTING_IM_CART", message2 != null ? message2 : "null message");
                break;
            case 10:
                w.e("TicketPurchaseWidgetViewModel", String.valueOf(th.getMessage()));
                break;
            case 11:
                w.l("c", th);
                break;
            case 12:
                w.l("ChatBubbleSoundManager", th);
                break;
            case 13:
                w.l("ChatPollingV2ViewModel", th);
                break;
            case 15:
                in.swiggy.android.feature.ozone.c.f49680h.getClass();
                w.l(in.swiggy.android.feature.ozone.c.f49682j, th);
                break;
            case 16:
                w.l("RatingSampleHalfCardViewModel", th);
                break;
            case 17:
                String message3 = th.getMessage();
                w.e("IGiftingCartState", message3 != null ? message3 : "null message");
                break;
            case 18:
                if (!(th instanceof CancellationException)) {
                    w.l("NudgesManager", th);
                }
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                w.l("e0", th);
                break;
            case 20:
                w.l("LocationPermissionHandlerImpl", th);
                break;
            case 21:
                w.l("j", th);
                break;
            case 22:
                w.l("n", th);
                break;
            case 23:
                w.l("IMCartImprovementUseCase", th);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(h hVar, int i2) {
        super(hVar);
        this.f13182a = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(in.swiggy.android.feature.chatbubble.v2.manager.d dVar) {
        super(a0.f87708a);
        this.f13182a = 12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(in.swiggy.android.feature.chatbubble.v2.viewmodel.a aVar) {
        super(a0.f87708a);
        this.f13182a = 13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(in.swiggy.android.nudgeFramework.d dVar) {
        super(a0.f87708a);
        this.f13182a = 18;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(a0.f87708a);
        this.f13182a = 0;
    }

    private final void U(Throwable th, CoroutineContext coroutineContext) {
    }

    private final void V(Throwable th, CoroutineContext coroutineContext) {
    }

    private final void W(Throwable th, CoroutineContext coroutineContext) {
    }

    private final void X(Throwable th, CoroutineContext coroutineContext) {
    }

    private final void b0(Throwable th, CoroutineContext coroutineContext) {
    }

    private final void f0(Throwable th, CoroutineContext coroutineContext) {
    }

    private final void g0(Throwable th, CoroutineContext coroutineContext) {
    }
}
