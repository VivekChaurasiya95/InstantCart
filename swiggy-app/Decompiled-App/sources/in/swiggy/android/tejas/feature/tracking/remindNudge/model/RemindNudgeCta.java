package in.swiggy.android.tejas.feature.tracking.remindNudge.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.j;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo$$serializer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \u00122\u00020\u0001:\u0002\u0005\u000fR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u0012\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006R\"\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0011\u0010\b\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/feature/tracking/remindNudge/model/RemindNudgeCta;", "Landroid/os/Parcelable;", "", "link", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getLink$annotations", "()V", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "c", "getText$annotations", "Lin/swiggy/android/tejas/commons/feature/listing/cta/model/CtaMetaInfo;", "meta", "Lin/swiggy/android/tejas/commons/feature/listing/cta/model/CtaMetaInfo;", "b", "()Lin/swiggy/android/tejas/commons/feature/listing/cta/model/CtaMetaInfo;", "getMeta$annotations", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class RemindNudgeCta implements Parcelable {
    private final String link;
    private final CtaMetaInfo meta;
    private final String text;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    public static final Parcelable.Creator<RemindNudgeCta> CREATOR = new c();

    public static final /* synthetic */ class a implements f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.feature.tracking.remindNudge.model.RemindNudgeCta", aVar, 3);
            l1Var.k("link", false);
            l1Var.k(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, false);
            l1Var.k("metaInfo", true);
            descriptor = l1Var;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            z1 z1Var = z1.f88597a;
            return new KSerializer[]{j.x(z1Var), j.x(z1Var), j.x(CtaMetaInfo$$serializer.INSTANCE)};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            boolean z = true;
            int i2 = 0;
            String str = null;
            String str2 = null;
            CtaMetaInfo ctaMetaInfo = null;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                if (iO == -1) {
                    z = false;
                } else if (iO == 0) {
                    str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                    i2 |= 1;
                } else if (iO == 1) {
                    str2 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str2);
                    i2 |= 2;
                } else {
                    if (iO != 2) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    ctaMetaInfo = (CtaMetaInfo) aVarB.n(serialDescriptor, 2, CtaMetaInfo$$serializer.INSTANCE, ctaMetaInfo);
                    i2 |= 4;
                }
            }
            aVarB.c(serialDescriptor);
            return new RemindNudgeCta(i2, str, str2, ctaMetaInfo);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            RemindNudgeCta remindNudgeCta = (RemindNudgeCta) obj;
            remindNudgeCta.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            RemindNudgeCta.e(remindNudgeCta, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public static final class c implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new RemindNudgeCta(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : CtaMetaInfo.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new RemindNudgeCta[i2];
        }
    }

    public /* synthetic */ RemindNudgeCta(int i2, String str, String str2, CtaMetaInfo ctaMetaInfo) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, a.INSTANCE.getDescriptor());
            throw null;
        }
        this.link = str;
        this.text = str2;
        if ((i2 & 4) == 0) {
            this.meta = null;
        } else {
            this.meta = ctaMetaInfo;
        }
    }

    public static final /* synthetic */ void e(RemindNudgeCta remindNudgeCta, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        z1 z1Var = z1.f88597a;
        bVar.i(serialDescriptor, 0, z1Var, remindNudgeCta.link);
        bVar.i(serialDescriptor, 1, z1Var, remindNudgeCta.text);
        if (!bVar.o(serialDescriptor) && remindNudgeCta.meta == null) {
            return;
        }
        bVar.i(serialDescriptor, 2, CtaMetaInfo$$serializer.INSTANCE, remindNudgeCta.meta);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CtaMetaInfo getMeta() {
        return this.meta;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemindNudgeCta)) {
            return false;
        }
        RemindNudgeCta remindNudgeCta = (RemindNudgeCta) obj;
        return Intrinsics.e(this.link, remindNudgeCta.link) && Intrinsics.e(this.text, remindNudgeCta.text) && Intrinsics.e(this.meta, remindNudgeCta.meta);
    }

    public final int hashCode() {
        String str = this.link;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        CtaMetaInfo ctaMetaInfo = this.meta;
        return iHashCode2 + (ctaMetaInfo != null ? ctaMetaInfo.hashCode() : 0);
    }

    public final String toString() {
        String str = this.link;
        String str2 = this.text;
        CtaMetaInfo ctaMetaInfo = this.meta;
        StringBuilder sbW = w.w("RemindNudgeCta(link=", str, ", text=", str2, ", meta=");
        sbW.append(ctaMetaInfo);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.link);
        parcel.writeString(this.text);
        CtaMetaInfo ctaMetaInfo = this.meta;
        if (ctaMetaInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            ctaMetaInfo.writeToParcel(parcel, i2);
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.tracking.remindNudge.model.RemindNudgeCta$b, reason: from kotlin metadata */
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

    public RemindNudgeCta(String str, String str2, CtaMetaInfo ctaMetaInfo) {
        this.link = str;
        this.text = str2;
        this.meta = ctaMetaInfo;
    }
}
