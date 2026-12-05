package com.swiggy.lynx.plugin.core.showheader;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class i {

    @NotNull
    public static final h Companion = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26991a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f26994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f26995f;

    public i(String str, String str2, String str3, String str4, String str5, int i2, List list) {
        if (33 != (i2 & 33)) {
            a2.b(i2, 33, g.b);
            throw null;
        }
        this.f26991a = str;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f26992c = null;
        } else {
            this.f26992c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f26993d = null;
        } else {
            this.f26993d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f26994e = null;
        } else {
            this.f26994e = str5;
        }
        this.f26995f = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f26991a, iVar.f26991a) && Intrinsics.e(this.b, iVar.b) && Intrinsics.e(this.f26992c, iVar.f26992c) && Intrinsics.e(this.f26993d, iVar.f26993d) && Intrinsics.e(this.f26994e, iVar.f26994e) && Intrinsics.e(this.f26995f, iVar.f26995f);
    }

    public final int hashCode() {
        int iHashCode = this.f26991a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f26992c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f26993d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f26994e;
        return this.f26995f.hashCode() + ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrailingData(title=");
        sb.append(this.f26991a);
        sb.append(", url=");
        sb.append(this.b);
        sb.append(", message=");
        sb.append(this.f26992c);
        sb.append(", iconToken=");
        sb.append(this.f26993d);
        sb.append(", iconImgId=");
        sb.append(this.f26994e);
        sb.append(", buttonLabels=");
        return androidx.activity.a.p(sb, this.f26995f, ')');
    }
}
