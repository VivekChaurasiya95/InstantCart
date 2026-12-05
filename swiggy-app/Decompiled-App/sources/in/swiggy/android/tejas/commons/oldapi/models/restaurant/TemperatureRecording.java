package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001R6\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nRn\u0010\u000f\u001aN\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r`\u000e\u0018\u00010\u0002j&\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r`\u000e\u0018\u0001`\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\b\"\u0004\b\u0011\u0010\n¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/TemperatureRecording;", "Landroid/os/Parcelable;", "Ljava/util/ArrayList;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RecordDataSequence;", "Lkotlin/collections/ArrayList;", "sequence", "Ljava/util/ArrayList;", "getSequence", "()Ljava/util/ArrayList;", "setSequence", "(Ljava/util/ArrayList;)V", "Ljava/util/HashMap;", "", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RecordData;", "Lkotlin/collections/HashMap;", "records", "getRecords", "setRecords", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TemperatureRecording implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<TemperatureRecording> CREATOR = new a();

    @SerializedName("records")
    private ArrayList<HashMap<String, RecordData>> records;

    @SerializedName("sequence")
    private ArrayList<RecordDataSequence> sequence;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            parcel.getClass();
            ArrayList arrayList2 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                int iA = 0;
                while (iA != i2) {
                    iA = com.swiggy.gandalf.widgets.v2.h.a(RecordDataSequence.CREATOR, parcel, arrayList, iA, 1);
                }
            }
            if (parcel.readInt() != 0) {
                int i3 = parcel.readInt();
                arrayList2 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    int i5 = parcel.readInt();
                    HashMap map = new HashMap(i5);
                    for (int i6 = 0; i6 != i5; i6++) {
                        map.put(parcel.readString(), RecordData.CREATOR.createFromParcel(parcel));
                    }
                    arrayList2.add(map);
                }
            }
            return new TemperatureRecording(arrayList, arrayList2);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new TemperatureRecording[i2];
        }
    }

    public TemperatureRecording(ArrayList arrayList, ArrayList arrayList2) {
        this.sequence = arrayList;
        this.records = arrayList2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        ArrayList<RecordDataSequence> arrayList = this.sequence;
        if (arrayList == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(arrayList.size());
            Iterator<RecordDataSequence> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(parcel, i2);
            }
        }
        ArrayList<HashMap<String, RecordData>> arrayList2 = this.records;
        if (arrayList2 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(arrayList2.size());
        for (HashMap<String, RecordData> map : arrayList2) {
            parcel.writeInt(map.size());
            for (Map.Entry<String, RecordData> entry : map.entrySet()) {
                parcel.writeString(entry.getKey());
                entry.getValue().writeToParcel(parcel, i2);
            }
        }
    }
}
