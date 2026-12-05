package com.swiggy.android.dw.expression;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f25451a;

    public n(ArrayList arrayList) {
        this.f25451a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n) && this.f25451a.equals(((n) obj).f25451a);
    }

    public final int hashCode() {
        return this.f25451a.hashCode();
    }

    public final String toString() {
        return com.appsflyer.internal.k.i("ArrayValue(value=", ")", this.f25451a);
    }
}
