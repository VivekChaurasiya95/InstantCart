package in.swiggy.android.atlas.map;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f30477a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f30478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f30479d;

    public a(double d2, double d3, double d4, double d5) {
        this.f30477a = d2;
        this.b = d3;
        this.f30478c = d4;
        this.f30479d = d5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Double.compare(this.f30477a, aVar.f30477a) == 0 && Double.compare(this.b, aVar.b) == 0 && Double.compare(this.f30478c, aVar.f30478c) == 0 && Double.compare(this.f30479d, aVar.f30479d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f30479d) + a1.b(this.f30478c, a1.b(this.b, Double.hashCode(this.f30477a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbP = a1.p("MapDottedLine(startLatitude=", ", startLongitude=", this.f30477a);
        sbP.append(this.b);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbP, ", endLatitude=", this.f30478c, ", endLongitude=");
        return com.airbnb.lottie.compose.a.p(sbP, this.f30479d, ")");
    }
}
