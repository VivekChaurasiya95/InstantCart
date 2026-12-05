package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82531a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f82533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f82534e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f82535f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashMap f82536g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f82537h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f82538i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f82539j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Integer f82540k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.dataencryption.c f82541l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f82542m;
    public boolean n;

    public c(String str, String str2, String str3, String str4, int i2, f fVar, LinkedHashMap linkedHashMap, String str5, String str6, String str7, Integer num, in.swiggy.android.dataencryption.c cVar, boolean z) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        str6.getClass();
        this.f82531a = str;
        this.b = str2;
        this.f82532c = str3;
        this.f82533d = str4;
        this.f82534e = i2;
        this.f82535f = fVar;
        this.f82536g = linkedHashMap;
        this.f82537h = str5;
        this.f82538i = str6;
        this.f82539j = str7;
        this.f82540k = num;
        this.f82541l = cVar;
        this.f82542m = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (Intrinsics.e(this.f82531a, cVar.f82531a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f82532c, cVar.f82532c) && Intrinsics.e(this.f82533d, cVar.f82533d) && this.f82534e == cVar.f82534e && this.f82535f.equals(cVar.f82535f) && this.f82536g.equals(cVar.f82536g) && Intrinsics.e(this.f82537h, cVar.f82537h) && Intrinsics.e(this.f82538i, cVar.f82538i) && Intrinsics.e(this.f82539j, cVar.f82539j) && this.f82540k.equals(cVar.f82540k) && this.f82541l == cVar.f82541l && this.f82542m == cVar.f82542m) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iB = w.b(w.b((this.f82536g.hashCode() + ((this.f82535f.hashCode() + l.b(this.f82534e, w.b(w.b(w.b(this.f82531a.hashCode() * 31, 31, this.b), 31, this.f82532c), 31, this.f82533d), 31)) * 961)) * 31, 31, this.f82537h), 31, this.f82538i);
        String str = this.f82539j;
        return Boolean.hashCode(this.f82542m) + ((this.f82541l.hashCode() + com.swiggy.gandalf.widgets.v2.h.d(this.f82540k, (iB + (str == null ? 0 : str.hashCode())) * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("BuyDealSlotsDataModel(id=", this.f82531a, ", time=", this.b, ", groupName=");
        androidx.compose.ui.unit.a.z(sbW, this.f82532c, ", slotTimeInMillis=", this.f82533d, ", availableInventoryCount=");
        sbW.append(this.f82534e);
        sbW.append(", slotStyle=");
        sbW.append(this.f82535f);
        sbW.append(", reminderNote=, ticketIdCtx=");
        sbW.append(this.f82536g);
        sbW.append(", subText=");
        sbW.append(this.f82537h);
        sbW.append(", primeTag=");
        androidx.compose.ui.unit.a.z(sbW, this.f82538i, ", primeTagColor=", this.f82539j, ", primeTagColorDisabled=");
        sbW.append(this.f82540k);
        sbW.append(", scrollToOffers=");
        sbW.append(this.f82541l);
        sbW.append(", isDefaultSelected=");
        return w.q(sbW, this.f82542m, ")");
    }
}
