package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.b;
import com.google.gson.internal.c;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(androidx.versionedparcelable.a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f9756a = -1;
        iconCompat.f9757c = null;
        iconCompat.f9758d = null;
        iconCompat.f9759e = 0;
        iconCompat.f9760f = 0;
        iconCompat.f9761g = null;
        iconCompat.f9762h = IconCompat.f9755k;
        iconCompat.f9763i = null;
        iconCompat.f9756a = aVar.f(-1, 1);
        byte[] bArr = iconCompat.f9757c;
        if (aVar.e(2)) {
            Parcel parcel = ((b) aVar).f12223e;
            int i2 = parcel.readInt();
            if (i2 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i2];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f9757c = bArr;
        iconCompat.f9758d = aVar.g(iconCompat.f9758d, 3);
        iconCompat.f9759e = aVar.f(iconCompat.f9759e, 4);
        iconCompat.f9760f = aVar.f(iconCompat.f9760f, 5);
        iconCompat.f9761g = (ColorStateList) aVar.g(iconCompat.f9761g, 6);
        String string = iconCompat.f9763i;
        if (aVar.e(7)) {
            string = ((b) aVar).f12223e.readString();
        }
        iconCompat.f9763i = string;
        String string2 = iconCompat.f9764j;
        if (aVar.e(8)) {
            string2 = ((b) aVar).f12223e.readString();
        }
        iconCompat.f9764j = string2;
        iconCompat.f9762h = PorterDuff.Mode.valueOf(iconCompat.f9763i);
        switch (iconCompat.f9756a) {
            case -1:
                Parcelable parcelable = iconCompat.f9758d;
                if (parcelable != null) {
                    iconCompat.b = parcelable;
                    return iconCompat;
                }
                c.t("Invalid icon");
                return null;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f9758d;
                if (parcelable2 != null) {
                    iconCompat.b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.f9757c;
                iconCompat.b = bArr3;
                iconCompat.f9756a = 3;
                iconCompat.f9759e = 0;
                iconCompat.f9760f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f9757c, Charset.forName("UTF-16"));
                iconCompat.b = str;
                if (iconCompat.f9756a == 2 && iconCompat.f9764j == null) {
                    iconCompat.f9764j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.b = iconCompat.f9757c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, androidx.versionedparcelable.a aVar) {
        aVar.getClass();
        iconCompat.f9763i = iconCompat.f9762h.name();
        switch (iconCompat.f9756a) {
            case -1:
                iconCompat.f9758d = (Parcelable) iconCompat.b;
                break;
            case 1:
            case 5:
                iconCompat.f9758d = (Parcelable) iconCompat.b;
                break;
            case 2:
                iconCompat.f9757c = ((String) iconCompat.b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f9757c = (byte[]) iconCompat.b;
                break;
            case 4:
            case 6:
                iconCompat.f9757c = iconCompat.b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i2 = iconCompat.f9756a;
        if (-1 != i2) {
            aVar.j(i2, 1);
        }
        byte[] bArr = iconCompat.f9757c;
        if (bArr != null) {
            aVar.i(2);
            Parcel parcel = ((b) aVar).f12223e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f9758d;
        if (parcelable != null) {
            aVar.k(parcelable, 3);
        }
        int i3 = iconCompat.f9759e;
        if (i3 != 0) {
            aVar.j(i3, 4);
        }
        int i4 = iconCompat.f9760f;
        if (i4 != 0) {
            aVar.j(i4, 5);
        }
        ColorStateList colorStateList = iconCompat.f9761g;
        if (colorStateList != null) {
            aVar.k(colorStateList, 6);
        }
        String str = iconCompat.f9763i;
        if (str != null) {
            aVar.i(7);
            ((b) aVar).f12223e.writeString(str);
        }
        String str2 = iconCompat.f9764j;
        if (str2 != null) {
            aVar.i(8);
            ((b) aVar).f12223e.writeString(str2);
        }
    }
}
