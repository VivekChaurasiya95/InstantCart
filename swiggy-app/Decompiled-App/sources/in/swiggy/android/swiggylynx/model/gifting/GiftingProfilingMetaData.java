package in.swiggy.android.swiggylynx.model.gifting;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dagger.j4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0004\u0003\u0004\u0005\u0002¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/model/gifting/GiftingProfilingMetaData;", "Landroid/os/Parcelable;", "Companion", "Answer", "Value", "$serializer", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class GiftingProfilingMetaData implements Parcelable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f64911d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64912a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f64913c;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public static final Parcelable.Creator<GiftingProfilingMetaData> CREATOR = new b();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/model/gifting/GiftingProfilingMetaData$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/model/gifting/GiftingProfilingMetaData;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return GiftingProfilingMetaData$$serializer.INSTANCE;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f64911d = new Lazy[]{null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.searchresults.aisearchloader.b(19)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.searchresults.aisearchloader.b(20))};
    }

    public /* synthetic */ GiftingProfilingMetaData(int i2, String str, List list, Map map) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, GiftingProfilingMetaData$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f64912a = str;
        this.b = map;
        this.f64913c = list;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GiftingProfilingMetaData)) {
            return false;
        }
        GiftingProfilingMetaData giftingProfilingMetaData = (GiftingProfilingMetaData) obj;
        return Intrinsics.e(this.f64912a, giftingProfilingMetaData.f64912a) && Intrinsics.e(this.b, giftingProfilingMetaData.b) && Intrinsics.e(this.f64913c, giftingProfilingMetaData.f64913c);
    }

    public final int hashCode() {
        String str = this.f64912a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map map = this.b;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        List list = this.f64913c;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GiftingProfilingMetaData(collectionName=");
        sb.append(this.f64912a);
        sb.append(", urlQueryParams=");
        sb.append(this.b);
        sb.append(", answers=");
        return a1.m(sb, this.f64913c, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f64912a);
        Map map = this.b;
        if (map == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map.size());
            for (Map.Entry entry : map.entrySet()) {
                parcel.writeString((String) entry.getKey());
                parcel.writeString((String) entry.getValue());
            }
        }
        List list = this.f64913c;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        Iterator itN = j4.n(parcel, 1, list);
        while (itN.hasNext()) {
            ((Answer) itN.next()).writeToParcel(parcel, i2);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/model/gifting/GiftingProfilingMetaData$Answer;", "Landroid/os/Parcelable;", "Companion", "$serializer", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @g
    public static final /* data */ class Answer implements Parcelable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f64915a;
        public final List b;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion();

        @NotNull
        public static final Parcelable.Creator<Answer> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Lazy[] f64914c = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.searchresults.aisearchloader.b(21))};

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/model/gifting/GiftingProfilingMetaData$Answer$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/model/gifting/GiftingProfilingMetaData$Answer;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            @NotNull
            public final KSerializer serializer() {
                return GiftingProfilingMetaData$Answer$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Answer(String str, int i2, List list) {
            if (3 != (i2 & 3)) {
                a2.b(i2, 3, GiftingProfilingMetaData$Answer$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this.f64915a = str;
            this.b = list;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Answer)) {
                return false;
            }
            Answer answer = (Answer) obj;
            return Intrinsics.e(this.f64915a, answer.f64915a) && Intrinsics.e(this.b, answer.b);
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f64915a.hashCode() * 31);
        }

        public final String toString() {
            return androidx.activity.a.j("Answer(key=", this.f64915a, ", values=", this.b, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.getClass();
            parcel.writeString(this.f64915a);
            Iterator itR = x0.r(this.b, parcel);
            while (itR.hasNext()) {
                ((Value) itR.next()).writeToParcel(parcel, i2);
            }
        }

        public Answer(String str, ArrayList arrayList) {
            str.getClass();
            this.f64915a = str;
            this.b = arrayList;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/model/gifting/GiftingProfilingMetaData$Value;", "Landroid/os/Parcelable;", "Companion", "$serializer", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @g
    public static final /* data */ class Value implements Parcelable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f64916a;
        public final String b;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion();

        @NotNull
        public static final Parcelable.Creator<Value> CREATOR = new c();

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/model/gifting/GiftingProfilingMetaData$Value$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/model/gifting/GiftingProfilingMetaData$Value;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            @NotNull
            public final KSerializer serializer() {
                return GiftingProfilingMetaData$Value$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Value(int i2, String str, String str2) {
            if (3 != (i2 & 3)) {
                a2.b(i2, 3, GiftingProfilingMetaData$Value$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this.f64916a = str;
            this.b = str2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Value)) {
                return false;
            }
            Value value = (Value) obj;
            return Intrinsics.e(this.f64916a, value.f64916a) && Intrinsics.e(this.b, value.b);
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f64916a.hashCode() * 31);
        }

        public final String toString() {
            return l.q("Value(value=", this.f64916a, ", label=", this.b, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.getClass();
            parcel.writeString(this.f64916a);
            parcel.writeString(this.b);
        }

        public Value(String str, String str2) {
            str.getClass();
            str2.getClass();
            this.f64916a = str;
            this.b = str2;
        }
    }

    public GiftingProfilingMetaData(String str, LinkedHashMap linkedHashMap, ArrayList arrayList) {
        this.f64912a = str;
        this.b = linkedHashMap;
        this.f64913c = arrayList;
    }
}
