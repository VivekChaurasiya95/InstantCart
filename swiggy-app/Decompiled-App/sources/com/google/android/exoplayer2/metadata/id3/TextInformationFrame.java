package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.r;
import com.appsflyer.internal.k;
import com.google.android.exoplayer2.util.x;
import com.google.android.exoplayer2.y0;
import com.google.firebase.sessions.settings.RemoteSettings;
import defpackage.w;
import java.util.ArrayList;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class TextInformationFrame extends Id3Frame {
    public static final Parcelable.Creator<TextInformationFrame> CREATOR = new r(24);
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18008c;

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInformationFrame(Parcel parcel) {
        String string = parcel.readString();
        int i2 = x.f19759a;
        super(string);
        this.b = parcel.readString();
        this.f18008c = parcel.readString();
    }

    public static ArrayList a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && TextInformationFrame.class == obj.getClass()) {
            TextInformationFrame textInformationFrame = (TextInformationFrame) obj;
            if (x.a(this.f18000a, textInformationFrame.f18000a) && x.a(this.b, textInformationFrame.b) && x.a(this.f18008c, textInformationFrame.f18008c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iB = w.b(527, 31, this.f18000a);
        String str = this.b;
        int iHashCode = (iB + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f18008c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public final void k0(y0 y0Var) {
        byte b;
        String str = this.f18000a;
        str.getClass();
        switch (str) {
            case "TAL":
                b = 0;
                break;
            case "TCM":
                b = 1;
                break;
            case "TDA":
                b = 2;
                break;
            case "TP1":
                b = 3;
                break;
            case "TP2":
                b = 4;
                break;
            case "TP3":
                b = 5;
                break;
            case "TRK":
                b = 6;
                break;
            case "TT2":
                b = 7;
                break;
            case "TXT":
                b = 8;
                break;
            case "TYE":
                b = 9;
                break;
            case "TALB":
                b = 10;
                break;
            case "TCOM":
                b = 11;
                break;
            case "TDAT":
                b = 12;
                break;
            case "TDRC":
                b = 13;
                break;
            case "TDRL":
                b = 14;
                break;
            case "TEXT":
                b = 15;
                break;
            case "TIT2":
                b = 16;
                break;
            case "TPE1":
                b = 17;
                break;
            case "TPE2":
                b = 18;
                break;
            case "TPE3":
                b = 19;
                break;
            case "TRCK":
                b = 20;
                break;
            case "TYER":
                b = 21;
                break;
            default:
                b = -1;
                break;
        }
        String str2 = this.f18008c;
        try {
            switch (b) {
                case 0:
                case 10:
                    y0Var.f19927c = str2;
                    break;
                case 1:
                case 11:
                    y0Var.y = str2;
                    break;
                case 2:
                case 12:
                    int i2 = Integer.parseInt(str2.substring(2, 4));
                    int i3 = Integer.parseInt(str2.substring(0, 2));
                    y0Var.s = Integer.valueOf(i2);
                    y0Var.t = Integer.valueOf(i3);
                    break;
                case 3:
                case 17:
                    y0Var.b = str2;
                    break;
                case 4:
                case 18:
                    y0Var.f19928d = str2;
                    break;
                case 5:
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    y0Var.z = str2;
                    break;
                case 6:
                case 20:
                    int i4 = x.f19759a;
                    String[] strArrSplit = str2.split(RemoteSettings.FORWARD_SLASH_STRING, -1);
                    int i5 = Integer.parseInt(strArrSplit[0]);
                    Integer numValueOf = strArrSplit.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit[1])) : null;
                    y0Var.n = Integer.valueOf(i5);
                    y0Var.o = numValueOf;
                    break;
                case 7:
                case 16:
                    y0Var.f19926a = str2;
                    break;
                case 8:
                case 15:
                    y0Var.x = str2;
                    break;
                case 9:
                case 21:
                    y0Var.r = Integer.valueOf(Integer.parseInt(str2));
                    break;
                case 13:
                    ArrayList arrayListA = a(str2);
                    int size = arrayListA.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                y0Var.t = (Integer) arrayListA.get(2);
                            }
                        }
                        y0Var.s = (Integer) arrayListA.get(1);
                    }
                    y0Var.r = (Integer) arrayListA.get(0);
                    break;
                case 14:
                    ArrayList arrayListA2 = a(str2);
                    int size2 = arrayListA2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                y0Var.w = (Integer) arrayListA2.get(2);
                            }
                        }
                        y0Var.v = (Integer) arrayListA2.get(1);
                    }
                    y0Var.u = (Integer) arrayListA2.get(0);
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public final String toString() {
        String str = this.f18000a;
        int iB = k.b(22, str);
        String str2 = this.b;
        int iB2 = k.b(iB, str2);
        String str3 = this.f18008c;
        StringBuilder sb = new StringBuilder(k.b(iB2, str3));
        sb.append(str);
        sb.append(": description=");
        sb.append(str2);
        sb.append(": value=");
        sb.append(str3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f18000a);
        parcel.writeString(this.b);
        parcel.writeString(this.f18008c);
    }

    public TextInformationFrame(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.f18008c = str3;
    }
}
