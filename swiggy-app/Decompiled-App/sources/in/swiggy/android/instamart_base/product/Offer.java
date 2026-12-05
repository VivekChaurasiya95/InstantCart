package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.instamart.config.s;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u0000 42\u00020\u00012\u00020\u0002:\u000254B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bB=\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0018\u0010%\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b%\u0010&J6\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b)\u0010$J\u0010\u0010*\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b*\u0010\u001bJ\u001a\u0010-\u001a\u00020\u00032\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010/\u001a\u0004\b\u0004\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00100\u001a\u0004\b1\u0010$R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\b3\u0010&¨\u00066"}, d2 = {"Lin/swiggy/android/instamart_base/product/Offer;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "isSuperOffer", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "Lin/swiggy/android/instamart_base/product/OfferHighlights;", "offerHighlights", "<init>", "(ZLjava/lang/String;Ljava/util/List;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IZLjava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/Offer;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "()Ljava/util/List;", "copy", "(ZLjava/lang/String;Ljava/util/List;)Lin/swiggy/android/instamart_base/product/Offer;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "Ljava/lang/String;", "getDescription", "Ljava/util/List;", "getOfferHighlights", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class Offer implements Serializable, Parcelable {

    @NotNull
    private final String description;
    private final boolean isSuperOffer;
    private final List<OfferHighlights> offerHighlights;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<Offer> CREATOR = new Creator();

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new s(27))};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/Offer$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/Offer;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return Offer$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<Offer> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Offer createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            parcel.getClass();
            int iA = 0;
            boolean z = parcel.readInt() != 0;
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i2);
                while (iA != i2) {
                    iA = h.a(OfferHighlights.CREATOR, parcel, arrayList2, iA, 1);
                }
                arrayList = arrayList2;
            }
            return new Offer(z, string, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Offer[] newArray(int i2) {
            return new Offer[i2];
        }
    }

    public /* synthetic */ Offer(int i2, boolean z, String str, List list, u1 u1Var) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, Offer$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.isSuperOffer = z;
        this.description = str;
        if ((i2 & 4) == 0) {
            this.offerHighlights = null;
        } else {
            this.offerHighlights = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(OfferHighlights$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Offer copy$default(Offer offer, boolean z, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = offer.isSuperOffer;
        }
        if ((i2 & 2) != 0) {
            str = offer.description;
        }
        if ((i2 & 4) != 0) {
            list = offer.offerHighlights;
        }
        return offer.copy(z, str, list);
    }

    public static final /* synthetic */ void write$Self$instamart_base(Offer self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.y(serialDesc, 0, self.isSuperOffer);
        output.z(serialDesc, 1, self.description);
        if (!output.o(serialDesc) && self.offerHighlights == null) {
            return;
        }
        output.i(serialDesc, 2, lazyArr[2].getF87262a(), self.offerHighlights);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSuperOffer() {
        return this.isSuperOffer;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final List<OfferHighlights> component3() {
        return this.offerHighlights;
    }

    @NotNull
    public final Offer copy(boolean isSuperOffer, @NotNull String description, List<OfferHighlights> offerHighlights) {
        description.getClass();
        return new Offer(isSuperOffer, description, offerHighlights);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Offer)) {
            return false;
        }
        Offer offer = (Offer) other;
        return this.isSuperOffer == offer.isSuperOffer && Intrinsics.e(this.description, offer.description) && Intrinsics.e(this.offerHighlights, offer.offerHighlights);
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final List<OfferHighlights> getOfferHighlights() {
        return this.offerHighlights;
    }

    public int hashCode() {
        int iB = w.b(Boolean.hashCode(this.isSuperOffer) * 31, 31, this.description);
        List<OfferHighlights> list = this.offerHighlights;
        return iB + (list == null ? 0 : list.hashCode());
    }

    public final boolean isSuperOffer() {
        return this.isSuperOffer;
    }

    @NotNull
    public String toString() {
        boolean z = this.isSuperOffer;
        String str = this.description;
        return a1.m(com.google.android.gms.internal.mlkit_genai_prompt.a.h("Offer(isSuperOffer=", ", description=", str, z, ", offerHighlights="), this.offerHighlights, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeInt(this.isSuperOffer ? 1 : 0);
        dest.writeString(this.description);
        List<OfferHighlights> list = this.offerHighlights;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        Iterator itN = j4.n(dest, 1, list);
        while (itN.hasNext()) {
            ((OfferHighlights) itN.next()).writeToParcel(dest, flags);
        }
    }

    public Offer(boolean z, @NotNull String str, List<OfferHighlights> list) {
        str.getClass();
        this.isSuperOffer = z;
        this.description = str;
        this.offerHighlights = list;
    }

    public /* synthetic */ Offer(boolean z, String str, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, (i2 & 4) != 0 ? null : list);
    }
}
