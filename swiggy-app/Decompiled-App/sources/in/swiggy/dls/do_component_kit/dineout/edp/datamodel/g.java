package in.swiggy.dls.do_component_kit.dineout.edp.datamodel;

import defpackage.w;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f82720a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f82721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f82722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f82723e;

    public g(DoTextInfoV2 doTextInfoV2, boolean z, ArrayList arrayList, String str, boolean z2) {
        this.f82720a = doTextInfoV2;
        this.b = z;
        this.f82721c = arrayList;
        this.f82722d = str;
        this.f82723e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f82720a.equals(gVar.f82720a) && this.b == gVar.b && this.f82721c.equals(gVar.f82721c) && Intrinsics.e(this.f82722d, gVar.f82722d) && this.f82723e == gVar.f82723e;
    }

    public final int hashCode() {
        int iC = androidx.activity.a.c(this.f82721c, w.c(this.f82720a.hashCode() * 31, 31, this.b), 31);
        String str = this.f82722d;
        return Boolean.hashCode(this.f82723e) + ((iC + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        boolean z = this.b;
        StringBuilder sb = new StringBuilder("TicketPurchaseTncWidgetDataModel(text=");
        sb.append(this.f82720a);
        sb.append(", isExpanded=");
        sb.append(z);
        sb.append(", textInfoList=");
        sb.append(this.f82721c);
        sb.append(", imgUrl=");
        sb.append(this.f82722d);
        sb.append(", isDisabled=");
        return w.q(sb, this.f82723e, ")");
    }
}
