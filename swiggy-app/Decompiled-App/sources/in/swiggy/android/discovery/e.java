package in.swiggy.android.discovery;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.discovery_kit.CollectionType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DiscoveryType f41842a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.restaurant.model.d f41843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CollectionType f41844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LayoutType f41845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.instamart.models.g f41846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f41847g;

    public e(DiscoveryType discoveryType, String str, in.swiggy.android.tejas.feature.restaurant.model.d dVar, CollectionType collectionType, LayoutType layoutType, in.swiggy.android.instamart.models.g gVar, String str2) {
        discoveryType.getClass();
        collectionType.getClass();
        layoutType.getClass();
        str2.getClass();
        this.f41842a = discoveryType;
        this.b = str;
        this.f41843c = dVar;
        this.f41844d = collectionType;
        this.f41845e = layoutType;
        this.f41846f = gVar;
        this.f41847g = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f41842a == eVar.f41842a && this.b.equals(eVar.b) && this.f41843c.equals(eVar.f41843c) && this.f41844d == eVar.f41844d && this.f41845e == eVar.f41845e && this.f41846f.equals(eVar.f41846f) && Intrinsics.e(this.f41847g, eVar.f41847g);
    }

    public final int hashCode() {
        return this.f41847g.hashCode() + ((this.f41846f.hashCode() + ((this.f41845e.hashCode() + ((this.f41844d.hashCode() + ((this.f41843c.hashCode() + w.b(this.f41842a.hashCode() * 31, 31, this.b)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscoveryRequestData(discoveryType=");
        sb.append(this.f41842a);
        sb.append(", collectionId=");
        sb.append(this.b);
        sb.append(", collectionRequest=");
        sb.append(this.f41843c);
        sb.append(", collectionType=");
        sb.append(this.f41844d);
        sb.append(", layoutType=");
        sb.append(this.f41845e);
        sb.append(", instamartRequestData=");
        sb.append(this.f41846f);
        sb.append(", sourceHost=");
        return l.v(sb, this.f41847g, ")");
    }
}
