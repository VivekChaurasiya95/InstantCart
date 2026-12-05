package in.swiggy.android.tejas.commons.feature.home.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.ui.unit.a;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.dagger.j4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0002\u001a\u00020\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0006\u0010\u0017\u001a\u00020\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0018HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006$"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/DynamicData;", "Landroid/os/Parcelable;", "id", "", "value", "type", "associatedParams", "", "Lin/swiggy/android/tejas/commons/feature/home/model/AssociatedParam;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getValue", "getType", "getAssociatedParams", "()Ljava/util/List;", "getParam", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DynamicData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DynamicData> CREATOR = new Creator();
    private final List<AssociatedParam> associatedParams;

    @NotNull
    private final String id;

    @NotNull
    private final String type;

    @NotNull
    private final String value;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<DynamicData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DynamicData createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i2);
                int iA = 0;
                while (iA != i2) {
                    iA = h.a(AssociatedParam.CREATOR, parcel, arrayList2, iA, 1);
                }
                arrayList = arrayList2;
            }
            return new DynamicData(string, string2, string3, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DynamicData[] newArray(int i2) {
            return new DynamicData[i2];
        }
    }

    public DynamicData(@NotNull String str, @NotNull String str2, @NotNull String str3, List<AssociatedParam> list) {
        a.u(str, str2, str3);
        this.id = str;
        this.value = str2;
        this.type = str3;
        this.associatedParams = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DynamicData copy$default(DynamicData dynamicData, String str, String str2, String str3, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dynamicData.id;
        }
        if ((i2 & 2) != 0) {
            str2 = dynamicData.value;
        }
        if ((i2 & 4) != 0) {
            str3 = dynamicData.type;
        }
        if ((i2 & 8) != 0) {
            list = dynamicData.associatedParams;
        }
        return dynamicData.copy(str, str2, str3, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final List<AssociatedParam> component4() {
        return this.associatedParams;
    }

    @NotNull
    public final DynamicData copy(@NotNull String id, @NotNull String value, @NotNull String type, List<AssociatedParam> associatedParams) {
        id.getClass();
        value.getClass();
        type.getClass();
        return new DynamicData(id, value, type, associatedParams);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicData)) {
            return false;
        }
        DynamicData dynamicData = (DynamicData) other;
        return Intrinsics.e(this.id, dynamicData.id) && Intrinsics.e(this.value, dynamicData.value) && Intrinsics.e(this.type, dynamicData.type) && Intrinsics.e(this.associatedParams, dynamicData.associatedParams);
    }

    public final List<AssociatedParam> getAssociatedParams() {
        return this.associatedParams;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final AssociatedParam getParam(@NotNull String id) {
        id.getClass();
        List<AssociatedParam> list = this.associatedParams;
        if (list == null) {
            return null;
        }
        for (AssociatedParam associatedParam : list) {
            if (Intrinsics.e(associatedParam.getId(), id)) {
                return associatedParam;
            }
        }
        return null;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iB = w.b(w.b(this.id.hashCode() * 31, 31, this.value), 31, this.type);
        List<AssociatedParam> list = this.associatedParams;
        return iB + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.value;
        return h.q(w.w("DynamicData(id=", str, ", value=", str2, ", type="), this.type, ", associatedParams=", this.associatedParams, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.id);
        dest.writeString(this.value);
        dest.writeString(this.type);
        List<AssociatedParam> list = this.associatedParams;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        Iterator itN = j4.n(dest, 1, list);
        while (itN.hasNext()) {
            ((AssociatedParam) itN.next()).writeToParcel(dest, flags);
        }
    }
}
