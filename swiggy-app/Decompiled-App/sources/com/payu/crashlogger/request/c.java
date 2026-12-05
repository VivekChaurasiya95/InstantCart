package com.payu.crashlogger.request;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f25110a;

    public c(ArrayList arrayList) {
        this.f25110a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f25110a.equals(((c) obj).f25110a);
    }

    public final int hashCode() {
        return this.f25110a.hashCode();
    }

    public final String toString() {
        return "Exception(values=" + this.f25110a + ')';
    }
}
