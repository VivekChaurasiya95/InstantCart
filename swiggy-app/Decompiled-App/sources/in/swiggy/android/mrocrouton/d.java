package in.swiggy.android.mrocrouton;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.cardcontainer.a f57489a;
    public final in.swiggy.android.dls.cardcontainer.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.cardcontainer.a f57490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.cardcontainer.a f57491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.cardcontainer.a f57492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f57493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextColor f57494g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextColor f57495h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextColor f57496i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextColor f57497j;

    public d(in.swiggy.android.dls.cardcontainer.a aVar, in.swiggy.android.dls.cardcontainer.a aVar2, in.swiggy.android.dls.cardcontainer.a aVar3, in.swiggy.android.dls.cardcontainer.a aVar4, in.swiggy.android.dls.cardcontainer.a aVar5, TextColor textColor, TextColor textColor2, TextColor textColor3, TextColor textColor4, TextColor textColor5) {
        textColor.getClass();
        textColor2.getClass();
        textColor3.getClass();
        textColor4.getClass();
        textColor5.getClass();
        this.f57489a = aVar;
        this.b = aVar2;
        this.f57490c = aVar3;
        this.f57491d = aVar4;
        this.f57492e = aVar5;
        this.f57493f = textColor;
        this.f57494g = textColor2;
        this.f57495h = textColor3;
        this.f57496i = textColor4;
        this.f57497j = textColor5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f57489a.equals(dVar.f57489a) && this.b.equals(dVar.b) && this.f57490c.equals(dVar.f57490c) && this.f57491d.equals(dVar.f57491d) && this.f57492e.equals(dVar.f57492e) && this.f57493f == dVar.f57493f && this.f57494g == dVar.f57494g && this.f57495h == dVar.f57495h && this.f57496i == dVar.f57496i && this.f57497j == dVar.f57497j;
    }

    public final int hashCode() {
        return this.f57497j.hashCode() + x0.c(this.f57496i, x0.c(this.f57495h, x0.c(this.f57494g, x0.c(this.f57493f, (this.f57492e.hashCode() + ((this.f57491d.hashCode() + ((this.f57490c.hashCode() + ((this.b.hashCode() + (this.f57489a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MroCroutonThemeConfig(collapsedCardModel=");
        sb.append(this.f57489a);
        sb.append(", singleCardModel=");
        sb.append(this.b);
        sb.append(", clearAllCardModel=");
        sb.append(this.f57490c);
        sb.append(", checkoutAllCardModel=");
        sb.append(this.f57491d);
        sb.append(", avatarCardModel=");
        sb.append(this.f57492e);
        sb.append(", collapsedCheckoutButtonTextColor=");
        sb.append(this.f57493f);
        sb.append(", viewCartButtonTitleTextColor=");
        x0.B(sb, this.f57494g, ", viewCartButtonSubtitleTextColor=", this.f57495h, ", checkoutAllButtonTitleTextColor=");
        sb.append(this.f57496i);
        sb.append(", checkoutAllButtonSubtitleTextColor=");
        sb.append(this.f57497j);
        sb.append(")");
        return sb.toString();
    }
}
