package in.swiggy.android.compose.screen.host;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class wb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f35840a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f35842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f35843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f35844f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f35845g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f35846h;

    public wb(boolean z, boolean z2, String str, String str2, int i2, float f2, boolean z3, List list) {
        list.getClass();
        this.f35840a = z;
        this.b = z2;
        this.f35841c = str;
        this.f35842d = str2;
        this.f35843e = i2;
        this.f35844f = f2;
        this.f35845g = z3;
        this.f35846h = list;
    }

    public static wb a(wb wbVar, boolean z, boolean z2, String str, int i2, float f2, boolean z3, List list, int i3) {
        if ((i3 & 1) != 0) {
            z = wbVar.f35840a;
        }
        boolean z4 = z;
        if ((i3 & 2) != 0) {
            z2 = wbVar.b;
        }
        boolean z5 = z2;
        String str2 = wbVar.f35841c;
        if ((i3 & 8) != 0) {
            str = wbVar.f35842d;
        }
        String str3 = str;
        if ((i3 & 16) != 0) {
            i2 = wbVar.f35843e;
        }
        int i4 = i2;
        if ((i3 & 32) != 0) {
            f2 = wbVar.f35844f;
        }
        float f3 = f2;
        if ((i3 & 64) != 0) {
            z3 = wbVar.f35845g;
        }
        boolean z6 = z3;
        List list2 = (i3 & 128) != 0 ? wbVar.f35846h : list;
        wbVar.getClass();
        list2.getClass();
        return new wb(z4, z5, str2, str3, i4, f3, z6, list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wb)) {
            return false;
        }
        wb wbVar = (wb) obj;
        return this.f35840a == wbVar.f35840a && this.b == wbVar.b && this.f35841c.equals(wbVar.f35841c) && Intrinsics.e(this.f35842d, wbVar.f35842d) && this.f35843e == wbVar.f35843e && Float.compare(this.f35844f, wbVar.f35844f) == 0 && this.f35845g == wbVar.f35845g && Intrinsics.e(this.f35846h, wbVar.f35846h);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.c(Boolean.hashCode(this.f35840a) * 31, 31, this.b), 31, this.f35841c);
        String str = this.f35842d;
        return this.f35846h.hashCode() + defpackage.w.c(androidx.appcompat.widget.a1.c(this.f35844f, androidx.camera.camera2.internal.l.b(this.f35843e, (iB + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31, this.f35845g);
    }

    public final String toString() {
        StringBuilder sbQ = com.swiggy.assure.v1.x0.q("MenuFabUiState(isVisible=", ", isExpanded=", ", label=", this.f35840a, this.b);
        androidx.compose.ui.unit.a.z(sbQ, this.f35841c, ", selectedItemId=", this.f35842d, ", lottiePlaybackKey=");
        sbQ.append(this.f35843e);
        sbQ.append(", lottieSpeed=");
        sbQ.append(this.f35844f);
        sbQ.append(", isGuiltFreeBrand=");
        sbQ.append(this.f35845g);
        sbQ.append(", items=");
        sbQ.append(this.f35846h);
        sbQ.append(")");
        return sbQ.toString();
    }
}
