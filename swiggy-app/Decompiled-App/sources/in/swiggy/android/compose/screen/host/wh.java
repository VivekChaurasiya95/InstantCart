package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class wh implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35852a;

    public /* synthetic */ wh(int i2) {
        this.f35852a = i2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f35852a) {
            case 0:
                parcel.getClass();
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                ThemeColor themeColorCreateFromParcel = ThemeColor.CREATOR.createFromParcel(parcel);
                int i2 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i2);
                int iA = 0;
                while (iA != i2) {
                    iA = com.swiggy.gandalf.widgets.v2.h.a(ThemeMessage.CREATOR, parcel, arrayList, iA, 1);
                }
                return new ThemeMap(string, string2, string3, themeColorCreateFromParcel, arrayList);
            case 1:
                parcel.getClass();
                return new ThemeMessage(parcel.readString(), parcel.readString());
            case 2:
                parcel.getClass();
                return new ThemeSelectorCard(Header.CREATOR.createFromParcel(parcel), parcel.createStringArrayList(), parcel.readString(), parcel.readInt() == 0 ? null : ThemeItemStyle.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? CornerRadius.CREATOR.createFromParcel(parcel) : null);
            default:
                parcel.getClass();
                return new ValidationRule(parcel.readString(), parcel.readString());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.f35852a) {
            case 0:
                return new ThemeMap[i2];
            case 1:
                return new ThemeMessage[i2];
            case 2:
                return new ThemeSelectorCard[i2];
            default:
                return new ValidationRule[i2];
        }
    }
}
