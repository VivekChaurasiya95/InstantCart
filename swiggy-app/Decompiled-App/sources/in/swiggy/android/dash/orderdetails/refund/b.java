package in.swiggy.android.dash.orderdetails.refund;

import android.content.SharedPreferences;
import com.newrelic.agent.android.Agent;
import in.swiggy.android.dash.orderdetails.viewmodels.c0;
import in.swiggy.android.mvvm.services.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f40840a;
    public final in.swiggy.android.commonsui.view.fonts.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f40841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c0 f40842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f40843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SharedPreferences f40844f;

    public b(k kVar, in.swiggy.android.commonsui.view.fonts.d dVar, a aVar, c0 c0Var, in.swiggy.android.analytics.interfaces.a aVar2, SharedPreferences sharedPreferences) {
        kVar.getClass();
        dVar.getClass();
        aVar.getClass();
        c0Var.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        this.f40840a = kVar;
        this.b = dVar;
        this.f40841c = aVar;
        this.f40842d = c0Var;
        this.f40843e = aVar2;
        this.f40844f = sharedPreferences;
    }

    public final ArrayList a(List list) {
        String refundReceivedText;
        ArrayList arrayListS = androidx.activity.a.s(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.feature.order.refund.b bVar = (in.swiggy.android.tejas.feature.order.refund.b) it.next();
            for (in.swiggy.android.tejas.feature.order.refund.b.a aVar : bVar.getSubRefunds()) {
                arrayListS.add(this.f40842d);
                arrayListS.add(new e(aVar, this.f40840a, this.f40844f));
                int i2 = 0;
                for (Object obj : aVar.getRefundTimeline()) {
                    int i3 = i2 + 1;
                    String status = null;
                    if (i2 < 0) {
                        a0.p();
                        throw null;
                    }
                    in.swiggy.android.tejas.feature.order.refund.b.a.C0121b c0121b = (in.swiggy.android.tejas.feature.order.refund.b.a.C0121b) obj;
                    boolean z = i2 == aVar.getRefundTimeline().size() - 1;
                    String lastUpdatedAt = aVar.getLastUpdatedAt();
                    in.swiggy.android.tejas.feature.order.refund.b.a.C0121b c0121b2 = (in.swiggy.android.tejas.feature.order.refund.b.a.C0121b) CollectionsKt.W(i3, aVar.getRefundTimeline());
                    if (c0121b2 != null) {
                        status = c0121b2.getStatus();
                    }
                    arrayListS.add(new g(c0121b, z, lastUpdatedAt, status, this.f40840a, this.b, this.f40841c, this.f40843e, bVar.getOrderId()));
                    i2 = i3;
                }
                if (!Intrinsics.e(aVar.getRefundMethod(), "SwiggyPay") && ((aVar.getUserInput() == null && (refundReceivedText = aVar.getRefundReceivedText()) != null && refundReceivedText.length() != 0) || Agent.MONO_INSTRUMENTATION_FLAG.equalsIgnoreCase(aVar.getUserInput()))) {
                    arrayListS.add(new d(bVar, aVar, this.f40840a, this.b, this.f40841c, this.f40843e));
                }
            }
        }
        return arrayListS;
    }
}
