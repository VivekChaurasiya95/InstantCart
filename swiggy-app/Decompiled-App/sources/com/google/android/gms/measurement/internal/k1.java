package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Handler;
import android.widget.TextSwitcher;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.SlaTextSwitcher;
import java.util.List;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes4.dex */
public final class k1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21505a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f21507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f21508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f21509f;

    public /* synthetic */ k1(Object obj, Object obj2, Object obj3, Object obj4, long j2, int i2) {
        this.f21505a = i2;
        this.b = obj2;
        this.f21506c = obj3;
        this.f21508e = obj4;
        this.f21507d = j2;
        this.f21509f = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f21505a;
        long j2 = this.f21507d;
        Object obj = this.f21508e;
        Object obj2 = this.f21509f;
        Object obj3 = this.f21506c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj3;
                u3 u3Var = ((h1) obj2).f21450a;
                String str2 = (String) obj4;
                if (str2 != null) {
                    r2 r2Var = new r2((String) obj, str2, j2);
                    u3Var.zzl().v();
                    String str3 = u3Var.F;
                    if (str3 != null) {
                        str3.equals(str);
                    }
                    u3Var.F = str;
                    u3Var.E = r2Var;
                } else {
                    u3Var.zzl().v();
                    String str4 = u3Var.F;
                    if (str4 == null || str4.equals(str)) {
                        u3Var.F = str;
                        u3Var.E = null;
                    }
                }
                break;
            case 1:
                ((x1) obj2).C(this.f21507d, this.f21508e, (String) obj4, (String) obj3);
                break;
            case 2:
                q2 q2Var = (q2) obj2;
                Bundle bundle = (Bundle) obj4;
                bundle.remove("screen_name");
                bundle.remove(FirebaseAnalytics.Param.SCREEN_CLASS);
                q2Var.G((r2) obj3, (r2) obj, this.f21507d, true, q2Var.u().F(FirebaseAnalytics.Event.SCREEN_VIEW, bundle, null, false));
                break;
            case 3:
                Ref$IntRef ref$IntRef = (Ref$IntRef) obj4;
                List list = (List) obj3;
                int size = (ref$IntRef.f87427a + 1) % list.size();
                ref$IntRef.f87427a = size;
                ((TextSwitcher) obj).setText((CharSequence) list.get(size));
                if (ref$IntRef.f87427a < list.size() - 1) {
                    ((Handler) obj2).postDelayed(this, j2);
                }
                break;
            default:
                Ref$IntRef ref$IntRef2 = (Ref$IntRef) obj4;
                List list2 = (List) obj3;
                if (ref$IntRef2.f87427a < list2.size()) {
                    ((SlaTextSwitcher) obj).setText(String.valueOf(((Number) list2.get(ref$IntRef2.f87427a)).intValue()));
                    ref$IntRef2.f87427a++;
                    ((Handler) obj2).postDelayed(this, j2);
                }
                break;
        }
    }

    public /* synthetic */ k1(Ref$IntRef ref$IntRef, List list, TextSwitcher textSwitcher, Handler handler, long j2, int i2) {
        this.f21505a = i2;
        this.b = ref$IntRef;
        this.f21506c = list;
        this.f21508e = textSwitcher;
        this.f21509f = handler;
        this.f21507d = j2;
    }
}
