package in.swiggy.android.composer.feature.referral.data;

/* JADX INFO: loaded from: classes5.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38256a = "";
    public final String b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38257c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f38258d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f38259e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f38260f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f38261g = "";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f38256a.equals(oVar.f38256a) && this.b.equals(oVar.b) && this.f38257c.equals(oVar.f38257c) && this.f38258d.equals(oVar.f38258d) && this.f38259e.equals(oVar.f38259e) && this.f38260f.equals(oVar.f38260f) && this.f38261g.equals(oVar.f38261g);
    }

    public final int hashCode() {
        return this.f38261g.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f38256a.hashCode() * 31, 31, this.b), 31, this.f38257c), 31, this.f38258d), 31, this.f38259e), 31, this.f38260f);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("PopReferralStaticConfigModel(starIcon=", this.f38256a, ", allContactErrorImage=", this.b, ", somethingWentWrongErrorImage=");
        androidx.compose.ui.unit.a.z(sbW, this.f38257c, ", noContactsMatchImage=", this.f38258d, ", userAlreadyOnSnaccImage=");
        androidx.compose.ui.unit.a.z(sbW, this.f38259e, ", referLeadingIconV2=", this.f38260f, ", starLeadingIconV2=");
        return androidx.camera.camera2.internal.l.v(sbW, this.f38261g, ")");
    }
}
