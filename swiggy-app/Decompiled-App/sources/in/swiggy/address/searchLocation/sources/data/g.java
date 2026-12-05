package in.swiggy.address.searchLocation.sources.data;

import android.location.Location;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.address.searchLocation.sources.common.ItemBackground;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b f28575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f28577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Location f28578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f28579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dls.icon.compose.b f28580h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ItemBackground f28581i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f28582j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar, String str, String str2, Location location, int i2, in.swiggy.android.dls.icon.compose.b bVar2, ItemBackground itemBackground, boolean z) {
        super("SavedSearchAddressItem");
        bVar.getClass();
        str.getClass();
        str2.getClass();
        bVar2.getClass();
        itemBackground.getClass();
        this.f28575c = bVar;
        this.f28576d = str;
        this.f28577e = str2;
        this.f28578f = location;
        this.f28579g = i2;
        this.f28580h = bVar2;
        this.f28581i = itemBackground;
        this.f28582j = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f28575c, gVar.f28575c) && Intrinsics.e(this.f28576d, gVar.f28576d) && Intrinsics.e(this.f28577e, gVar.f28577e) && Intrinsics.e(this.f28578f, gVar.f28578f) && this.f28579g == gVar.f28579g && Intrinsics.e(this.f28580h, gVar.f28580h) && this.f28581i == gVar.f28581i && this.f28582j == gVar.f28582j;
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.f28575c.hashCode() * 31, 31, this.f28576d), 31, this.f28577e);
        Location location = this.f28578f;
        return Boolean.hashCode(this.f28582j) + ((this.f28581i.hashCode() + ((this.f28580h.hashCode() + l.b(this.f28579g, (iB + (location == null ? 0 : location.hashCode())) * 31, 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SavedSearchAddressItem(place=" + this.f28575c + ", title=" + this.f28576d + ", description=" + this.f28577e + ", latLng=" + this.f28578f + ", sourcePosition=" + this.f28579g + ", icon=" + this.f28580h + ", itemBackground=" + this.f28581i + ", showDivider=" + this.f28582j + ")";
    }
}
