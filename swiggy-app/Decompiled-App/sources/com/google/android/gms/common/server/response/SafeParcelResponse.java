package com.google.android.gms.common.server.response;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException;
import com.google.android.gms.common.server.converter.StringToIntConverter;
import com.google.android.gms.common.util.f;
import com.google.gson.internal.c;
import defpackage.e;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class SafeParcelResponse extends FastSafeParcelableJsonResponse {

    @NonNull
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = new com.google.android.gms.common.moduleinstall.a(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20866a;
    public final Parcel b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final zan f20868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f20869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20871g;

    public SafeParcelResponse(int i2, Parcel parcel, zan zanVar) {
        this.f20866a = i2;
        c0.i(parcel);
        this.b = parcel;
        this.f20867c = 2;
        this.f20868d = zanVar;
        this.f20869e = zanVar == null ? null : zanVar.f20877c;
        this.f20870f = 2;
    }

    public static void f(StringBuilder sb, Map map, Parcel parcel) {
        BigInteger bigInteger;
        Parcel parcelObtain;
        BigInteger[] bigIntegerArr;
        long[] jArrCreateLongArray;
        float[] fArrCreateFloatArray;
        double[] dArrCreateDoubleArray;
        BigDecimal[] bigDecimalArr;
        boolean[] zArrCreateBooleanArray;
        Parcel[] parcelArr;
        BigInteger bigInteger2;
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry entry : map.entrySet()) {
            sparseArray.put(((FastJsonResponse$Field) entry.getValue()).f20861g, entry);
        }
        sb.append('{');
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        boolean z = false;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            Map.Entry entry2 = (Map.Entry) sparseArray.get((char) i2);
            if (entry2 != null) {
                if (z) {
                    sb.append(",");
                }
                String str = (String) entry2.getKey();
                FastJsonResponse$Field fastJsonResponse$Field = (FastJsonResponse$Field) entry2.getValue();
                a1.B(sb, "\"", str, "\":");
                StringToIntConverter stringToIntConverter = fastJsonResponse$Field.f20865k;
                String str2 = fastJsonResponse$Field.f20863i;
                int i3 = fastJsonResponse$Field.f20858d;
                if (stringToIntConverter != null) {
                    switch (i3) {
                        case 0:
                            h(sb, fastJsonResponse$Field, a.zaD(fastJsonResponse$Field, Integer.valueOf(in.swiggy.android.feature.logout.a.a0(i2, parcel))));
                            break;
                        case 1:
                            int iE0 = in.swiggy.android.feature.logout.a.e0(i2, parcel);
                            int iDataPosition = parcel.dataPosition();
                            if (iE0 == 0) {
                                bigInteger2 = null;
                            } else {
                                byte[] bArrCreateByteArray = parcel.createByteArray();
                                parcel.setDataPosition(iDataPosition + iE0);
                                bigInteger2 = new BigInteger(bArrCreateByteArray);
                            }
                            h(sb, fastJsonResponse$Field, a.zaD(fastJsonResponse$Field, bigInteger2));
                            break;
                        case 2:
                            h(sb, fastJsonResponse$Field, a.zaD(fastJsonResponse$Field, Long.valueOf(in.swiggy.android.feature.logout.a.c0(i2, parcel))));
                            break;
                        case 3:
                            h(sb, fastJsonResponse$Field, a.zaD(fastJsonResponse$Field, Float.valueOf(in.swiggy.android.feature.logout.a.X(i2, parcel))));
                            break;
                        case 4:
                            h(sb, fastJsonResponse$Field, a.zaD(fastJsonResponse$Field, Double.valueOf(in.swiggy.android.feature.logout.a.V(i2, parcel))));
                            break;
                        case 5:
                            h(sb, fastJsonResponse$Field, a.zaD(fastJsonResponse$Field, in.swiggy.android.feature.logout.a.q(i2, parcel)));
                            break;
                        case 6:
                            h(sb, fastJsonResponse$Field, a.zaD(fastJsonResponse$Field, Boolean.valueOf(in.swiggy.android.feature.logout.a.T(i2, parcel))));
                            break;
                        case 7:
                            h(sb, fastJsonResponse$Field, a.zaD(fastJsonResponse$Field, in.swiggy.android.feature.logout.a.w(i2, parcel)));
                            break;
                        case 8:
                        case 9:
                            h(sb, fastJsonResponse$Field, a.zaD(fastJsonResponse$Field, in.swiggy.android.feature.logout.a.s(i2, parcel)));
                            break;
                        case 10:
                            Bundle bundleR = in.swiggy.android.feature.logout.a.r(i2, parcel);
                            HashMap map2 = new HashMap();
                            for (String str3 : bundleR.keySet()) {
                                String string = bundleR.getString(str3);
                                c0.i(string);
                                map2.put(str3, string);
                            }
                            h(sb, fastJsonResponse$Field, a.zaD(fastJsonResponse$Field, map2));
                            break;
                        case 11:
                            c.t("Method does not accept concrete type.");
                            return;
                        default:
                            c.t(l.u(new StringBuilder(String.valueOf(i3).length() + 25), "Unknown field out type = ", i3));
                            return;
                    }
                } else if (fastJsonResponse$Field.f20859e) {
                    sb.append("[");
                    switch (i3) {
                        case 0:
                            int[] iArrU = in.swiggy.android.feature.logout.a.u(i2, parcel);
                            int length = iArrU.length;
                            for (int i4 = 0; i4 < length; i4++) {
                                if (i4 != 0) {
                                    sb.append(",");
                                }
                                sb.append(iArrU[i4]);
                            }
                            break;
                        case 1:
                            int iE1 = in.swiggy.android.feature.logout.a.e0(i2, parcel);
                            int iDataPosition2 = parcel.dataPosition();
                            if (iE1 == 0) {
                                bigIntegerArr = null;
                            } else {
                                int i5 = parcel.readInt();
                                bigIntegerArr = new BigInteger[i5];
                                for (int i6 = 0; i6 < i5; i6++) {
                                    bigIntegerArr[i6] = new BigInteger(parcel.createByteArray());
                                }
                                parcel.setDataPosition(iDataPosition2 + iE1);
                            }
                            int length2 = bigIntegerArr.length;
                            for (int i7 = 0; i7 < length2; i7++) {
                                if (i7 != 0) {
                                    sb.append(",");
                                }
                                sb.append(bigIntegerArr[i7]);
                            }
                            break;
                        case 2:
                            int iE2 = in.swiggy.android.feature.logout.a.e0(i2, parcel);
                            int iDataPosition3 = parcel.dataPosition();
                            if (iE2 == 0) {
                                jArrCreateLongArray = null;
                            } else {
                                jArrCreateLongArray = parcel.createLongArray();
                                parcel.setDataPosition(iDataPosition3 + iE2);
                            }
                            int length3 = jArrCreateLongArray.length;
                            for (int i8 = 0; i8 < length3; i8++) {
                                if (i8 != 0) {
                                    sb.append(",");
                                }
                                sb.append(jArrCreateLongArray[i8]);
                            }
                            break;
                        case 3:
                            int iE3 = in.swiggy.android.feature.logout.a.e0(i2, parcel);
                            int iDataPosition4 = parcel.dataPosition();
                            if (iE3 == 0) {
                                fArrCreateFloatArray = null;
                            } else {
                                fArrCreateFloatArray = parcel.createFloatArray();
                                parcel.setDataPosition(iDataPosition4 + iE3);
                            }
                            int length4 = fArrCreateFloatArray.length;
                            for (int i9 = 0; i9 < length4; i9++) {
                                if (i9 != 0) {
                                    sb.append(",");
                                }
                                sb.append(fArrCreateFloatArray[i9]);
                            }
                            break;
                        case 4:
                            int iE4 = in.swiggy.android.feature.logout.a.e0(i2, parcel);
                            int iDataPosition5 = parcel.dataPosition();
                            if (iE4 == 0) {
                                dArrCreateDoubleArray = null;
                            } else {
                                dArrCreateDoubleArray = parcel.createDoubleArray();
                                parcel.setDataPosition(iDataPosition5 + iE4);
                            }
                            int length5 = dArrCreateDoubleArray.length;
                            for (int i10 = 0; i10 < length5; i10++) {
                                if (i10 != 0) {
                                    sb.append(",");
                                }
                                sb.append(dArrCreateDoubleArray[i10]);
                            }
                            break;
                        case 5:
                            int iE5 = in.swiggy.android.feature.logout.a.e0(i2, parcel);
                            int iDataPosition6 = parcel.dataPosition();
                            if (iE5 == 0) {
                                bigDecimalArr = null;
                            } else {
                                int i11 = parcel.readInt();
                                bigDecimalArr = new BigDecimal[i11];
                                for (int i12 = 0; i12 < i11; i12++) {
                                    bigDecimalArr[i12] = new BigDecimal(new BigInteger(parcel.createByteArray()), parcel.readInt());
                                }
                                parcel.setDataPosition(iDataPosition6 + iE5);
                            }
                            int length6 = bigDecimalArr.length;
                            for (int i13 = 0; i13 < length6; i13++) {
                                if (i13 != 0) {
                                    sb.append(",");
                                }
                                sb.append(bigDecimalArr[i13]);
                            }
                            break;
                        case 6:
                            int iE6 = in.swiggy.android.feature.logout.a.e0(i2, parcel);
                            int iDataPosition7 = parcel.dataPosition();
                            if (iE6 == 0) {
                                zArrCreateBooleanArray = null;
                            } else {
                                zArrCreateBooleanArray = parcel.createBooleanArray();
                                parcel.setDataPosition(iDataPosition7 + iE6);
                            }
                            int length7 = zArrCreateBooleanArray.length;
                            for (int i14 = 0; i14 < length7; i14++) {
                                if (i14 != 0) {
                                    sb.append(",");
                                }
                                sb.append(zArrCreateBooleanArray[i14]);
                            }
                            break;
                        case 7:
                            String[] strArrX = in.swiggy.android.feature.logout.a.x(i2, parcel);
                            int length8 = strArrX.length;
                            for (int i15 = 0; i15 < length8; i15++) {
                                if (i15 != 0) {
                                    sb.append(",");
                                }
                                sb.append("\"");
                                sb.append(strArrX[i15]);
                                sb.append("\"");
                            }
                            break;
                        case 8:
                        case 9:
                        case 10:
                            kotlinx.io.a.y("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                            return;
                        case 11:
                            int iE7 = in.swiggy.android.feature.logout.a.e0(i2, parcel);
                            int iDataPosition8 = parcel.dataPosition();
                            if (iE7 == 0) {
                                parcelArr = null;
                            } else {
                                int i16 = parcel.readInt();
                                Parcel[] parcelArr2 = new Parcel[i16];
                                for (int i17 = 0; i17 < i16; i17++) {
                                    int i18 = parcel.readInt();
                                    if (i18 != 0) {
                                        int iDataPosition9 = parcel.dataPosition();
                                        Parcel parcelObtain2 = Parcel.obtain();
                                        parcelObtain2.appendFrom(parcel, iDataPosition9, i18);
                                        parcelArr2[i17] = parcelObtain2;
                                        parcel.setDataPosition(iDataPosition9 + i18);
                                    } else {
                                        parcelArr2[i17] = null;
                                    }
                                }
                                parcel.setDataPosition(iDataPosition8 + iE7);
                                parcelArr = parcelArr2;
                            }
                            int length9 = parcelArr.length;
                            for (int i19 = 0; i19 < length9; i19++) {
                                if (i19 > 0) {
                                    sb.append(",");
                                }
                                parcelArr[i19].setDataPosition(0);
                                c0.i(str2);
                                c0.i(fastJsonResponse$Field.f20864j);
                                Map map3 = (Map) fastJsonResponse$Field.f20864j.b.get(str2);
                                c0.i(map3);
                                f(sb, map3, parcelArr[i19]);
                            }
                            break;
                        default:
                            e.f("Unknown field type out.");
                            return;
                    }
                    sb.append("]");
                } else {
                    switch (i3) {
                        case 0:
                            sb.append(in.swiggy.android.feature.logout.a.a0(i2, parcel));
                            break;
                        case 1:
                            int iE8 = in.swiggy.android.feature.logout.a.e0(i2, parcel);
                            int iDataPosition10 = parcel.dataPosition();
                            if (iE8 == 0) {
                                bigInteger = null;
                            } else {
                                byte[] bArrCreateByteArray2 = parcel.createByteArray();
                                parcel.setDataPosition(iDataPosition10 + iE8);
                                bigInteger = new BigInteger(bArrCreateByteArray2);
                            }
                            sb.append(bigInteger);
                            break;
                        case 2:
                            sb.append(in.swiggy.android.feature.logout.a.c0(i2, parcel));
                            break;
                        case 3:
                            sb.append(in.swiggy.android.feature.logout.a.X(i2, parcel));
                            break;
                        case 4:
                            sb.append(in.swiggy.android.feature.logout.a.V(i2, parcel));
                            break;
                        case 5:
                            sb.append(in.swiggy.android.feature.logout.a.q(i2, parcel));
                            break;
                        case 6:
                            sb.append(in.swiggy.android.feature.logout.a.T(i2, parcel));
                            break;
                        case 7:
                            String strW = in.swiggy.android.feature.logout.a.w(i2, parcel);
                            sb.append("\"");
                            sb.append(f.a(strW));
                            sb.append("\"");
                            break;
                        case 8:
                            byte[] bArrS = in.swiggy.android.feature.logout.a.s(i2, parcel);
                            sb.append("\"");
                            sb.append(bArrS == null ? null : Base64.encodeToString(bArrS, 0));
                            sb.append("\"");
                            break;
                        case 9:
                            byte[] bArrS2 = in.swiggy.android.feature.logout.a.s(i2, parcel);
                            sb.append("\"");
                            sb.append(bArrS2 == null ? null : Base64.encodeToString(bArrS2, 10));
                            sb.append("\"");
                            break;
                        case 10:
                            Bundle bundleR2 = in.swiggy.android.feature.logout.a.r(i2, parcel);
                            Set<String> setKeySet = bundleR2.keySet();
                            sb.append("{");
                            boolean z2 = true;
                            for (String str4 : setKeySet) {
                                if (!z2) {
                                    sb.append(",");
                                }
                                a1.B(sb, "\"", str4, "\":\"");
                                sb.append(f.a(bundleR2.getString(str4)));
                                sb.append("\"");
                                z2 = false;
                            }
                            sb.append("}");
                            break;
                        case 11:
                            int iE9 = in.swiggy.android.feature.logout.a.e0(i2, parcel);
                            int iDataPosition11 = parcel.dataPosition();
                            if (iE9 == 0) {
                                parcelObtain = null;
                            } else {
                                parcelObtain = Parcel.obtain();
                                parcelObtain.appendFrom(parcel, iDataPosition11, iE9);
                                parcel.setDataPosition(iDataPosition11 + iE9);
                            }
                            parcelObtain.setDataPosition(0);
                            c0.i(str2);
                            c0.i(fastJsonResponse$Field.f20864j);
                            Map map4 = (Map) fastJsonResponse$Field.f20864j.b.get(str2);
                            c0.i(map4);
                            f(sb, map4, parcelObtain);
                            break;
                        default:
                            e.f("Unknown field type out");
                            return;
                    }
                }
                z = true;
            }
        }
        if (parcel.dataPosition() != iM0) {
            throw new SafeParcelReader$ParseException(l.u(new StringBuilder(String.valueOf(iM0).length() + 26), "Overread allowed size end=", iM0), parcel);
        }
        sb.append('}');
    }

    public static final void g(StringBuilder sb, int i2, Object obj) {
        switch (i2) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb.append(obj);
                break;
            case 7:
                sb.append("\"");
                c0.i(obj);
                sb.append(f.a(obj.toString()));
                sb.append("\"");
                break;
            case 8:
                sb.append("\"");
                byte[] bArr = (byte[]) obj;
                sb.append(bArr != null ? Base64.encodeToString(bArr, 0) : null);
                sb.append("\"");
                break;
            case 9:
                sb.append("\"");
                byte[] bArr2 = (byte[]) obj;
                sb.append(bArr2 != null ? Base64.encodeToString(bArr2, 10) : null);
                sb.append("\"");
                break;
            case 10:
                c0.i(obj);
                in.swiggy.android.orderdetails.utils.b.p0(sb, (HashMap) obj);
                break;
            case 11:
                c.t("Method does not accept concrete type.");
                break;
            default:
                c.t(l.u(new StringBuilder(String.valueOf(i2).length() + 15), "Unknown type = ", i2));
                break;
        }
    }

    public static final void h(StringBuilder sb, FastJsonResponse$Field fastJsonResponse$Field, Object obj) {
        boolean z = fastJsonResponse$Field.f20857c;
        int i2 = fastJsonResponse$Field.b;
        if (!z) {
            g(sb, i2, obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        sb.append("[");
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 != 0) {
                sb.append(",");
            }
            g(sb, i2, arrayList.get(i3));
        }
        sb.append("]");
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void addConcreteTypeArrayInternal(FastJsonResponse$Field fastJsonResponse$Field, String str, ArrayList arrayList) {
        e(fastJsonResponse$Field);
        ArrayList arrayList2 = new ArrayList();
        c0.i(arrayList);
        arrayList.size();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(((SafeParcelResponse) ((a) arrayList.get(i2))).c());
        }
        int i3 = fastJsonResponse$Field.f20861g;
        Parcel parcel = this.b;
        int iE1 = x.e1(i3, parcel);
        int size2 = arrayList2.size();
        parcel.writeInt(size2);
        for (int i4 = 0; i4 < size2; i4++) {
            Parcel parcel2 = (Parcel) arrayList2.get(i4);
            if (parcel2 != null) {
                parcel.writeInt(parcel2.dataSize());
                parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            } else {
                parcel.writeInt(0);
            }
        }
        x.f1(iE1, parcel);
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void addConcreteTypeInternal(FastJsonResponse$Field fastJsonResponse$Field, String str, a aVar) {
        e(fastJsonResponse$Field);
        Parcel parcelC = ((SafeParcelResponse) aVar).c();
        int i2 = fastJsonResponse$Field.f20861g;
        Parcel parcel = this.b;
        if (parcelC == null) {
            x.d1(parcel, i2, 0);
            return;
        }
        int iE1 = x.e1(i2, parcel);
        parcel.appendFrom(parcelC, 0, parcelC.dataSize());
        x.f1(iE1, parcel);
    }

    public final Parcel c() {
        int i2 = this.f20870f;
        Parcel parcel = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                return parcel;
            }
            x.f1(this.f20871g, parcel);
            this.f20870f = 2;
            return parcel;
        }
        int iE1 = x.e1(20293, parcel);
        this.f20871g = iE1;
        x.f1(iE1, parcel);
        this.f20870f = 2;
        return parcel;
    }

    public final void e(FastJsonResponse$Field fastJsonResponse$Field) {
        if (fastJsonResponse$Field.f20861g == -1) {
            e.f("Field does not have a valid safe parcelable field id.");
            return;
        }
        Parcel parcel = this.b;
        if (parcel == null) {
            e.f("Internal Parcel object is null.");
            return;
        }
        int i2 = this.f20870f;
        if (i2 == 0) {
            this.f20871g = x.e1(20293, parcel);
            this.f20870f = 1;
        } else {
            if (i2 == 1) {
                return;
            }
            e.f("Attempted to parse JSON with a SafeParcelResponse object that is already filled with data.");
        }
    }

    @Override // com.google.android.gms.common.server.response.a
    public final Map getFieldMappings() {
        zan zanVar = this.f20868d;
        if (zanVar == null) {
            return null;
        }
        String str = this.f20869e;
        c0.i(str);
        return (Map) zanVar.b.get(str);
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.a
    public final Object getValueObject(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.a
    public final boolean isPrimitiveFieldSet(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void setBooleanInternal(FastJsonResponse$Field fastJsonResponse$Field, String str, boolean z) {
        e(fastJsonResponse$Field);
        int i2 = fastJsonResponse$Field.f20861g;
        Parcel parcel = this.b;
        x.d1(parcel, i2, 4);
        parcel.writeInt(z ? 1 : 0);
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void setDecodedBytesInternal(FastJsonResponse$Field fastJsonResponse$Field, String str, byte[] bArr) {
        e(fastJsonResponse$Field);
        x.P0(this.b, fastJsonResponse$Field.f20861g, bArr, true);
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void setIntegerInternal(FastJsonResponse$Field fastJsonResponse$Field, String str, int i2) {
        e(fastJsonResponse$Field);
        int i3 = fastJsonResponse$Field.f20861g;
        Parcel parcel = this.b;
        x.d1(parcel, i3, 4);
        parcel.writeInt(i2);
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void setLongInternal(FastJsonResponse$Field fastJsonResponse$Field, String str, long j2) {
        e(fastJsonResponse$Field);
        int i2 = fastJsonResponse$Field.f20861g;
        Parcel parcel = this.b;
        x.d1(parcel, i2, 8);
        parcel.writeLong(j2);
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void setStringInternal(FastJsonResponse$Field fastJsonResponse$Field, String str, String str2) {
        e(fastJsonResponse$Field);
        x.Y0(this.b, fastJsonResponse$Field.f20861g, str2, true);
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void setStringMapInternal(FastJsonResponse$Field fastJsonResponse$Field, String str, Map map) {
        e(fastJsonResponse$Field);
        Bundle bundle = new Bundle();
        c0.i(map);
        for (String str2 : map.keySet()) {
            bundle.putString(str2, (String) map.get(str2));
        }
        x.O0(this.b, fastJsonResponse$Field.f20861g, bundle, true);
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void setStringsInternal(FastJsonResponse$Field fastJsonResponse$Field, String str, ArrayList arrayList) {
        e(fastJsonResponse$Field);
        c0.i(arrayList);
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i2 = 0; i2 < size; i2++) {
            strArr[i2] = (String) arrayList.get(i2);
        }
        x.Z0(this.b, fastJsonResponse$Field.f20861g, strArr, true);
    }

    @Override // com.google.android.gms.common.server.response.a
    public final String toString() {
        zan zanVar = this.f20868d;
        c0.j(zanVar, "Cannot convert to JSON on client side.");
        Parcel parcelC = c();
        parcelC.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        String str = this.f20869e;
        c0.i(str);
        Map map = (Map) zanVar.b.get(str);
        c0.i(map);
        f(sb, map, parcelC);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20866a);
        Parcel parcelC = c();
        if (parcelC != null) {
            int iE2 = x.e1(2, parcel);
            parcel.appendFrom(parcelC, 0, parcelC.dataSize());
            x.f1(iE2, parcel);
        }
        x.X0(parcel, 3, this.f20867c != 0 ? this.f20868d : null, i2, false);
        x.f1(iE1, parcel);
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void zaA(FastJsonResponse$Field fastJsonResponse$Field, String str, BigDecimal bigDecimal) {
        e(fastJsonResponse$Field);
        int i2 = fastJsonResponse$Field.f20861g;
        Parcel parcel = this.b;
        if (bigDecimal == null) {
            x.d1(parcel, i2, 0);
            return;
        }
        int iE1 = x.e1(i2, parcel);
        parcel.writeByteArray(bigDecimal.unscaledValue().toByteArray());
        parcel.writeInt(bigDecimal.scale());
        x.f1(iE1, parcel);
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void zaB(FastJsonResponse$Field fastJsonResponse$Field, String str, ArrayList arrayList) {
        e(fastJsonResponse$Field);
        c0.i(arrayList);
        int size = arrayList.size();
        BigDecimal[] bigDecimalArr = new BigDecimal[size];
        for (int i2 = 0; i2 < size; i2++) {
            bigDecimalArr[i2] = (BigDecimal) arrayList.get(i2);
        }
        int i3 = fastJsonResponse$Field.f20861g;
        Parcel parcel = this.b;
        int iE1 = x.e1(i3, parcel);
        parcel.writeInt(size);
        for (int i4 = 0; i4 < size; i4++) {
            parcel.writeByteArray(bigDecimalArr[i4].unscaledValue().toByteArray());
            parcel.writeInt(bigDecimalArr[i4].scale());
        }
        x.f1(iE1, parcel);
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void zaC(FastJsonResponse$Field fastJsonResponse$Field, String str, ArrayList arrayList) {
        e(fastJsonResponse$Field);
        c0.i(arrayList);
        int size = arrayList.size();
        boolean[] zArr = new boolean[size];
        for (int i2 = 0; i2 < size; i2++) {
            zArr[i2] = ((Boolean) arrayList.get(i2)).booleanValue();
        }
        int i3 = fastJsonResponse$Field.f20861g;
        Parcel parcel = this.b;
        int iE1 = x.e1(i3, parcel);
        parcel.writeBooleanArray(zArr);
        x.f1(iE1, parcel);
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void zas(FastJsonResponse$Field fastJsonResponse$Field, String str, ArrayList arrayList) {
        e(fastJsonResponse$Field);
        c0.i(arrayList);
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        x.U0(this.b, fastJsonResponse$Field.f20861g, iArr, true);
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void zat(FastJsonResponse$Field fastJsonResponse$Field, String str, BigInteger bigInteger) {
        e(fastJsonResponse$Field);
        int i2 = fastJsonResponse$Field.f20861g;
        Parcel parcel = this.b;
        if (bigInteger == null) {
            x.d1(parcel, i2, 0);
            return;
        }
        int iE1 = x.e1(i2, parcel);
        parcel.writeByteArray(bigInteger.toByteArray());
        x.f1(iE1, parcel);
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void zau(FastJsonResponse$Field fastJsonResponse$Field, String str, ArrayList arrayList) {
        e(fastJsonResponse$Field);
        c0.i(arrayList);
        int size = arrayList.size();
        BigInteger[] bigIntegerArr = new BigInteger[size];
        for (int i2 = 0; i2 < size; i2++) {
            bigIntegerArr[i2] = (BigInteger) arrayList.get(i2);
        }
        int i3 = fastJsonResponse$Field.f20861g;
        Parcel parcel = this.b;
        int iE1 = x.e1(i3, parcel);
        parcel.writeInt(size);
        for (int i4 = 0; i4 < size; i4++) {
            parcel.writeByteArray(bigIntegerArr[i4].toByteArray());
        }
        x.f1(iE1, parcel);
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void zav(FastJsonResponse$Field fastJsonResponse$Field, String str, ArrayList arrayList) {
        e(fastJsonResponse$Field);
        c0.i(arrayList);
        int size = arrayList.size();
        long[] jArr = new long[size];
        for (int i2 = 0; i2 < size; i2++) {
            jArr[i2] = ((Long) arrayList.get(i2)).longValue();
        }
        int i3 = fastJsonResponse$Field.f20861g;
        Parcel parcel = this.b;
        int iE1 = x.e1(i3, parcel);
        parcel.writeLongArray(jArr);
        x.f1(iE1, parcel);
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void zaw(FastJsonResponse$Field fastJsonResponse$Field, String str, float f2) {
        e(fastJsonResponse$Field);
        int i2 = fastJsonResponse$Field.f20861g;
        Parcel parcel = this.b;
        x.d1(parcel, i2, 4);
        parcel.writeFloat(f2);
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void zax(FastJsonResponse$Field fastJsonResponse$Field, String str, ArrayList arrayList) {
        e(fastJsonResponse$Field);
        c0.i(arrayList);
        int size = arrayList.size();
        float[] fArr = new float[size];
        for (int i2 = 0; i2 < size; i2++) {
            fArr[i2] = ((Float) arrayList.get(i2)).floatValue();
        }
        int i3 = fastJsonResponse$Field.f20861g;
        Parcel parcel = this.b;
        int iE1 = x.e1(i3, parcel);
        parcel.writeFloatArray(fArr);
        x.f1(iE1, parcel);
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void zay(FastJsonResponse$Field fastJsonResponse$Field, String str, double d2) {
        e(fastJsonResponse$Field);
        int i2 = fastJsonResponse$Field.f20861g;
        Parcel parcel = this.b;
        x.d1(parcel, i2, 8);
        parcel.writeDouble(d2);
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void zaz(FastJsonResponse$Field fastJsonResponse$Field, String str, ArrayList arrayList) {
        e(fastJsonResponse$Field);
        c0.i(arrayList);
        int size = arrayList.size();
        double[] dArr = new double[size];
        for (int i2 = 0; i2 < size; i2++) {
            dArr[i2] = ((Double) arrayList.get(i2)).doubleValue();
        }
        int i3 = fastJsonResponse$Field.f20861g;
        Parcel parcel = this.b;
        int iE1 = x.e1(i3, parcel);
        parcel.writeDoubleArray(dArr);
        x.f1(iE1, parcel);
    }
}
