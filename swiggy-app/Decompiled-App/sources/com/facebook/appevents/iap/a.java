package com.facebook.appevents.iap;

import androidx.appcompat.widget.a1;
import java.util.Currency;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16054a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Currency f16055c;

    public a(String str, double d2, Currency currency) {
        str.getClass();
        currency.getClass();
        this.f16054a = str;
        this.b = d2;
        this.f16055c = currency;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f16054a, aVar.f16054a) && Double.compare(this.b, aVar.b) == 0 && Intrinsics.e(this.f16055c, aVar.f16055c);
    }

    public final int hashCode() {
        return this.f16055c.hashCode() + a1.b(this.b, this.f16054a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "InAppPurchase(eventName=" + this.f16054a + ", amount=" + this.b + ", currency=" + this.f16055c + ')';
    }
}
