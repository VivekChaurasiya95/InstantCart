package com.google.android.gms.measurement.internal;

import in.swiggy.android.track.views.SavingsFlipTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21648a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f21649c;

    public u(long j2, io.reactivex.internal.operators.flowable.o0 o0Var) {
        this.f21648a = 5;
        this.b = j2;
        this.f21649c = o0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f21648a;
        long j2 = this.b;
        Object obj = this.f21649c;
        switch (i2) {
            case 0:
                ((b) obj).D(j2);
                break;
            case 1:
                q2 q2Var = (q2) obj;
                ((f1) q2Var.b).h().z(j2);
                q2Var.f21578f = null;
                break;
            case 2:
                com.google.android.material.datepicker.i iVar = (com.google.android.material.datepicker.i) obj;
                iVar.f22079a.setError(String.format(iVar.f22081d, in.swiggy.android.widget.griddishfirst.view.di.a.w(j2)));
                iVar.a();
                break;
            case 3:
                SavingsFlipTextView savingsFlipTextView = (SavingsFlipTextView) obj;
                Integer num = savingsFlipTextView.f67889g;
                if (savingsFlipTextView.isAttachedToWindow() && savingsFlipTextView.b && savingsFlipTextView.f67884a.size() >= 2) {
                    if (num == null || num.intValue() > 0) {
                        if (savingsFlipTextView.f67892j == null) {
                            int size = (savingsFlipTextView.f67888f + 1) % savingsFlipTextView.f67884a.size();
                            savingsFlipTextView.f67888f = size;
                            savingsFlipTextView.a((in.swiggy.android.track.v4.data.savingswidget.model.b) savingsFlipTextView.f67884a.get(size), true);
                            if (num != null) {
                                int iIntValue = num.intValue() - 1;
                                savingsFlipTextView.f67889g = Integer.valueOf(iIntValue);
                                if (iIntValue <= 0) {
                                }
                            }
                            savingsFlipTextView.postDelayed(this, j2);
                        } else {
                            savingsFlipTextView.postOnAnimation(this);
                        }
                    }
                    break;
                }
                break;
            case 4:
                ((org.reactivestreams.c) obj).request(j2);
                break;
            default:
                ((io.reactivex.internal.operators.flowable.o0) obj).a(j2);
                break;
        }
    }

    public /* synthetic */ u(Object obj, long j2, int i2) {
        this.f21648a = i2;
        this.b = j2;
        this.f21649c = obj;
    }
}
