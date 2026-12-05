package in.swiggy.android.blpathways.tutorial;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f30614a;
    public final h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f30615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f30616d;

    public a(i iVar, h hVar, k kVar) {
        j jVar = new j();
        this.f30614a = iVar;
        this.b = hVar;
        this.f30615c = kVar;
        this.f30616d = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(60.0f, 60.0f) == 0 && Float.compare(1.0f, 1.0f) == 0 && this.f30614a.equals(aVar.f30614a) && this.b.equals(aVar.b) && this.f30615c.equals(aVar.f30615c) && this.f30616d.equals(aVar.f30616d);
    }

    public final int hashCode() {
        return this.f30616d.hashCode() + ((this.f30615c.hashCode() + ((this.b.hashCode() + ((this.f30614a.hashCode() + a1.c(1.0f, Float.hashCode(60.0f) * 31, 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "BlPathwaysTutorialConfig(tabSequence=null, curveHeightDp=60.0, animationSpeedMultiplier=1.0, label=" + this.f30614a + ", ctaButton=" + this.b + ", pointer=" + this.f30615c + ", marker=" + this.f30616d + ")";
    }
}
