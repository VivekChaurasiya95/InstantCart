package in.swiggy.android.widget.discovery.card.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70471a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f70473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f70474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f70475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f70476g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f70477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f70478i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f70479j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p f70480k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p f70481l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q f70482m;
    public final o n;

    public s(String str, String str2, String str3, String str4, String str5, String str6, int i2, boolean z, boolean z2, r rVar, p pVar, p pVar2, q qVar, o oVar) {
        str.getClass();
        str3.getClass();
        this.f70471a = str;
        this.b = str2;
        this.f70472c = str3;
        this.f70473d = str4;
        this.f70474e = str5;
        this.f70475f = str6;
        this.f70476g = i2;
        this.f70477h = z;
        this.f70478i = z2;
        this.f70479j = rVar;
        this.f70480k = pVar;
        this.f70481l = pVar2;
        this.f70482m = qVar;
        this.n = oVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.e(this.f70471a, sVar.f70471a) && this.b.equals(sVar.b) && Intrinsics.e(this.f70472c, sVar.f70472c) && this.f70473d.equals(sVar.f70473d) && this.f70474e.equals(sVar.f70474e) && this.f70475f.equals(sVar.f70475f) && this.f70476g == sVar.f70476g && this.f70477h == sVar.f70477h && this.f70478i == sVar.f70478i && Intrinsics.e(this.f70479j, sVar.f70479j) && Intrinsics.e(this.f70480k, sVar.f70480k) && Intrinsics.e(this.f70481l, sVar.f70481l) && Intrinsics.e(this.f70482m, sVar.f70482m) && Intrinsics.e(this.n, sVar.n);
    }

    public final int hashCode() {
        int iC = w.c(w.c(androidx.camera.camera2.internal.l.b(this.f70476g, w.b(w.b(w.b(w.b(w.b(this.f70471a.hashCode() * 31, 31, this.b), 31, this.f70472c), 31, this.f70473d), 31, this.f70474e), 31, this.f70475f), 31), 31, this.f70477h), 31, this.f70478i);
        r rVar = this.f70479j;
        int iHashCode = (iC + (rVar == null ? 0 : rVar.hashCode())) * 31;
        p pVar = this.f70480k;
        int iHashCode2 = (iHashCode + (pVar == null ? 0 : pVar.hashCode())) * 31;
        p pVar2 = this.f70481l;
        int iHashCode3 = (iHashCode2 + (pVar2 == null ? 0 : pVar2.hashCode())) * 31;
        q qVar = this.f70482m;
        int iHashCode4 = (iHashCode3 + (qVar == null ? 0 : qVar.hashCode())) * 31;
        o oVar = this.n;
        return iHashCode4 + (oVar != null ? oVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("DiscoveryVideoUiModel(id=", this.f70471a, ", restaurantId=", this.b, ", thumbnailUrl=");
        androidx.compose.ui.unit.a.z(sbW, this.f70472c, ", videoUrl=", this.f70473d, ", ctaType=");
        androidx.compose.ui.unit.a.z(sbW, this.f70474e, ", ctaLink=", this.f70475f, ", playbackTimeSeconds=");
        com.swiggy.gandalf.widgets.v2.h.B(sbW, this.f70476g, ", initiallyMuted=", this.f70477h, ", showMuteButton=");
        sbW.append(this.f70478i);
        sbW.append(", muteIcon=");
        sbW.append(this.f70479j);
        sbW.append(", topGradient=");
        sbW.append(this.f70480k);
        sbW.append(", bottomGradient=");
        sbW.append(this.f70481l);
        sbW.append(", mediaOverlay=");
        sbW.append(this.f70482m);
        sbW.append(", footerOverlay=");
        sbW.append(this.n);
        sbW.append(")");
        return sbW.toString();
    }
}
