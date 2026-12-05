package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.instamart.config.s;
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
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u0002;:B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\n\u0010\u000bB]\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\"J\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\"J\u0010\u0010&\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\"J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020\bHÆ\u0003¢\u0006\u0004\b'\u0010(JT\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bHÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b+\u0010\"J\u0010\u0010,\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b,\u0010\u001bJ\u001a\u00100\u001a\u00020/2\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b0\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\"R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b4\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b5\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u00102\u001a\u0004\b6\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b7\u0010\"R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00108\u001a\u0004\b9\u0010(¨\u0006<"}, d2 = {"Lin/swiggy/android/instamart_base/product/DefaultTag;", "Lin/swiggy/android/instamart_base/product/BaseVariationTag;", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "icon", "textColor", "textStyle", "backgroundColor", "", "labels", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/DefaultTag;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lin/swiggy/android/instamart_base/product/DefaultTag;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDescription", "getIcon", "getTextColor", "getTextStyle", "getBackgroundColor", "Ljava/util/List;", "getLabels", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class DefaultTag extends BaseVariationTag {

    @NotNull
    private final String backgroundColor;

    @NotNull
    private final String description;
    private final String icon;

    @NotNull
    private final List<String> labels;

    @NotNull
    private final String textColor;

    @NotNull
    private final String textStyle;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<DefaultTag> CREATOR = new Creator();

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new s(15))};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/DefaultTag$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/DefaultTag;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return DefaultTag$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<DefaultTag> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DefaultTag createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new DefaultTag(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DefaultTag[] newArray(int i2) {
            return new DefaultTag[i2];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DefaultTag(int i2, String str, String str2, String str3, String str4, String str5, List list, u1 u1Var) {
        super(null);
        if (63 != (i2 & 63)) {
            a2.b(i2, 63, DefaultTag$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.description = str;
        this.icon = str2;
        this.textColor = str3;
        this.textStyle = str4;
        this.backgroundColor = str5;
        this.labels = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(z1.f88597a, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DefaultTag copy$default(DefaultTag defaultTag, String str, String str2, String str3, String str4, String str5, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = defaultTag.description;
        }
        if ((i2 & 2) != 0) {
            str2 = defaultTag.icon;
        }
        if ((i2 & 4) != 0) {
            str3 = defaultTag.textColor;
        }
        if ((i2 & 8) != 0) {
            str4 = defaultTag.textStyle;
        }
        if ((i2 & 16) != 0) {
            str5 = defaultTag.backgroundColor;
        }
        if ((i2 & 32) != 0) {
            list = defaultTag.labels;
        }
        String str6 = str5;
        List list2 = list;
        return defaultTag.copy(str, str2, str3, str4, str6, list2);
    }

    public static final /* synthetic */ void write$Self$instamart_base(DefaultTag self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.z(serialDesc, 0, self.description);
        output.i(serialDesc, 1, z1.f88597a, self.icon);
        output.z(serialDesc, 2, self.textColor);
        output.z(serialDesc, 3, self.textStyle);
        output.z(serialDesc, 4, self.backgroundColor);
        output.C(serialDesc, 5, lazyArr[5].getF87262a(), self.labels);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTextStyle() {
        return this.textStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    public final List<String> component6() {
        return this.labels;
    }

    @NotNull
    public final DefaultTag copy(@NotNull String description, String icon, @NotNull String textColor, @NotNull String textStyle, @NotNull String backgroundColor, @NotNull List<String> labels) {
        description.getClass();
        textColor.getClass();
        textStyle.getClass();
        backgroundColor.getClass();
        labels.getClass();
        return new DefaultTag(description, icon, textColor, textStyle, backgroundColor, labels);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DefaultTag)) {
            return false;
        }
        DefaultTag defaultTag = (DefaultTag) other;
        return Intrinsics.e(this.description, defaultTag.description) && Intrinsics.e(this.icon, defaultTag.icon) && Intrinsics.e(this.textColor, defaultTag.textColor) && Intrinsics.e(this.textStyle, defaultTag.textStyle) && Intrinsics.e(this.backgroundColor, defaultTag.backgroundColor) && Intrinsics.e(this.labels, defaultTag.labels);
    }

    @NotNull
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final List<String> getLabels() {
        return this.labels;
    }

    @NotNull
    public final String getTextColor() {
        return this.textColor;
    }

    @NotNull
    public final String getTextStyle() {
        return this.textStyle;
    }

    public int hashCode() {
        int iHashCode = this.description.hashCode() * 31;
        String str = this.icon;
        return this.labels.hashCode() + w.b(w.b(w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.textColor), 31, this.textStyle), 31, this.backgroundColor);
    }

    @NotNull
    public String toString() {
        String str = this.description;
        String str2 = this.icon;
        String str3 = this.textColor;
        String str4 = this.textStyle;
        String str5 = this.backgroundColor;
        List<String> list = this.labels;
        StringBuilder sbW = w.w("DefaultTag(description=", str, ", icon=", str2, ", textColor=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", textStyle=", str4, ", backgroundColor=");
        return h.q(sbW, str5, ", labels=", list, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.description);
        dest.writeString(this.icon);
        dest.writeString(this.textColor);
        dest.writeString(this.textStyle);
        dest.writeString(this.backgroundColor);
        dest.writeStringList(this.labels);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultTag(@NotNull String str, String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull List<String> list) {
        super(null);
        str.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        list.getClass();
        this.description = str;
        this.icon = str2;
        this.textColor = str3;
        this.textStyle = str4;
        this.backgroundColor = str5;
        this.labels = list;
    }
}
