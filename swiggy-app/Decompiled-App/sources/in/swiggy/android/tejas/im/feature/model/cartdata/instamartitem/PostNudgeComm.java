package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000254B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ@\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b!\u0010\u001eJ\u0010\u0010\"\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010(\u0012\u0004\b*\u0010+\u001a\u0004\b)\u0010\u0019R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010(\u0012\u0004\b-\u0010+\u001a\u0004\b,\u0010\u0019R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010.\u0012\u0004\b0\u0010+\u001a\u0004\b/\u0010\u001cR\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00101\u0012\u0004\b3\u0010+\u001a\u0004\b2\u0010\u001e¨\u00066"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/PostNudgeComm;", "", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Title;", EntityTileTextContainer.TITLE, "subtitle", "", "timeout", "", "type", "<init>", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Title;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Title;Ljava/lang/Integer;Ljava/lang/String;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Title;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Title;Ljava/lang/Integer;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/PostNudgeComm;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Title;", "component2", "component3", "()Ljava/lang/Integer;", "component4", "()Ljava/lang/String;", "copy", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Title;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Title;Ljava/lang/Integer;Ljava/lang/String;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/PostNudgeComm;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/Title;", "getTitle", "getTitle$annotations", "()V", "getSubtitle", "getSubtitle$annotations", "Ljava/lang/Integer;", "getTimeout", "getTimeout$annotations", "Ljava/lang/String;", "getType", "getType$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class PostNudgeComm {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("subtitle")
    private final Title subtitle;

    @SerializedName("timeout")
    private final Integer timeout;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final Title title;

    @SerializedName("type")
    private final String type;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/PostNudgeComm$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/PostNudgeComm;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return PostNudgeComm$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ PostNudgeComm(int i2, Title title, Title title2, Integer num, String str, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.title = null;
        } else {
            this.title = title;
        }
        if ((i2 & 2) == 0) {
            this.subtitle = null;
        } else {
            this.subtitle = title2;
        }
        if ((i2 & 4) == 0) {
            this.timeout = null;
        } else {
            this.timeout = num;
        }
        if ((i2 & 8) == 0) {
            this.type = null;
        } else {
            this.type = str;
        }
    }

    public static /* synthetic */ PostNudgeComm copy$default(PostNudgeComm postNudgeComm, Title title, Title title2, Integer num, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            title = postNudgeComm.title;
        }
        if ((i2 & 2) != 0) {
            title2 = postNudgeComm.subtitle;
        }
        if ((i2 & 4) != 0) {
            num = postNudgeComm.timeout;
        }
        if ((i2 & 8) != 0) {
            str = postNudgeComm.type;
        }
        return postNudgeComm.copy(title, title2, num, str);
    }

    public static /* synthetic */ void getSubtitle$annotations() {
    }

    public static /* synthetic */ void getTimeout$annotations() {
    }

    public static /* synthetic */ void getTitle$annotations() {
    }

    public static /* synthetic */ void getType$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(PostNudgeComm self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.title != null) {
            output.i(serialDesc, 0, Title$$serializer.INSTANCE, self.title);
        }
        if (output.o(serialDesc) || self.subtitle != null) {
            output.i(serialDesc, 1, Title$$serializer.INSTANCE, self.subtitle);
        }
        if (output.o(serialDesc) || self.timeout != null) {
            output.i(serialDesc, 2, o0.f88561a, self.timeout);
        }
        if (!output.o(serialDesc) && self.type == null) {
            return;
        }
        output.i(serialDesc, 3, z1.f88597a, self.type);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Title getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Title getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getTimeout() {
        return this.timeout;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final PostNudgeComm copy(Title title, Title subtitle, Integer timeout, String type) {
        return new PostNudgeComm(title, subtitle, timeout, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostNudgeComm)) {
            return false;
        }
        PostNudgeComm postNudgeComm = (PostNudgeComm) other;
        return Intrinsics.e(this.title, postNudgeComm.title) && Intrinsics.e(this.subtitle, postNudgeComm.subtitle) && Intrinsics.e(this.timeout, postNudgeComm.timeout) && Intrinsics.e(this.type, postNudgeComm.type);
    }

    public final Title getSubtitle() {
        return this.subtitle;
    }

    public final Integer getTimeout() {
        return this.timeout;
    }

    public final Title getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        Title title = this.title;
        int iHashCode = (title == null ? 0 : title.hashCode()) * 31;
        Title title2 = this.subtitle;
        int iHashCode2 = (iHashCode + (title2 == null ? 0 : title2.hashCode())) * 31;
        Integer num = this.timeout;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.type;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PostNudgeComm(title=" + this.title + ", subtitle=" + this.subtitle + ", timeout=" + this.timeout + ", type=" + this.type + ")";
    }

    public PostNudgeComm() {
        this((Title) null, (Title) null, (Integer) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public PostNudgeComm(Title title, Title title2, Integer num, String str) {
        this.title = title;
        this.subtitle = title2;
        this.timeout = num;
        this.type = str;
    }

    public /* synthetic */ PostNudgeComm(Title title, Title title2, Integer num, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : title, (i2 & 2) != 0 ? null : title2, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : str);
    }
}
