package com.facebook.appevents.internal;

import android.content.Context;
import androidx.compose.ui.node.w1;
import com.facebook.internal.o;
import com.facebook.internal.q;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16138a = 0;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f16139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f16140d;

    public /* synthetic */ a(Context context, String str, long j2) {
        this.b = j2;
        this.f16139c = str;
        this.f16140d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w1 w1Var;
        switch (this.f16138a) {
            case 0:
                long j2 = this.b;
                String str = this.f16139c;
                Context context = (Context) this.f16140d;
                w1 w1Var2 = d.f16149g;
                Long l2 = w1Var2 != null ? (Long) w1Var2.f7905d : null;
                if (d.f16149g == null) {
                    d.f16149g = new w1(Long.valueOf(j2), (Long) null);
                    String str2 = d.f16151i;
                    context.getClass();
                    l.b(context, str, str2);
                } else if (l2 != null) {
                    long jLongValue = j2 - l2.longValue();
                    String str3 = d.f16144a;
                    o oVarB = q.b(com.facebook.k.b());
                    if (jLongValue > (oVarB == null ? 60 : oVarB.b) * 1000) {
                        l.d(str, d.f16149g, d.f16151i);
                        String str4 = d.f16151i;
                        context.getClass();
                        l.b(context, str, str4);
                        d.f16149g = new w1(Long.valueOf(j2), (Long) null);
                    } else if (jLongValue > 1000 && (w1Var = d.f16149g) != null) {
                        w1Var.b++;
                    }
                }
                w1 w1Var3 = d.f16149g;
                if (w1Var3 != null) {
                    w1Var3.f7905d = Long.valueOf(j2);
                }
                w1 w1Var4 = d.f16149g;
                if (w1Var4 != null) {
                    w1Var4.G();
                }
                break;
            default:
                ((CrashlyticsCore) this.f16140d).lambda$log$3(this.b, this.f16139c);
                break;
        }
    }

    public /* synthetic */ a(CrashlyticsCore crashlyticsCore, long j2, String str) {
        this.f16140d = crashlyticsCore;
        this.b = j2;
        this.f16139c = str;
    }
}
