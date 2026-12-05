package in.swiggy.dls.do_component_kit.dineout.edp.datamodel;

import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f82724a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.jvm.functions.e f82725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.jvm.functions.c f82726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f82727e;

    public h(List list, boolean z, kotlin.jvm.functions.e eVar, kotlin.jvm.functions.c cVar, boolean z2) {
        list.getClass();
        this.f82724a = list;
        this.b = z;
        this.f82725c = eVar;
        this.f82726d = cVar;
        this.f82727e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f82724a, hVar.f82724a) && this.b == hVar.b && this.f82725c.equals(hVar.f82725c) && this.f82726d.equals(hVar.f82726d) && this.f82727e == hVar.f82727e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f82727e) + ((this.f82726d.hashCode() + ((this.f82725c.hashCode() + w.c(this.f82724a.hashCode() * 31, 31, this.b)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TicketPurchaseWidgetDataModel(tickets=");
        sb.append(this.f82724a);
        sb.append(", isMultiSelectionEnabled=");
        sb.append(this.b);
        sb.append(", onIncrementClick=");
        sb.append(this.f82725c);
        sb.append(", onDecrementClick=");
        sb.append(this.f82726d);
        sb.append(", isExpanded=");
        return w.q(sb, this.f82727e, ")");
    }
}
