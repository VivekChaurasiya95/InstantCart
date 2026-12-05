package in.swiggy.address.searchLocation.sources.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.address.searchLocation.sources.common.ItemBackground;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.google.googleplacesearch.model.a f28583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f28585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.icon.compose.b f28586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f28587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ItemBackground f28588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f28589i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(in.swiggy.android.tejas.feature.google.googleplacesearch.model.a aVar, String str, String str2, in.swiggy.android.dls.icon.compose.b bVar, int i2, ItemBackground itemBackground, boolean z) {
        super("SearchAddressItem");
        aVar.getClass();
        str.getClass();
        str2.getClass();
        bVar.getClass();
        itemBackground.getClass();
        this.f28583c = aVar;
        this.f28584d = str;
        this.f28585e = str2;
        this.f28586f = bVar;
        this.f28587g = i2;
        this.f28588h = itemBackground;
        this.f28589i = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f28583c, hVar.f28583c) && Intrinsics.e(this.f28584d, hVar.f28584d) && Intrinsics.e(this.f28585e, hVar.f28585e) && Intrinsics.e(this.f28586f, hVar.f28586f) && this.f28587g == hVar.f28587g && this.f28588h == hVar.f28588h && this.f28589i == hVar.f28589i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f28589i) + ((this.f28588h.hashCode() + l.b(this.f28587g, (this.f28586f.hashCode() + w.b(w.b(this.f28583c.hashCode() * 31, 31, this.f28584d), 31, this.f28585e)) * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchAddressItem(place=");
        sb.append(this.f28583c);
        sb.append(", title=");
        sb.append(this.f28584d);
        sb.append(", description=");
        sb.append(this.f28585e);
        sb.append(", icon=");
        sb.append(this.f28586f);
        sb.append(", sourcePosition=");
        sb.append(this.f28587g);
        sb.append(", itemBackground=");
        sb.append(this.f28588h);
        sb.append(", showDivider=");
        return w.q(sb, this.f28589i, ")");
    }
}
