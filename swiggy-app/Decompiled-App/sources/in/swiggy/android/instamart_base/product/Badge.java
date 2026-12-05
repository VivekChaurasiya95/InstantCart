package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.instamart.config.s;
import java.io.Serializable;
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
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 ;2\u00020\u00012\u00020\u0002:\u0002<;B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fBM\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010 \u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\r¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0010\u0010%\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b%\u0010#J\u0010\u0010&\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b(\u0010)JD\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b,\u0010#J\u0010\u0010-\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b-\u0010\u001cJ\u001a\u00101\u001a\u0002002\b\u0010/\u001a\u0004\u0018\u00010.HÖ\u0003¢\u0006\u0004\b1\u00102R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00103\u001a\u0004\b4\u0010#R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u00103\u001a\u0004\b5\u0010#R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u00103\u001a\u0004\b6\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u00107\u001a\u0004\b8\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00109\u001a\u0004\b:\u0010)¨\u0006="}, d2 = {"Lin/swiggy/android/instamart_base/product/Badge;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "textColor", "backgroundColor", "Lin/swiggy/android/instamart_base/product/BadgeType;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.BADGE_TYPE, "Lin/swiggy/android/instamart_base/product/Icon;", "icon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/BadgeType;Lin/swiggy/android/instamart_base/product/Icon;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/BadgeType;Lin/swiggy/android/instamart_base/product/Icon;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/Badge;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lin/swiggy/android/instamart_base/product/BadgeType;", "component5", "()Lin/swiggy/android/instamart_base/product/Icon;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/BadgeType;Lin/swiggy/android/instamart_base/product/Icon;)Lin/swiggy/android/instamart_base/product/Badge;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "getTextColor", "getBackgroundColor", "Lin/swiggy/android/instamart_base/product/BadgeType;", "getBadgeType", "Lin/swiggy/android/instamart_base/product/Icon;", "getIcon", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class Badge implements Serializable, Parcelable {

    @NotNull
    private final String backgroundColor;

    @NotNull
    private final BadgeType badgeType;
    private final Icon icon;

    @NotNull
    private final String text;

    @NotNull
    private final String textColor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<Badge> CREATOR = new Creator();

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new s(12)), null};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/Badge$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/Badge;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return Badge$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<Badge> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Badge createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Badge(parcel.readString(), parcel.readString(), parcel.readString(), BadgeType.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Icon.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Badge[] newArray(int i2) {
            return new Badge[i2];
        }
    }

    public /* synthetic */ Badge(int i2, String str, String str2, String str3, BadgeType badgeType, Icon icon, u1 u1Var) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, Badge$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.text = str;
        this.textColor = str2;
        this.backgroundColor = str3;
        this.badgeType = badgeType;
        if ((i2 & 16) == 0) {
            this.icon = null;
        } else {
            this.icon = icon;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer _childSerializers$_anonymous_() {
        BadgeType[] badgeTypeArrValues = BadgeType.values();
        badgeTypeArrValues.getClass();
        return new b0("in.swiggy.android.instamart_base.product.BadgeType", badgeTypeArrValues);
    }

    public static /* synthetic */ Badge copy$default(Badge badge, String str, String str2, String str3, BadgeType badgeType, Icon icon, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = badge.text;
        }
        if ((i2 & 2) != 0) {
            str2 = badge.textColor;
        }
        if ((i2 & 4) != 0) {
            str3 = badge.backgroundColor;
        }
        if ((i2 & 8) != 0) {
            badgeType = badge.badgeType;
        }
        if ((i2 & 16) != 0) {
            icon = badge.icon;
        }
        Icon icon2 = icon;
        String str4 = str3;
        return badge.copy(str, str2, str4, badgeType, icon2);
    }

    public static final /* synthetic */ void write$Self$instamart_base(Badge self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.z(serialDesc, 0, self.text);
        output.z(serialDesc, 1, self.textColor);
        output.z(serialDesc, 2, self.backgroundColor);
        output.C(serialDesc, 3, lazyArr[3].getF87262a(), self.badgeType);
        if (!output.o(serialDesc) && self.icon == null) {
            return;
        }
        output.i(serialDesc, 4, Icon$$serializer.INSTANCE, self.icon);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BadgeType getBadgeType() {
        return this.badgeType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    public final Badge copy(@NotNull String text, @NotNull String textColor, @NotNull String backgroundColor, @NotNull BadgeType badgeType, Icon icon) {
        text.getClass();
        textColor.getClass();
        backgroundColor.getClass();
        badgeType.getClass();
        return new Badge(text, textColor, backgroundColor, badgeType, icon);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Badge)) {
            return false;
        }
        Badge badge = (Badge) other;
        return Intrinsics.e(this.text, badge.text) && Intrinsics.e(this.textColor, badge.textColor) && Intrinsics.e(this.backgroundColor, badge.backgroundColor) && this.badgeType == badge.badgeType && Intrinsics.e(this.icon, badge.icon);
    }

    @NotNull
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    public final BadgeType getBadgeType() {
        return this.badgeType;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        int iHashCode = (this.badgeType.hashCode() + w.b(w.b(this.text.hashCode() * 31, 31, this.textColor), 31, this.backgroundColor)) * 31;
        Icon icon = this.icon;
        return iHashCode + (icon == null ? 0 : icon.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.text;
        String str2 = this.textColor;
        String str3 = this.backgroundColor;
        BadgeType badgeType = this.badgeType;
        Icon icon = this.icon;
        StringBuilder sbW = w.w("Badge(text=", str, ", textColor=", str2, ", backgroundColor=");
        sbW.append(str3);
        sbW.append(", badgeType=");
        sbW.append(badgeType);
        sbW.append(", icon=");
        sbW.append(icon);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.text);
        dest.writeString(this.textColor);
        dest.writeString(this.backgroundColor);
        this.badgeType.writeToParcel(dest, flags);
        Icon icon = this.icon;
        if (icon == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            icon.writeToParcel(dest, flags);
        }
    }

    public Badge(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull BadgeType badgeType, Icon icon) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        badgeType.getClass();
        this.text = str;
        this.textColor = str2;
        this.backgroundColor = str3;
        this.badgeType = badgeType;
        this.icon = icon;
    }

    public /* synthetic */ Badge(String str, String str2, String str3, BadgeType badgeType, Icon icon, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, badgeType, (i2 & 16) != 0 ? null : icon);
    }
}
