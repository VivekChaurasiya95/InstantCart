package in.swiggy.android.mvvm.home;

import in.swiggy.android.swiggylynx.plugins.payment.paymentcoreplugin.paymentpending.PaymentPendingRequestPayload;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class j extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57583a;
    public final HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PaymentPendingRequestPayload f57584c;

    public j(String str, HashMap map, PaymentPendingRequestPayload paymentPendingRequestPayload) {
        this.f57583a = str;
        this.b = map;
        this.f57584c = paymentPendingRequestPayload;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            return this.f57583a.equals(jVar.f57583a) && this.b.equals(jVar.b) && this.f57584c == jVar.f57584c;
        }
        return false;
    }

    public final int hashCode() {
        return this.f57584c.hashCode() + ((this.b.hashCode() + (this.f57583a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DoWebPaymentConfirmOrderCall(url=" + this.f57583a + ", updatedHeaders=" + this.b + ", payload=" + this.f57584c + ")";
    }
}
