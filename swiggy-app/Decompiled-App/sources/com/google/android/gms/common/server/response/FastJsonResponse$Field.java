package com.google.android.gms.common.server.response;

import android.os.Parcel;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.converter.StringToIntConverter;
import com.google.android.gms.common.server.converter.zaa;
import defpackage.e;
import in.swiggy.android.mndutils.m;

/* JADX INFO: loaded from: classes4.dex */
public class FastJsonResponse$Field<I, O> extends AbstractSafeParcelable {
    public static final b CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20856a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f20857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f20859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f20860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f20861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class f20862h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f20863i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public zan f20864j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final StringToIntConverter f20865k;

    public FastJsonResponse$Field(int i2, int i3, boolean z, int i4, boolean z2, String str, int i5, String str2, zaa zaaVar) {
        this.f20856a = i2;
        this.b = i3;
        this.f20857c = z;
        this.f20858d = i4;
        this.f20859e = z2;
        this.f20860f = str;
        this.f20861g = i5;
        if (str2 == null) {
            this.f20862h = null;
            this.f20863i = null;
        } else {
            this.f20862h = SafeParcelResponse.class;
            this.f20863i = str2;
        }
        if (zaaVar == null) {
            this.f20865k = null;
            return;
        }
        StringToIntConverter stringToIntConverter = zaaVar.b;
        if (stringToIntConverter != null) {
            this.f20865k = stringToIntConverter;
        } else {
            e.f("There was no converter wrapped in this ConverterWrapper.");
            throw null;
        }
    }

    public static FastJsonResponse$Field a(int i2, String str) {
        return new FastJsonResponse$Field(7, true, 7, true, str, i2, null);
    }

    public final String toString() {
        m mVar = new m(this);
        mVar.l(Integer.valueOf(this.f20856a), "versionCode");
        mVar.l(Integer.valueOf(this.b), "typeIn");
        mVar.l(Boolean.valueOf(this.f20857c), "typeInArray");
        mVar.l(Integer.valueOf(this.f20858d), "typeOut");
        mVar.l(Boolean.valueOf(this.f20859e), "typeOutArray");
        mVar.l(this.f20860f, "outputFieldName");
        mVar.l(Integer.valueOf(this.f20861g), "safeParcelFieldId");
        String str = this.f20863i;
        if (str == null) {
            str = null;
        }
        mVar.l(str, "concreteTypeName");
        Class cls = this.f20862h;
        if (cls != null) {
            mVar.l(cls.getCanonicalName(), "concreteType.class");
        }
        if (this.f20865k != null) {
            mVar.l(StringToIntConverter.class.getCanonicalName(), "converterName");
        }
        return mVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20856a);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.f20857c ? 1 : 0);
        x.d1(parcel, 4, 4);
        parcel.writeInt(this.f20858d);
        x.d1(parcel, 5, 4);
        parcel.writeInt(this.f20859e ? 1 : 0);
        x.Y0(parcel, 6, this.f20860f, false);
        x.d1(parcel, 7, 4);
        parcel.writeInt(this.f20861g);
        String str = this.f20863i;
        if (str == null) {
            str = null;
        }
        x.Y0(parcel, 8, str, false);
        StringToIntConverter stringToIntConverter = this.f20865k;
        x.X0(parcel, 9, stringToIntConverter != null ? new zaa(stringToIntConverter) : null, i2, false);
        x.f1(iE1, parcel);
    }

    public FastJsonResponse$Field(int i2, boolean z, int i3, boolean z2, String str, int i4, Class cls) {
        this.f20856a = 1;
        this.b = i2;
        this.f20857c = z;
        this.f20858d = i3;
        this.f20859e = z2;
        this.f20860f = str;
        this.f20861g = i4;
        this.f20862h = cls;
        if (cls == null) {
            this.f20863i = null;
        } else {
            this.f20863i = cls.getCanonicalName();
        }
        this.f20865k = null;
    }
}
