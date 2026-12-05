package com.swiggy.android.dw.schema.properties;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26139a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26140c;

    public /* synthetic */ c(int i2, String str, String str2, String str3) {
        if ((i2 & 1) == 0) {
            this.f26139a = null;
        } else {
            this.f26139a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f26140c = null;
        } else {
            this.f26140c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f26139a, cVar.f26139a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f26140c, cVar.f26140c);
    }

    public final int hashCode() {
        String str = this.f26139a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f26140c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("Accessibility(contentDescription=", this.f26139a, ", actionLabel=", this.b, ", role="), this.f26140c, ")");
    }
}
