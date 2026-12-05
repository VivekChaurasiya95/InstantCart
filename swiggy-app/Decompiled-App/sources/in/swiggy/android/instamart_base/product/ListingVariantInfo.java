package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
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
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 22\u00020\u00012\u00020\u0002:\u000232B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tB5\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b!\u0010\"J*\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b(\u0010\u0019J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b/\u0010 R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\b1\u0010\"¨\u00064"}, d2 = {"Lin/swiggy/android/instamart_base/product/ListingVariantInfo;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "Lin/swiggy/android/instamart_base/product/ListingVariantDisplayStyle;", "displayStyle", "", "Lin/swiggy/android/instamart_base/product/ListingVariantOption;", "options", "<init>", "(Lin/swiggy/android/instamart_base/product/ListingVariantDisplayStyle;Ljava/util/List;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILin/swiggy/android/instamart_base/product/ListingVariantDisplayStyle;Ljava/util/List;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/ListingVariantInfo;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Lin/swiggy/android/instamart_base/product/ListingVariantDisplayStyle;", "component2", "()Ljava/util/List;", "copy", "(Lin/swiggy/android/instamart_base/product/ListingVariantDisplayStyle;Ljava/util/List;)Lin/swiggy/android/instamart_base/product/ListingVariantInfo;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/instamart_base/product/ListingVariantDisplayStyle;", "getDisplayStyle", "Ljava/util/List;", "getOptions", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class ListingVariantInfo implements Serializable, Parcelable {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;

    @NotNull
    private final ListingVariantDisplayStyle displayStyle;

    @NotNull
    private final List<ListingVariantOption> options;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<ListingVariantInfo> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/ListingVariantInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/ListingVariantInfo;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return ListingVariantInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<ListingVariantInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ListingVariantInfo createFromParcel(Parcel parcel) {
            parcel.getClass();
            ListingVariantDisplayStyle listingVariantDisplayStyleCreateFromParcel = ListingVariantDisplayStyle.CREATOR.createFromParcel(parcel);
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int iA = 0;
            while (iA != i2) {
                iA = h.a(ListingVariantOption.CREATOR, parcel, arrayList, iA, 1);
            }
            return new ListingVariantInfo(listingVariantDisplayStyleCreateFromParcel, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ListingVariantInfo[] newArray(int i2) {
            return new ListingVariantInfo[i2];
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(22)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(23))};
    }

    public /* synthetic */ ListingVariantInfo(int i2, ListingVariantDisplayStyle listingVariantDisplayStyle, List list, u1 u1Var) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, ListingVariantInfo$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.displayStyle = listingVariantDisplayStyle;
        this.options = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer _childSerializers$_anonymous_() {
        ListingVariantDisplayStyle[] listingVariantDisplayStyleArrValues = ListingVariantDisplayStyle.values();
        listingVariantDisplayStyleArrValues.getClass();
        return new b0("in.swiggy.android.instamart_base.product.ListingVariantDisplayStyle", listingVariantDisplayStyleArrValues);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new e(ListingVariantOption$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ListingVariantInfo copy$default(ListingVariantInfo listingVariantInfo, ListingVariantDisplayStyle listingVariantDisplayStyle, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            listingVariantDisplayStyle = listingVariantInfo.displayStyle;
        }
        if ((i2 & 2) != 0) {
            list = listingVariantInfo.options;
        }
        return listingVariantInfo.copy(listingVariantDisplayStyle, list);
    }

    public static final /* synthetic */ void write$Self$instamart_base(ListingVariantInfo self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.C(serialDesc, 0, lazyArr[0].getF87262a(), self.displayStyle);
        output.C(serialDesc, 1, lazyArr[1].getF87262a(), self.options);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ListingVariantDisplayStyle getDisplayStyle() {
        return this.displayStyle;
    }

    @NotNull
    public final List<ListingVariantOption> component2() {
        return this.options;
    }

    @NotNull
    public final ListingVariantInfo copy(@NotNull ListingVariantDisplayStyle displayStyle, @NotNull List<ListingVariantOption> options) {
        displayStyle.getClass();
        options.getClass();
        return new ListingVariantInfo(displayStyle, options);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListingVariantInfo)) {
            return false;
        }
        ListingVariantInfo listingVariantInfo = (ListingVariantInfo) other;
        return this.displayStyle == listingVariantInfo.displayStyle && Intrinsics.e(this.options, listingVariantInfo.options);
    }

    @NotNull
    public final ListingVariantDisplayStyle getDisplayStyle() {
        return this.displayStyle;
    }

    @NotNull
    public final List<ListingVariantOption> getOptions() {
        return this.options;
    }

    public int hashCode() {
        return this.options.hashCode() + (this.displayStyle.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "ListingVariantInfo(displayStyle=" + this.displayStyle + ", options=" + this.options + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        this.displayStyle.writeToParcel(dest, flags);
        Iterator itR = x0.r(this.options, dest);
        while (itR.hasNext()) {
            ((ListingVariantOption) itR.next()).writeToParcel(dest, flags);
        }
    }

    public ListingVariantInfo(@NotNull ListingVariantDisplayStyle listingVariantDisplayStyle, @NotNull List<ListingVariantOption> list) {
        listingVariantDisplayStyle.getClass();
        list.getClass();
        this.displayStyle = listingVariantDisplayStyle;
        this.options = list;
    }
}
