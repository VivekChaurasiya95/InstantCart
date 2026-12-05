package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.dls.common_component_kit.model.r;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82523a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f82525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f82526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f82527f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f82528g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f82529h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r f82530i;

    public b(String str, String str2, int i2, boolean z, in.swiggy.android.dls.imageloading.e eVar, int i3, String str3, ArrayList arrayList, r rVar) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f82523a = str;
        this.b = str2;
        this.f82524c = i2;
        this.f82525d = z;
        this.f82526e = eVar;
        this.f82527f = i3;
        this.f82528g = str3;
        this.f82529h = arrayList;
        this.f82530i = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f82523a, bVar.f82523a) && Intrinsics.e(this.b, bVar.b) && this.f82524c == bVar.f82524c && this.f82525d == bVar.f82525d && this.f82526e.equals(bVar.f82526e) && this.f82527f == bVar.f82527f && Intrinsics.e(this.f82528g, bVar.f82528g) && this.f82529h.equals(bVar.f82529h) && this.f82530i.equals(bVar.f82530i);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + ((this.f82530i.hashCode() + androidx.activity.a.c(this.f82529h, w.b(l.b(this.f82527f, o6.a(w.c(l.b(this.f82524c, w.b(this.f82523a.hashCode() * 31, 31, this.b), 31), 31, this.f82525d), 31, this.f82526e), 31), 31, this.f82528g), 31)) * 31);
    }

    public final String toString() {
        boolean z = this.f82525d;
        StringBuilder sbW = w.w("BuyDealSlotGroupDataModel(title=", this.f82523a, ", subtitle=", this.b, ", id=");
        com.swiggy.gandalf.widgets.v2.h.B(sbW, this.f82524c, ", isSlotGroupExpanded=", z, ", iconUrl=");
        sbW.append(this.f82526e);
        sbW.append(", availableInventoryCount=");
        sbW.append(this.f82527f);
        sbW.append(", availableInventoryText=");
        sbW.append(this.f82528g);
        sbW.append(", slots=");
        sbW.append(this.f82529h);
        sbW.append(", slotVisibilityLimiter=");
        sbW.append(this.f82530i);
        sbW.append(", isDefaultSelected=false)");
        return sbW.toString();
    }
}
