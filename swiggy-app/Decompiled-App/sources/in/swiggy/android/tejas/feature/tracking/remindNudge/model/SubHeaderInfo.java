package in.swiggy.android.tejas.feature.tracking.remindNudge.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.j;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \r2\u00020\u0001:\u0002\u000e\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/feature/tracking/remindNudge/model/SubHeaderInfo;", "Landroid/os/Parcelable;", "Lin/swiggy/android/tejas/feature/tracking/remindNudge/model/Title;", EntityTileTextContainer.TITLE, "Lin/swiggy/android/tejas/feature/tracking/remindNudge/model/Title;", "c", "()Lin/swiggy/android/tejas/feature/tracking/remindNudge/model/Title;", "", "Lin/swiggy/android/tejas/feature/tracking/remindNudge/model/HalfCardSectionInfo;", "bulletInfo", "Ljava/util/List;", "b", "()Ljava/util/List;", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class SubHeaderInfo implements Parcelable {
    private final List<HalfCardSectionInfo> bulletInfo;
    private final Title title;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    public static final Parcelable.Creator<SubHeaderInfo> CREATOR = new c();

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.systemcheck.tools.c(26))};

    public static final /* synthetic */ class a implements f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.feature.tracking.remindNudge.model.SubHeaderInfo", aVar, 2);
            l1Var.k(EntityTileTextContainer.TITLE, true);
            l1Var.k("bulletInfo", true);
            descriptor = l1Var;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            return new KSerializer[]{j.x(Title.a.INSTANCE), j.x((KSerializer) SubHeaderInfo.$childSerializers[1].getF87262a())};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            Lazy[] lazyArr = SubHeaderInfo.$childSerializers;
            boolean z = true;
            int i2 = 0;
            Title title = null;
            List list = null;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                if (iO == -1) {
                    z = false;
                } else if (iO == 0) {
                    title = (Title) aVarB.n(serialDescriptor, 0, Title.a.INSTANCE, title);
                    i2 |= 1;
                } else {
                    if (iO != 1) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    list = (List) aVarB.n(serialDescriptor, 1, (kotlinx.serialization.b) lazyArr[1].getF87262a(), list);
                    i2 |= 2;
                }
            }
            aVarB.c(serialDescriptor);
            return new SubHeaderInfo(i2, title, list);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            SubHeaderInfo subHeaderInfo = (SubHeaderInfo) obj;
            subHeaderInfo.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            SubHeaderInfo.e(subHeaderInfo, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public static final class c implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            ArrayList arrayList = null;
            Title titleCreateFromParcel = parcel.readInt() == 0 ? null : Title.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                int i2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i2);
                int iA = 0;
                while (iA != i2) {
                    iA = h.a(HalfCardSectionInfo.CREATOR, parcel, arrayList2, iA, 1);
                }
                arrayList = arrayList2;
            }
            return new SubHeaderInfo(titleCreateFromParcel, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new SubHeaderInfo[i2];
        }
    }

    public /* synthetic */ SubHeaderInfo(int i2, Title title, List list) {
        if ((i2 & 1) == 0) {
            this.title = null;
        } else {
            this.title = title;
        }
        if ((i2 & 2) == 0) {
            this.bulletInfo = null;
        } else {
            this.bulletInfo = list;
        }
    }

    public static final /* synthetic */ void e(SubHeaderInfo subHeaderInfo, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        if (bVar.o(serialDescriptor) || subHeaderInfo.title != null) {
            bVar.i(serialDescriptor, 0, Title.a.INSTANCE, subHeaderInfo.title);
        }
        if (!bVar.o(serialDescriptor) && subHeaderInfo.bulletInfo == null) {
            return;
        }
        bVar.i(serialDescriptor, 1, lazyArr[1].getF87262a(), subHeaderInfo.bulletInfo);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getBulletInfo() {
        return this.bulletInfo;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Title getTitle() {
        return this.title;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubHeaderInfo)) {
            return false;
        }
        SubHeaderInfo subHeaderInfo = (SubHeaderInfo) obj;
        return Intrinsics.e(this.title, subHeaderInfo.title) && Intrinsics.e(this.bulletInfo, subHeaderInfo.bulletInfo);
    }

    public final int hashCode() {
        Title title = this.title;
        int iHashCode = (title == null ? 0 : title.hashCode()) * 31;
        List<HalfCardSectionInfo> list = this.bulletInfo;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "SubHeaderInfo(title=" + this.title + ", bulletInfo=" + this.bulletInfo + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        Title title = this.title;
        if (title == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            title.writeToParcel(parcel, i2);
        }
        List<HalfCardSectionInfo> list = this.bulletInfo;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        Iterator itN = j4.n(parcel, 1, list);
        while (itN.hasNext()) {
            ((HalfCardSectionInfo) itN.next()).writeToParcel(parcel, i2);
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.tracking.remindNudge.model.SubHeaderInfo$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return a.INSTANCE;
        }

        private Companion() {
        }
    }

    public SubHeaderInfo(Title title, List list) {
        this.title = title;
        this.bulletInfo = list;
    }

    public SubHeaderInfo() {
        this(null, null);
    }
}
