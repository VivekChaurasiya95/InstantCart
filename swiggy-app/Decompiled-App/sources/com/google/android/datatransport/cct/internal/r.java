package com.google.android.datatransport.cct.internal;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes.dex */
public final class r extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f16679a;

    public r(Integer num) {
        this.f16679a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        Integer num = this.f16679a;
        r rVar = (r) ((c0) obj);
        if (num == null) {
            return rVar.f16679a == null;
        }
        return num.equals(rVar.f16679a);
    }

    public final int hashCode() {
        Integer num = this.f16679a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return a1.l(new StringBuilder("ExternalPRequestContext{originAssociatedProductId="), this.f16679a, "}");
    }
}
