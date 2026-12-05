package in.swiggy.android.nux.onboarding.viewmodel;

import android.os.CountDownTimer;
import androidx.databinding.ObservableField;
import in.swiggy.android.nux.viewmodels.loginsignup.n;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends CountDownTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f60984a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f60985c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, String str, String str2, long j2) {
        super(j2, 1000L);
        this.f60984a = jVar;
        this.b = str;
        this.f60985c = str2;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        j jVar = this.f60984a;
        jVar.p0.setValue(in.swiggy.android.dls.compose.superbutton.e.f44492a);
        if (!jVar.b2.b && !jVar.i4()) {
            jVar.I4();
        }
        ObservableField observableField = jVar.Q;
        String str = this.f60985c;
        observableField.f(str);
        jVar.F4(false);
        jVar.P.f(str);
        jVar.W3();
        ((in.swiggy.android.commons.utils.contextservice.b) jVar.Y3()).M(n.class, jVar.d4().getString(in.swiggy.android.nux_kit.c.timer_expired));
        jVar.S.f(2);
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j2) {
        long j3 = j2 / 1000;
        j jVar = this.f60984a;
        jVar.Q.f(jVar.d4().getString(in.swiggy.android.nux_kit.c.get_verification_code_again_in));
        String str = String.format(this.b, Arrays.copyOf(new Object[]{Long.valueOf(j3)}, 1));
        jVar.F4(((in.swiggy.android.nux.loginsignup.ui.otp.f) jVar).e2);
        jVar.P.f(str);
        int i2 = (int) j3;
        if (Intrinsics.e(jVar.R.b, Boolean.TRUE)) {
            if (i2 % jVar.W == 0 || jVar.V) {
                ((in.swiggy.android.commons.utils.contextservice.b) jVar.Y3()).M(n.class, jVar.d4().d(in.swiggy.android.nux_kit.c.enter_otp_within, Integer.valueOf(i2)));
            }
            if (jVar.V) {
                jVar.V = false;
            }
        }
    }
}
