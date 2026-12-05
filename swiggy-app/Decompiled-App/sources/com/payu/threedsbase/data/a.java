package com.payu.threedsbase.data;

import androidx.camera.camera2.internal.l;
import com.payu.threedsbase.enums.CardScheme;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CardScheme f25250a;
    public String b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f25250a == aVar.f25250a && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        CardScheme cardScheme = this.f25250a;
        int iHashCode = (cardScheme == null ? 0 : cardScheme.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CardData(cardScheme=");
        sb.append(this.f25250a);
        sb.append(", threeDSVersion=");
        return l.t(sb, this.b, ')');
    }
}
