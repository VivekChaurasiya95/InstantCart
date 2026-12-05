package in.swiggy.dls.componentkit.ticket.datamodels;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.widget_item_ticket_info.d;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82201a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f82202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f82203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f82204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CardThemeColor f82205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextColor f82206g;

    public c(String str, String str2, d dVar, List list, String str3, CardThemeColor cardThemeColor, TextColor textColor) {
        list.getClass();
        cardThemeColor.getClass();
        textColor.getClass();
        this.f82201a = str;
        this.b = str2;
        this.f82202c = dVar;
        this.f82203d = list;
        this.f82204e = str3;
        this.f82205f = cardThemeColor;
        this.f82206g = textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f82201a.equals(cVar.f82201a) && this.b.equals(cVar.b) && this.f82202c == cVar.f82202c && Intrinsics.e(this.f82203d, cVar.f82203d) && this.f82204e.equals(cVar.f82204e) && this.f82205f == cVar.f82205f && this.f82206g == cVar.f82206g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f82206g.hashCode() + ((this.f82205f.hashCode() + w.b(l.d((this.f82202c.hashCode() + w.b(this.f82201a.hashCode() * 31, 31, this.b)) * 31, 31, this.f82203d), 31, this.f82204e)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("TicketInfo(headerText=", this.f82201a, ", headerActionText=", this.b, ", onHeaderClick=");
        sbW.append(this.f82202c);
        sbW.append(", offers=");
        sbW.append(this.f82203d);
        sbW.append(", footerText=");
        sbW.append(this.f82204e);
        sbW.append(", ticketBackground=");
        sbW.append(this.f82205f);
        sbW.append(", ctaTextColor=");
        return o6.p(sbW, this.f82206g, ")");
    }
}
