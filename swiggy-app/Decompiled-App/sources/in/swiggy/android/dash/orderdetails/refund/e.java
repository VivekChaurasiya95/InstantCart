package in.swiggy.android.dash.orderdetails.refund;

import android.content.SharedPreferences;
import in.swiggy.android.dash.l;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements in.swiggy.android.dash.c {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final SimpleDateFormat f40855m = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.order.refund.b.a f40856a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f40857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f40858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f40859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f40860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f40861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f40862h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f40863i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f40864j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f40865k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f40866l;

    public e(in.swiggy.android.tejas.feature.order.refund.b.a aVar, k kVar, SharedPreferences sharedPreferences) {
        String strA;
        aVar.getClass();
        kVar.getClass();
        sharedPreferences.getClass();
        this.f40856a = aVar;
        this.b = "SwiggyPay".equalsIgnoreCase(aVar.getRefundMethod());
        boolean zEqualsIgnoreCase = "completed".equalsIgnoreCase(aVar.getRefundStatus());
        this.f40857c = zEqualsIgnoreCase;
        String updatedTat = aVar.getUpdatedTat();
        boolean z = false;
        boolean z2 = updatedTat == null || updatedTat.length() == 0;
        String string = sharedPreferences.getString("android_refund_label_to", "To:");
        String strA2 = "";
        this.f40858d = string == null ? "" : string;
        String refundDelayedText = aVar.getRefundDelayedText();
        this.f40859e = refundDelayedText == null ? kVar.getString(l.refund_delayed_message) : refundDelayedText;
        this.f40860f = !z2 ? kVar.getString(l.refund_delayed) : kVar.getString(l.refund_processing);
        if (!z2 && !zEqualsIgnoreCase) {
            z = true;
        }
        this.f40861g = z;
        this.f40862h = Order.ORDER_STATUS_PROCESSING.equalsIgnoreCase(aVar.getRefundStatus());
        String lastUpdatedAt = aVar.getLastUpdatedAt();
        SimpleDateFormat simpleDateFormat = f40855m;
        String strA3 = in.swiggy.android.tejas.utils.d.a("dd MMM, yyyy", Long.valueOf(simpleDateFormat.parse(lastUpdatedAt).getTime()));
        strA3.getClass();
        this.f40863i = strA3;
        if (!zEqualsIgnoreCase || z2) {
            strA = in.swiggy.android.tejas.utils.d.a("dd MMM, yyyy", Long.valueOf(simpleDateFormat.parse(aVar.getExpectedBy()).getTime()));
            strA.getClass();
        } else {
            strA = in.swiggy.android.tejas.utils.d.a("dd MMM, yyyy", Long.valueOf(simpleDateFormat.parse(aVar.getUpdatedTat()).getTime()));
            strA.getClass();
        }
        this.f40864j = strA;
        String string2 = sharedPreferences.getString("android_refund_label_expected", "Expected by:");
        this.f40865k = string2 == null ? "" : string2;
        if (updatedTat != null && updatedTat.length() != 0) {
            strA2 = in.swiggy.android.tejas.utils.d.a("dd MMM, yyyy", Long.valueOf(simpleDateFormat.parse(updatedTat).getTime()));
            strA2.getClass();
        }
        this.f40866l = strA2;
    }

    @Override // in.swiggy.android.dash.c, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
