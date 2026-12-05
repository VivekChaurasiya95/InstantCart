package in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000232B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ@\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010'\u0012\u0004\b)\u0010*\u001a\u0004\b(\u0010\u0019R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010'\u0012\u0004\b,\u0010*\u001a\u0004\b+\u0010\u0019R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010'\u0012\u0004\b.\u0010*\u001a\u0004\b-\u0010\u0019R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010/\u0012\u0004\b1\u0010*\u001a\u0004\b0\u0010\u001d¨\u00064"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/CTAInfo;", "", "", "link", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "type", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/MetaInfo;", "metaInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/MetaInfo;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/MetaInfo;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/CTAInfo;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/MetaInfo;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/MetaInfo;)Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/CTAInfo;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLink", "getLink$annotations", "()V", "getText", "getText$annotations", "getType", "getType$annotations", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/MetaInfo;", "getMetaInfo", "getMetaInfo$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class CTAInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String link;
    private final MetaInfo metaInfo;
    private final String text;
    private final String type;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/CTAInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/CTAInfo;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return CTAInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ CTAInfo(int i2, String str, String str2, String str3, MetaInfo metaInfo, u1 u1Var) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, CTAInfo$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.link = str;
        this.text = str2;
        this.type = str3;
        this.metaInfo = metaInfo;
    }

    public static /* synthetic */ CTAInfo copy$default(CTAInfo cTAInfo, String str, String str2, String str3, MetaInfo metaInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cTAInfo.link;
        }
        if ((i2 & 2) != 0) {
            str2 = cTAInfo.text;
        }
        if ((i2 & 4) != 0) {
            str3 = cTAInfo.type;
        }
        if ((i2 & 8) != 0) {
            metaInfo = cTAInfo.metaInfo;
        }
        return cTAInfo.copy(str, str2, str3, metaInfo);
    }

    public static /* synthetic */ void getLink$annotations() {
    }

    public static /* synthetic */ void getMetaInfo$annotations() {
    }

    public static /* synthetic */ void getText$annotations() {
    }

    public static /* synthetic */ void getType$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(CTAInfo self, b output, SerialDescriptor serialDesc) {
        z1 z1Var = z1.f88597a;
        output.i(serialDesc, 0, z1Var, self.link);
        output.i(serialDesc, 1, z1Var, self.text);
        output.i(serialDesc, 2, z1Var, self.type);
        output.i(serialDesc, 3, MetaInfo$$serializer.INSTANCE, self.metaInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MetaInfo getMetaInfo() {
        return this.metaInfo;
    }

    @NotNull
    public final CTAInfo copy(String link, String text, String type, MetaInfo metaInfo) {
        return new CTAInfo(link, text, type, metaInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CTAInfo)) {
            return false;
        }
        CTAInfo cTAInfo = (CTAInfo) other;
        return Intrinsics.e(this.link, cTAInfo.link) && Intrinsics.e(this.text, cTAInfo.text) && Intrinsics.e(this.type, cTAInfo.type) && Intrinsics.e(this.metaInfo, cTAInfo.metaInfo);
    }

    public final String getLink() {
        return this.link;
    }

    public final MetaInfo getMetaInfo() {
        return this.metaInfo;
    }

    public final String getText() {
        return this.text;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.link;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.type;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        MetaInfo metaInfo = this.metaInfo;
        return iHashCode3 + (metaInfo != null ? metaInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.link;
        String str2 = this.text;
        String str3 = this.type;
        MetaInfo metaInfo = this.metaInfo;
        StringBuilder sbW = w.w("CTAInfo(link=", str, ", text=", str2, ", type=");
        sbW.append(str3);
        sbW.append(", metaInfo=");
        sbW.append(metaInfo);
        sbW.append(")");
        return sbW.toString();
    }

    public CTAInfo(String str, String str2, String str3, MetaInfo metaInfo) {
        this.link = str;
        this.text = str2;
        this.type = str3;
        this.metaInfo = metaInfo;
    }
}
