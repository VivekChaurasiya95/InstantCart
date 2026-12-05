package in.swiggy.android.addresskit.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.accounts.servicelines.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000234B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tB?\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010 J4\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010 J\u0010\u0010'\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b'\u0010\u0019J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010 R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b1\u0010 ¨\u00065"}, d2 = {"Lin/swiggy/android/addresskit/models/IacPnPayload;", "Landroid/os/Parcelable;", "", "addressId", "", "Lin/swiggy/android/addresskit/models/NudgeActions;", "nudgeActions", "triggerName", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$address_kit", "(Lin/swiggy/android/addresskit/models/IacPnPayload;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lin/swiggy/android/addresskit/models/IacPnPayload;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAddressId", "Ljava/util/List;", "getNudgeActions", "getTriggerName", "Companion", "in/swiggy/android/addresskit/models/d", "in/swiggy/android/addresskit/models/e", "address-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class IacPnPayload implements Parcelable {

    @NotNull
    private final String addressId;

    @NotNull
    private final List<NudgeActions> nudgeActions;

    @NotNull
    private final String triggerName;

    @NotNull
    public static final e Companion = new e();

    @NotNull
    public static final Parcelable.Creator<IacPnPayload> CREATOR = new Creator();

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new o(13)), null};

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<IacPnPayload> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final IacPnPayload createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int iA = 0;
            while (iA != i2) {
                iA = com.swiggy.gandalf.widgets.v2.h.a(NudgeActions.CREATOR, parcel, arrayList, iA, 1);
            }
            return new IacPnPayload(string, arrayList, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final IacPnPayload[] newArray(int i2) {
            return new IacPnPayload[i2];
        }
    }

    public /* synthetic */ IacPnPayload(int i2, String str, List list, String str2, u1 u1Var) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, d.f29945a.getDescriptor());
            throw null;
        }
        this.addressId = str;
        this.nudgeActions = list;
        this.triggerName = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.e(h.f29946a, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IacPnPayload copy$default(IacPnPayload iacPnPayload, String str, List list, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = iacPnPayload.addressId;
        }
        if ((i2 & 2) != 0) {
            list = iacPnPayload.nudgeActions;
        }
        if ((i2 & 4) != 0) {
            str2 = iacPnPayload.triggerName;
        }
        return iacPnPayload.copy(str, list, str2);
    }

    public static final /* synthetic */ void write$Self$address_kit(IacPnPayload self, kotlinx.serialization.encoding.b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.z(serialDesc, 0, self.addressId);
        output.C(serialDesc, 1, lazyArr[1].getF87262a(), self.nudgeActions);
        output.z(serialDesc, 2, self.triggerName);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    @NotNull
    public final List<NudgeActions> component2() {
        return this.nudgeActions;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTriggerName() {
        return this.triggerName;
    }

    @NotNull
    public final IacPnPayload copy(@NotNull String addressId, @NotNull List<NudgeActions> nudgeActions, @NotNull String triggerName) {
        addressId.getClass();
        nudgeActions.getClass();
        triggerName.getClass();
        return new IacPnPayload(addressId, nudgeActions, triggerName);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IacPnPayload)) {
            return false;
        }
        IacPnPayload iacPnPayload = (IacPnPayload) other;
        return Intrinsics.e(this.addressId, iacPnPayload.addressId) && Intrinsics.e(this.nudgeActions, iacPnPayload.nudgeActions) && Intrinsics.e(this.triggerName, iacPnPayload.triggerName);
    }

    @NotNull
    public final String getAddressId() {
        return this.addressId;
    }

    @NotNull
    public final List<NudgeActions> getNudgeActions() {
        return this.nudgeActions;
    }

    @NotNull
    public final String getTriggerName() {
        return this.triggerName;
    }

    public int hashCode() {
        return this.triggerName.hashCode() + l.d(this.addressId.hashCode() * 31, 31, this.nudgeActions);
    }

    @NotNull
    public String toString() {
        String str = this.addressId;
        List<NudgeActions> list = this.nudgeActions;
        return l.v(a1.q("IacPnPayload(addressId=", str, ", nudgeActions=", list, ", triggerName="), this.triggerName, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.addressId);
        Iterator itR = x0.r(this.nudgeActions, dest);
        while (itR.hasNext()) {
            ((NudgeActions) itR.next()).writeToParcel(dest, flags);
        }
        dest.writeString(this.triggerName);
    }

    public IacPnPayload(@NotNull String str, @NotNull List<NudgeActions> list, @NotNull String str2) {
        str.getClass();
        list.getClass();
        str2.getClass();
        this.addressId = str;
        this.nudgeActions = list;
        this.triggerName = str2;
    }
}
