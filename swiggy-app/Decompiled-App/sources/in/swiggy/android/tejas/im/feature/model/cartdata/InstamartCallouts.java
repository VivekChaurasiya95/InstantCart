package in.swiggy.android.tejas.im.feature.model.cartdata;

import androidx.compose.ui.unit.a;
import com.appsflyer.AdRevenueScheme;
import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.util.Constants;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0087\b\u0018\u0000 A2\u00020\u0001:\u0002BABG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rBg\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0014J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0014J\u0010\u0010\u001a\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ`\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0014J\u0010\u0010 \u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$J'\u0010-\u001a\u00020*2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0001¢\u0006\u0004\b+\u0010,R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010.\u0012\u0004\b0\u00101\u001a\u0004\b/\u0010\u0014R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010.\u0012\u0004\b3\u00101\u001a\u0004\b2\u0010\u0014R \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010.\u0012\u0004\b5\u00101\u001a\u0004\b4\u0010\u0014R \u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010.\u0012\u0004\b7\u00101\u001a\u0004\b6\u0010\u0014R \u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010.\u0012\u0004\b9\u00101\u001a\u0004\b8\u0010\u0014R \u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010.\u0012\u0004\b;\u00101\u001a\u0004\b:\u0010\u0014R \u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010<\u0012\u0004\b>\u00101\u001a\u0004\b=\u0010\u001bR \u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010<\u0012\u0004\b@\u00101\u001a\u0004\b?\u0010\u001b¨\u0006C"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartCallouts;", "", "", "type", "icon", AdRevenueScheme.PLACEMENT, EntityTileTextContainer.TITLE, Constants.SessionReplay.OFFLINE_KEY_BODY, AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, "", "enabled", "forward", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Z", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartCallouts;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartCallouts;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getType", "getType$annotations", "()V", "getIcon", "getIcon$annotations", "getPlacement", "getPlacement$annotations", "getTitle", "getTitle$annotations", "getBody", "getBody$annotations", "getReason", "getReason$annotations", "Z", "getEnabled", "getEnabled$annotations", "getForward", "getForward$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class InstamartCallouts {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName(Constants.SessionReplay.OFFLINE_KEY_BODY)
    @NotNull
    private final String body;

    @SerializedName("enabled")
    private final boolean enabled;

    @SerializedName("forward")
    private final boolean forward;

    @SerializedName("icon")
    @NotNull
    private final String icon;

    @SerializedName(AdRevenueScheme.PLACEMENT)
    @NotNull
    private final String placement;

    @SerializedName(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE)
    @NotNull
    private final String reason;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    @SerializedName("type")
    @NotNull
    private final String type;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartCallouts$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/InstamartCallouts;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return InstamartCallouts$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ InstamartCallouts(int i2, String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, u1 u1Var) {
        if (255 != (i2 & 255)) {
            a2.b(i2, 255, InstamartCallouts$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.type = str;
        this.icon = str2;
        this.placement = str3;
        this.title = str4;
        this.body = str5;
        this.reason = str6;
        this.enabled = z;
        this.forward = z2;
    }

    public static /* synthetic */ InstamartCallouts copy$default(InstamartCallouts instamartCallouts, String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = instamartCallouts.type;
        }
        if ((i2 & 2) != 0) {
            str2 = instamartCallouts.icon;
        }
        if ((i2 & 4) != 0) {
            str3 = instamartCallouts.placement;
        }
        if ((i2 & 8) != 0) {
            str4 = instamartCallouts.title;
        }
        if ((i2 & 16) != 0) {
            str5 = instamartCallouts.body;
        }
        if ((i2 & 32) != 0) {
            str6 = instamartCallouts.reason;
        }
        if ((i2 & 64) != 0) {
            z = instamartCallouts.enabled;
        }
        if ((i2 & 128) != 0) {
            z2 = instamartCallouts.forward;
        }
        boolean z3 = z;
        boolean z4 = z2;
        String str7 = str5;
        String str8 = str6;
        return instamartCallouts.copy(str, str2, str3, str4, str7, str8, z3, z4);
    }

    public static /* synthetic */ void getBody$annotations() {
    }

    public static /* synthetic */ void getEnabled$annotations() {
    }

    public static /* synthetic */ void getForward$annotations() {
    }

    public static /* synthetic */ void getIcon$annotations() {
    }

    public static /* synthetic */ void getPlacement$annotations() {
    }

    public static /* synthetic */ void getReason$annotations() {
    }

    public static /* synthetic */ void getTitle$annotations() {
    }

    public static /* synthetic */ void getType$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(InstamartCallouts self, b output, SerialDescriptor serialDesc) {
        output.z(serialDesc, 0, self.type);
        output.z(serialDesc, 1, self.icon);
        output.z(serialDesc, 2, self.placement);
        output.z(serialDesc, 3, self.title);
        output.z(serialDesc, 4, self.body);
        output.z(serialDesc, 5, self.reason);
        output.y(serialDesc, 6, self.enabled);
        output.y(serialDesc, 7, self.forward);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPlacement() {
        return this.placement;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getForward() {
        return this.forward;
    }

    @NotNull
    public final InstamartCallouts copy(@NotNull String type, @NotNull String icon, @NotNull String placement, @NotNull String title, @NotNull String body, @NotNull String reason, boolean enabled, boolean forward) {
        a.w(type, icon, placement, title, body);
        reason.getClass();
        return new InstamartCallouts(type, icon, placement, title, body, reason, enabled, forward);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstamartCallouts)) {
            return false;
        }
        InstamartCallouts instamartCallouts = (InstamartCallouts) other;
        return Intrinsics.e(this.type, instamartCallouts.type) && Intrinsics.e(this.icon, instamartCallouts.icon) && Intrinsics.e(this.placement, instamartCallouts.placement) && Intrinsics.e(this.title, instamartCallouts.title) && Intrinsics.e(this.body, instamartCallouts.body) && Intrinsics.e(this.reason, instamartCallouts.reason) && this.enabled == instamartCallouts.enabled && this.forward == instamartCallouts.forward;
    }

    @NotNull
    public final String getBody() {
        return this.body;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final boolean getForward() {
        return this.forward;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getPlacement() {
        return this.placement;
    }

    @NotNull
    public final String getReason() {
        return this.reason;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return Boolean.hashCode(this.forward) + w.c(w.b(w.b(w.b(w.b(w.b(this.type.hashCode() * 31, 31, this.icon), 31, this.placement), 31, this.title), 31, this.body), 31, this.reason), 31, this.enabled);
    }

    @NotNull
    public String toString() {
        String str = this.type;
        String str2 = this.icon;
        String str3 = this.placement;
        String str4 = this.title;
        String str5 = this.body;
        String str6 = this.reason;
        boolean z = this.enabled;
        boolean z2 = this.forward;
        StringBuilder sbW = w.w("InstamartCallouts(type=", str, ", icon=", str2, ", placement=");
        a.z(sbW, str3, ", title=", str4, ", body=");
        a.z(sbW, str5, ", reason=", str6, ", enabled=");
        return k.k(sbW, z, ", forward=", z2, ")");
    }

    public InstamartCallouts(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, boolean z, boolean z2) {
        a.w(str, str2, str3, str4, str5);
        str6.getClass();
        this.type = str;
        this.icon = str2;
        this.placement = str3;
        this.title = str4;
        this.body = str5;
        this.reason = str6;
        this.enabled = z;
        this.forward = z2;
    }
}
