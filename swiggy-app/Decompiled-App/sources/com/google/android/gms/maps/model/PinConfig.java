package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class PinConfig extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PinConfig> CREATOR = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21249a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Glyph f21250c;

    public static class Glyph extends AbstractSafeParcelable {

        @NonNull
        public static final Parcelable.Creator<Glyph> CREATOR = new h();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f21251a;
        public b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f21252c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f21253d;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Glyph)) {
                return false;
            }
            Glyph glyph = (Glyph) obj;
            b bVar = glyph.b;
            if (this.f21252c != glyph.f21252c || !Objects.equals(this.f21251a, glyph.f21251a) || this.f21253d != glyph.f21253d) {
                return false;
            }
            b bVar2 = this.b;
            if ((bVar2 == null && bVar != null) || (bVar2 != null && bVar == null)) {
                return false;
            }
            if (bVar2 == null || bVar == null) {
                return true;
            }
            return Objects.equals(com.google.android.gms.dynamic.b.k(bVar2.f21300a), com.google.android.gms.dynamic.b.k(bVar.f21300a));
        }

        public final int hashCode() {
            return Objects.hash(this.f21251a, this.b, Integer.valueOf(this.f21252c));
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            int iE1 = x.e1(20293, parcel);
            x.Y0(parcel, 2, this.f21251a, false);
            b bVar = this.b;
            x.T0(parcel, 3, bVar == null ? null : bVar.f21300a.asBinder());
            int i3 = this.f21252c;
            x.d1(parcel, 4, 4);
            parcel.writeInt(i3);
            int i4 = this.f21253d;
            x.d1(parcel, 5, 4);
            parcel.writeInt(i4);
            x.f1(iE1, parcel);
        }
    }

    public PinConfig(int i2, int i3, Glyph glyph) {
        this.f21249a = i2;
        this.b = i3;
        this.f21250c = glyph;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.f21249a);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.b);
        x.X0(parcel, 4, this.f21250c, i2, false);
        x.f1(iE1, parcel);
    }
}
