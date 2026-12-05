package com.wibmo.threeds2.sdk.ui;

import android.os.CountDownTimer;
import android.widget.TextView;
import androidx.databinding.ObservableField;
import in.swiggy.android.commonsui.view.ExpirationTimerView;
import in.swiggy.android.track.v4.viewmodels.widgetvm.d0;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends CountDownTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27249a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(Object obj, long j2, int i2) {
        super(j2, 1000L);
        this.f27249a = i2;
        this.b = obj;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        int i2 = this.f27249a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((ChallengeNativeActivity) obj).v2 = 0L;
                return;
            case 1:
                ExpirationTimerView expirationTimerView = (ExpirationTimerView) obj;
                expirationTimerView.q(0L);
                in.swiggy.android.commonsui.view.b bVar = expirationTimerView.f32721h;
                if (bVar != null) {
                    bVar.a();
                    return;
                }
                return;
            case 2:
                in.swiggy.android.lottieloader.l lVar = (in.swiggy.android.lottieloader.l) obj;
                CountDownTimer countDownTimer = lVar.t;
                if (countDownTimer != null) {
                    countDownTimer.start();
                }
                ObservableField observableField = lVar.q;
                ArrayList arrayList = lVar.o;
                int i3 = lVar.p;
                lVar.p = i3 + 1;
                observableField.f(arrayList.get(i3 % arrayList.size()));
                return;
            case 3:
                in.swiggy.android.mvvm.viewmodels.location.d dVar = (in.swiggy.android.mvvm.viewmodels.location.d) obj;
                dVar.C1.f(true);
                g gVar = dVar.K;
                if (gVar == null) {
                    Intrinsics.l("countTimer");
                    throw null;
                }
                gVar.cancel();
                dVar.U1.f(true);
                return;
            case 4:
                d0 d0Var = (d0) obj;
                d0Var.F = d0Var.G;
                d0Var.V = null;
                d0Var.W.setValue(d0Var.V3());
                Function0 function0 = d0Var.f67679m;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            default:
                ((in.swiggy.matchhours.ui.countdown.b) obj).b.invoke();
                return;
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j2) {
        int i2 = this.f27249a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ChallengeNativeActivity challengeNativeActivity = (ChallengeNativeActivity) obj;
                TextView textView = challengeNativeActivity.m2;
                StringBuilder sb = new StringBuilder("This page will timeout after ");
                long j3 = j2 / 60000;
                sb.append(String.format("%02d:%02d", Long.valueOf(j3 - TimeUnit.HOURS.toMinutes(j2 / 3600000)), Long.valueOf((j2 / 1000) - TimeUnit.MINUTES.toSeconds(j3))));
                sb.append(" minutes");
                textView.setText(sb.toString());
                challengeNativeActivity.w2 = j2;
                break;
            case 1:
                int i3 = ExpirationTimerView.f32720k;
                ((ExpirationTimerView) obj).q(j2);
                break;
            case 2:
            case 3:
                break;
            case 4:
                d0 d0Var = (d0) obj;
                d0Var.F++;
                d0Var.W.setValue(d0Var.V3());
                break;
            default:
                ((in.swiggy.matchhours.ui.countdown.b) obj).f85297a.setText(in.swiggy.android.dovoucher.di.a.j(j2));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(long j2, ExpirationTimerView expirationTimerView, long j3) {
        super(j2, j3);
        this.f27249a = 1;
        this.b = expirationTimerView;
    }

    private final void a(long j2) {
    }

    private final void b(long j2) {
    }
}
