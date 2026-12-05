package in.swiggy.android.tejas.im.feature.model.cartdata;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001c\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u00020/B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ@\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u001aJ\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010&\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u001aR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010(\u001a\u0004\b*\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010\u001f¨\u00061"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/MetaDetails;", "", "", EntityTileTextContainer.TITLE, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lin/swiggy/android/tejas/im/feature/model/cartdata/FooterInfo;", "footerInfo", "", "rxShipment", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/FooterInfo;Ljava/lang/Boolean;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/FooterInfo;Ljava/lang/Boolean;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/MetaDetails;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/FooterInfo;", "component4", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/FooterInfo;Ljava/lang/Boolean;)Lin/swiggy/android/tejas/im/feature/model/cartdata/MetaDetails;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getDescription", "Lin/swiggy/android/tejas/im/feature/model/cartdata/FooterInfo;", "getFooterInfo", "Ljava/lang/Boolean;", "getRxShipment", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class MetaDetails {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String description;
    private final FooterInfo footerInfo;
    private final Boolean rxShipment;
    private final String title;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/MetaDetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/MetaDetails;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return MetaDetails$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ MetaDetails(int i2, String str, String str2, FooterInfo footerInfo, Boolean bool, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.title = null;
        } else {
            this.title = str;
        }
        if ((i2 & 2) == 0) {
            this.description = null;
        } else {
            this.description = str2;
        }
        if ((i2 & 4) == 0) {
            this.footerInfo = null;
        } else {
            this.footerInfo = footerInfo;
        }
        if ((i2 & 8) == 0) {
            this.rxShipment = null;
        } else {
            this.rxShipment = bool;
        }
    }

    public static /* synthetic */ MetaDetails copy$default(MetaDetails metaDetails, String str, String str2, FooterInfo footerInfo, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = metaDetails.title;
        }
        if ((i2 & 2) != 0) {
            str2 = metaDetails.description;
        }
        if ((i2 & 4) != 0) {
            footerInfo = metaDetails.footerInfo;
        }
        if ((i2 & 8) != 0) {
            bool = metaDetails.rxShipment;
        }
        return metaDetails.copy(str, str2, footerInfo, bool);
    }

    public static final /* synthetic */ void write$Self$tejas(MetaDetails self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.title != null) {
            output.i(serialDesc, 0, z1.f88597a, self.title);
        }
        if (output.o(serialDesc) || self.description != null) {
            output.i(serialDesc, 1, z1.f88597a, self.description);
        }
        if (output.o(serialDesc) || self.footerInfo != null) {
            output.i(serialDesc, 2, FooterInfo$$serializer.INSTANCE, self.footerInfo);
        }
        if (!output.o(serialDesc) && self.rxShipment == null) {
            return;
        }
        output.i(serialDesc, 3, h.f88527a, self.rxShipment);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FooterInfo getFooterInfo() {
        return this.footerInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getRxShipment() {
        return this.rxShipment;
    }

    @NotNull
    public final MetaDetails copy(String title, String description, FooterInfo footerInfo, Boolean rxShipment) {
        return new MetaDetails(title, description, footerInfo, rxShipment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetaDetails)) {
            return false;
        }
        MetaDetails metaDetails = (MetaDetails) other;
        return Intrinsics.e(this.title, metaDetails.title) && Intrinsics.e(this.description, metaDetails.description) && Intrinsics.e(this.footerInfo, metaDetails.footerInfo) && Intrinsics.e(this.rxShipment, metaDetails.rxShipment);
    }

    public final String getDescription() {
        return this.description;
    }

    public final FooterInfo getFooterInfo() {
        return this.footerInfo;
    }

    public final Boolean getRxShipment() {
        return this.rxShipment;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.description;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        FooterInfo footerInfo = this.footerInfo;
        int iHashCode3 = (iHashCode2 + (footerInfo == null ? 0 : footerInfo.hashCode())) * 31;
        Boolean bool = this.rxShipment;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.description;
        FooterInfo footerInfo = this.footerInfo;
        Boolean bool = this.rxShipment;
        StringBuilder sbW = w.w("MetaDetails(title=", str, ", description=", str2, ", footerInfo=");
        sbW.append(footerInfo);
        sbW.append(", rxShipment=");
        sbW.append(bool);
        sbW.append(")");
        return sbW.toString();
    }

    public MetaDetails() {
        this((String) null, (String) null, (FooterInfo) null, (Boolean) null, 15, (DefaultConstructorMarker) null);
    }

    public MetaDetails(String str, String str2, FooterInfo footerInfo, Boolean bool) {
        this.title = str;
        this.description = str2;
        this.footerInfo = footerInfo;
        this.rxShipment = bool;
    }

    public /* synthetic */ MetaDetails(String str, String str2, FooterInfo footerInfo, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : footerInfo, (i2 & 8) != 0 ? null : bool);
    }
}
