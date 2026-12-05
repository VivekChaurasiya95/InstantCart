package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.instamart.config.s;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.io.Serializable;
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
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 ?2\u00020\u00012\u00020\u0002:\u0002@?BE\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0004\b\r\u0010\u000eBe\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\r\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010!\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\t¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b%\u0010$J\u0010\u0010&\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b&\u0010$J\u0010\u0010'\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b'\u0010$J\u0010\u0010(\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b(\u0010$J\u0010\u0010)\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b)\u0010\u001dJ\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0003¢\u0006\u0004\b*\u0010+J\\\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b.\u0010$J\u0010\u0010/\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b/\u0010\u001dJ\u001a\u00103\u001a\u0002022\b\u00101\u001a\u0004\u0018\u000100HÖ\u0003¢\u0006\u0004\b3\u00104R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00105\u001a\u0004\b6\u0010$R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u00105\u001a\u0004\b7\u0010$R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u00105\u001a\u0004\b8\u0010$R\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u00105\u001a\u0004\b9\u0010$R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u00105\u001a\u0004\b:\u0010$R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010;\u001a\u0004\b<\u0010\u001dR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010=\u001a\u0004\b>\u0010+¨\u0006A"}, d2 = {"Lin/swiggy/android/instamart_base/product/InstaUpAnchorTag;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", EntityTileTextContainer.TITLE, "titleColor", "subTitle", "subTitleColor", "backgroundColor", "", "actionIndex", "", "images", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/InstaUpAnchorTag;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)Lin/swiggy/android/instamart_base/product/InstaUpAnchorTag;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getTitleColor", "getSubTitle", "getSubTitleColor", "getBackgroundColor", "I", "getActionIndex", "Ljava/util/List;", "getImages", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class InstaUpAnchorTag implements Serializable, Parcelable {
    private final int actionIndex;

    @NotNull
    private final String backgroundColor;

    @NotNull
    private final List<String> images;

    @NotNull
    private final String subTitle;

    @NotNull
    private final String subTitleColor;

    @NotNull
    private final String title;

    @NotNull
    private final String titleColor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<InstaUpAnchorTag> CREATOR = new Creator();

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new s(17))};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/InstaUpAnchorTag$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/InstaUpAnchorTag;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return InstaUpAnchorTag$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<InstaUpAnchorTag> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InstaUpAnchorTag createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new InstaUpAnchorTag(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InstaUpAnchorTag[] newArray(int i2) {
            return new InstaUpAnchorTag[i2];
        }
    }

    public /* synthetic */ InstaUpAnchorTag(int i2, String str, String str2, String str3, String str4, String str5, int i3, List list, u1 u1Var) {
        if (127 != (i2 & 127)) {
            a2.b(i2, 127, InstaUpAnchorTag$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.title = str;
        this.titleColor = str2;
        this.subTitle = str3;
        this.subTitleColor = str4;
        this.backgroundColor = str5;
        this.actionIndex = i3;
        this.images = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(z1.f88597a, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InstaUpAnchorTag copy$default(InstaUpAnchorTag instaUpAnchorTag, String str, String str2, String str3, String str4, String str5, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = instaUpAnchorTag.title;
        }
        if ((i3 & 2) != 0) {
            str2 = instaUpAnchorTag.titleColor;
        }
        if ((i3 & 4) != 0) {
            str3 = instaUpAnchorTag.subTitle;
        }
        if ((i3 & 8) != 0) {
            str4 = instaUpAnchorTag.subTitleColor;
        }
        if ((i3 & 16) != 0) {
            str5 = instaUpAnchorTag.backgroundColor;
        }
        if ((i3 & 32) != 0) {
            i2 = instaUpAnchorTag.actionIndex;
        }
        if ((i3 & 64) != 0) {
            list = instaUpAnchorTag.images;
        }
        int i4 = i2;
        List list2 = list;
        String str6 = str5;
        String str7 = str3;
        return instaUpAnchorTag.copy(str, str2, str7, str4, str6, i4, list2);
    }

    public static final /* synthetic */ void write$Self$instamart_base(InstaUpAnchorTag self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.z(serialDesc, 0, self.title);
        output.z(serialDesc, 1, self.titleColor);
        output.z(serialDesc, 2, self.subTitle);
        output.z(serialDesc, 3, self.subTitleColor);
        output.z(serialDesc, 4, self.backgroundColor);
        output.u(5, self.actionIndex, serialDesc);
        output.C(serialDesc, 6, lazyArr[6].getF87262a(), self.images);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitleColor() {
        return this.titleColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubTitleColor() {
        return this.subTitleColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getActionIndex() {
        return this.actionIndex;
    }

    @NotNull
    public final List<String> component7() {
        return this.images;
    }

    @NotNull
    public final InstaUpAnchorTag copy(@NotNull String title, @NotNull String titleColor, @NotNull String subTitle, @NotNull String subTitleColor, @NotNull String backgroundColor, int actionIndex, @NotNull List<String> images) {
        androidx.compose.ui.unit.a.w(title, titleColor, subTitle, subTitleColor, backgroundColor);
        images.getClass();
        return new InstaUpAnchorTag(title, titleColor, subTitle, subTitleColor, backgroundColor, actionIndex, images);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstaUpAnchorTag)) {
            return false;
        }
        InstaUpAnchorTag instaUpAnchorTag = (InstaUpAnchorTag) other;
        return Intrinsics.e(this.title, instaUpAnchorTag.title) && Intrinsics.e(this.titleColor, instaUpAnchorTag.titleColor) && Intrinsics.e(this.subTitle, instaUpAnchorTag.subTitle) && Intrinsics.e(this.subTitleColor, instaUpAnchorTag.subTitleColor) && Intrinsics.e(this.backgroundColor, instaUpAnchorTag.backgroundColor) && this.actionIndex == instaUpAnchorTag.actionIndex && Intrinsics.e(this.images, instaUpAnchorTag.images);
    }

    public final int getActionIndex() {
        return this.actionIndex;
    }

    @NotNull
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    public final List<String> getImages() {
        return this.images;
    }

    @NotNull
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    public final String getSubTitleColor() {
        return this.subTitleColor;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTitleColor() {
        return this.titleColor;
    }

    public int hashCode() {
        return this.images.hashCode() + l.b(this.actionIndex, w.b(w.b(w.b(w.b(this.title.hashCode() * 31, 31, this.titleColor), 31, this.subTitle), 31, this.subTitleColor), 31, this.backgroundColor), 31);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.titleColor;
        String str3 = this.subTitle;
        String str4 = this.subTitleColor;
        String str5 = this.backgroundColor;
        int i2 = this.actionIndex;
        List<String> list = this.images;
        StringBuilder sbW = w.w("InstaUpAnchorTag(title=", str, ", titleColor=", str2, ", subTitle=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", subTitleColor=", str4, ", backgroundColor=");
        androidx.compose.ui.unit.a.y(sbW, str5, ", actionIndex=", i2, ", images=");
        return a1.m(sbW, list, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.title);
        dest.writeString(this.titleColor);
        dest.writeString(this.subTitle);
        dest.writeString(this.subTitleColor);
        dest.writeString(this.backgroundColor);
        dest.writeInt(this.actionIndex);
        dest.writeStringList(this.images);
    }

    public InstaUpAnchorTag(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i2, @NotNull List<String> list) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        list.getClass();
        this.title = str;
        this.titleColor = str2;
        this.subTitle = str3;
        this.subTitleColor = str4;
        this.backgroundColor = str5;
        this.actionIndex = i2;
        this.images = list;
    }
}
