package com.facebook.appevents.internal;

import android.os.Bundle;
import java.math.BigDecimal;
import java.util.Currency;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigDecimal f16160a;
    public final Currency b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f16161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.facebook.appevents.l f16162d;

    public h(BigDecimal bigDecimal, Currency currency, Bundle bundle, com.facebook.appevents.l lVar) {
        currency.getClass();
        this.f16160a = bigDecimal;
        this.b = currency;
        this.f16161c = bundle;
        this.f16162d = lVar;
    }

    public final Currency a() {
        return this.b;
    }

    public final com.facebook.appevents.l b() {
        return this.f16162d;
    }

    public final Bundle c() {
        return this.f16161c;
    }

    public final BigDecimal d() {
        return this.f16160a;
    }
}
