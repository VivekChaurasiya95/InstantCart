package in.swiggy.android.tejas.feature.egregiouscart.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/tejas/feature/egregiouscart/model/EgregiousCartComms;", "Landroid/os/Parcelable;", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "g", "()Ljava/lang/String;", "", "Lin/swiggy/android/tejas/feature/egregiouscart/model/ButtonInfo;", "buttonInfo", "Ljava/util/List;", "a", "()Ljava/util/List;", "", "snoozeTillDays", "Ljava/lang/Integer;", "f", "()Ljava/lang/Integer;", "snoozeMessage", "e", "Lin/swiggy/android/tejas/feature/egregiouscart/model/Lottie;", "lotte", "Lin/swiggy/android/tejas/feature/egregiouscart/model/Lottie;", "b", "()Lin/swiggy/android/tejas/feature/egregiouscart/model/Lottie;", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "c", "h", "(Ljava/lang/String;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class EgregiousCartComms implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<EgregiousCartComms> CREATOR = new a();
    private final List<ButtonInfo> buttonInfo;
    private final Lottie lotte;
    private String restaurantId;
    private final String snoozeMessage;
    private final Integer snoozeTillDays;
    private final String title;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            parcel.getClass();
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                int iA = 0;
                while (iA != i2) {
                    iA = h.a(ButtonInfo.CREATOR, parcel, arrayList, iA, 1);
                }
            }
            return new EgregiousCartComms(string, arrayList, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readInt() != 0 ? Lottie.CREATOR.createFromParcel(parcel) : null, parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new EgregiousCartComms[i2];
        }
    }

    public EgregiousCartComms(String str, List list, Integer num, String str2, Lottie lottie, String str3) {
        this.title = str;
        this.buttonInfo = list;
        this.snoozeTillDays = num;
        this.snoozeMessage = str2;
        this.lotte = lottie;
        this.restaurantId = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getButtonInfo() {
        return this.buttonInfo;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Lottie getLotte() {
        return this.lotte;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSnoozeMessage() {
        return this.snoozeMessage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EgregiousCartComms)) {
            return false;
        }
        EgregiousCartComms egregiousCartComms = (EgregiousCartComms) obj;
        return Intrinsics.e(this.title, egregiousCartComms.title) && Intrinsics.e(this.buttonInfo, egregiousCartComms.buttonInfo) && Intrinsics.e(this.snoozeTillDays, egregiousCartComms.snoozeTillDays) && Intrinsics.e(this.snoozeMessage, egregiousCartComms.snoozeMessage) && Intrinsics.e(this.lotte, egregiousCartComms.lotte) && Intrinsics.e(this.restaurantId, egregiousCartComms.restaurantId);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Integer getSnoozeTillDays() {
        return this.snoozeTillDays;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final void h(String str) {
        this.restaurantId = str;
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ButtonInfo> list = this.buttonInfo;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.snoozeTillDays;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.snoozeMessage;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Lottie lottie = this.lotte;
        int iHashCode5 = (iHashCode4 + (lottie == null ? 0 : lottie.hashCode())) * 31;
        String str3 = this.restaurantId;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.title;
        List<ButtonInfo> list = this.buttonInfo;
        Integer num = this.snoozeTillDays;
        String str2 = this.snoozeMessage;
        Lottie lottie = this.lotte;
        String str3 = this.restaurantId;
        StringBuilder sbQ = a1.q("EgregiousCartComms(title=", str, ", buttonInfo=", list, ", snoozeTillDays=");
        a1.y(num, ", snoozeMessage=", str2, ", lotte=", sbQ);
        sbQ.append(lottie);
        sbQ.append(", restaurantId=");
        sbQ.append(str3);
        sbQ.append(")");
        return sbQ.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.title);
        List<ButtonInfo> list = this.buttonInfo;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN = j4.n(parcel, 1, list);
            while (itN.hasNext()) {
                ((ButtonInfo) itN.next()).writeToParcel(parcel, i2);
            }
        }
        Integer num = this.snoozeTillDays;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            o6.s(parcel, 1, num);
        }
        parcel.writeString(this.snoozeMessage);
        Lottie lottie = this.lotte;
        if (lottie == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            lottie.writeToParcel(parcel, i2);
        }
        parcel.writeString(this.restaurantId);
    }

    public EgregiousCartComms() {
        this(null, null, null, null, null, null);
    }
}
