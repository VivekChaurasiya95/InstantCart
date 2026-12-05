package in.swiggy.android.feature.home.bookinghud;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.basecrouton.models.i f48982a;
    public final in.swiggy.android.feature.collection.compose.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f48983c;

    public a(in.swiggy.dls.componentkit.basecrouton.models.i iVar, in.swiggy.android.feature.collection.compose.b bVar, String str) {
        this.f48982a = iVar;
        this.b = bVar;
        this.f48983c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f48982a.equals(aVar.f48982a) && this.b == aVar.b && this.f48983c.equals(aVar.f48983c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f48983c.hashCode() + ((this.b.hashCode() + (this.f48982a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BookingHudCroutonEntry(dataModel=");
        sb.append(this.f48982a);
        sb.append(", onImpression=");
        sb.append(this.b);
        sb.append(", impressionKey=");
        return l.v(sb, this.f48983c, ")");
    }
}
