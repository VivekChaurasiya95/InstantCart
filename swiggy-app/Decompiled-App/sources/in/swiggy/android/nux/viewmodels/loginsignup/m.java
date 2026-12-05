package in.swiggy.android.nux.viewmodels.loginsignup;

import android.os.CountDownTimer;
import androidx.databinding.ObservableBoolean;
import defpackage.w;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends CountDownTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f61070a;
    public final /* synthetic */ boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, boolean z) {
        super(25000L, 1000L);
        this.f61070a = nVar;
        this.b = z;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        n nVar = this.f61070a;
        ObservableBoolean observableBoolean = nVar.A2;
        if (!observableBoolean.b) {
            nVar.J4();
        }
        String string = nVar.f4().getString(this.b ? in.swiggy.android.nux_kit.c.call_not_received_question : in.swiggy.android.nux_kit.c.otp_not_received_question);
        if (observableBoolean.b) {
            string = w.m(string, " ", nVar.f4().getString(in.swiggy.android.nux_kit.c.retry_via_text));
        }
        nVar.y1.f(false);
        nVar.b2.f(string);
        nVar.u4();
        ((in.swiggy.android.commons.utils.contextservice.b) nVar.V3()).M(n.class, nVar.f4().getString(in.swiggy.android.nux_kit.c.timer_expired));
        nVar.d2.f(2);
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j2) {
        long j3 = j2 / 1000;
        n nVar = this.f61070a;
        String str = String.format(w.m(nVar.f4().getString(this.b ? in.swiggy.android.nux_kit.c.call_verification_in_progress_message : in.swiggy.android.nux_kit.c.otp_not_received_question), " ", nVar.f4().getString(in.swiggy.android.nux_kit.c.retry_countdown_timer_text)), Arrays.copyOf(new Object[]{Long.valueOf(j3)}, 1));
        nVar.y1.f(false);
        nVar.b2.f(str);
        int i2 = (int) j3;
        if (Intrinsics.e(nVar.c2.b, Boolean.TRUE)) {
            if (i2 % nVar.n2 == 0 || nVar.m2) {
                ((in.swiggy.android.commons.utils.contextservice.b) nVar.V3()).M(n.class, nVar.f4().d(in.swiggy.android.nux_kit.c.enter_otp_within, Integer.valueOf(i2)));
            }
            if (nVar.m2) {
                nVar.m2 = false;
            }
        }
    }
}
