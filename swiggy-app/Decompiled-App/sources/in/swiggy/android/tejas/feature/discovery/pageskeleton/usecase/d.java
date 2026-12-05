package in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase;

import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 \u00122\u00020\u0001:\u0002\u0005\nR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R \u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u0012\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006R \u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u0012\u0004\b\u000e\u0010\b\u001a\u0004\b\r\u0010\u0006R \u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u0012\u0004\b\u0011\u0010\b\u001a\u0004\b\u0010\u0010\u0006¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/feature/discovery/pageskeleton/usecase/d;", "", "", "dineoutEarlyFetchEnable", "Z", "a", "()Z", "getDineoutEarlyFetchEnable$annotations", "()V", "dineoutShellEarlyFetchEnable", "b", "getDineoutShellEarlyFetchEnable$annotations", "giftingEarlyFetchEnable", "c", "getGiftingEarlyFetchEnable$annotations", "toingEarlyFetchEnable", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getToingEarlyFetchEnable$annotations", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class d {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @SerializedName("dineoutEarlyFetchEnable")
    private final boolean dineoutEarlyFetchEnable;

    @SerializedName("dineoutShellEarlyFetchEnable")
    private final boolean dineoutShellEarlyFetchEnable;

    @SerializedName("giftingEarlyFetchEnable")
    private final boolean giftingEarlyFetchEnable;

    @SerializedName("toingEarlyFetchEnable")
    private final boolean toingEarlyFetchEnable;

    public /* synthetic */ d(int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        if ((i2 & 1) == 0) {
            this.dineoutEarlyFetchEnable = false;
        } else {
            this.dineoutEarlyFetchEnable = z;
        }
        if ((i2 & 2) == 0) {
            this.dineoutShellEarlyFetchEnable = false;
        } else {
            this.dineoutShellEarlyFetchEnable = z2;
        }
        if ((i2 & 4) == 0) {
            this.giftingEarlyFetchEnable = false;
        } else {
            this.giftingEarlyFetchEnable = z3;
        }
        if ((i2 & 8) == 0) {
            this.toingEarlyFetchEnable = false;
        } else {
            this.toingEarlyFetchEnable = z4;
        }
    }

    public static final /* synthetic */ void e(d dVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        if (bVar.o(serialDescriptor) || dVar.dineoutEarlyFetchEnable) {
            bVar.y(serialDescriptor, 0, dVar.dineoutEarlyFetchEnable);
        }
        if (bVar.o(serialDescriptor) || dVar.dineoutShellEarlyFetchEnable) {
            bVar.y(serialDescriptor, 1, dVar.dineoutShellEarlyFetchEnable);
        }
        if (bVar.o(serialDescriptor) || dVar.giftingEarlyFetchEnable) {
            bVar.y(serialDescriptor, 2, dVar.giftingEarlyFetchEnable);
        }
        if (bVar.o(serialDescriptor) || dVar.toingEarlyFetchEnable) {
            bVar.y(serialDescriptor, 3, dVar.toingEarlyFetchEnable);
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getDineoutEarlyFetchEnable() {
        return this.dineoutEarlyFetchEnable;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getDineoutShellEarlyFetchEnable() {
        return this.dineoutShellEarlyFetchEnable;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getGiftingEarlyFetchEnable() {
        return this.giftingEarlyFetchEnable;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getToingEarlyFetchEnable() {
        return this.toingEarlyFetchEnable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.dineoutEarlyFetchEnable == dVar.dineoutEarlyFetchEnable && this.dineoutShellEarlyFetchEnable == dVar.dineoutShellEarlyFetchEnable && this.giftingEarlyFetchEnable == dVar.giftingEarlyFetchEnable && this.toingEarlyFetchEnable == dVar.toingEarlyFetchEnable;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.toingEarlyFetchEnable) + w.c(w.c(Boolean.hashCode(this.dineoutEarlyFetchEnable) * 31, 31, this.dineoutShellEarlyFetchEnable), 31, this.giftingEarlyFetchEnable);
    }

    public final String toString() {
        boolean z = this.dineoutEarlyFetchEnable;
        boolean z2 = this.dineoutShellEarlyFetchEnable;
        return k.k(x0.q("EarlyFetchConfig(dineoutEarlyFetchEnable=", ", dineoutShellEarlyFetchEnable=", ", giftingEarlyFetchEnable=", z, z2), this.giftingEarlyFetchEnable, ", toingEarlyFetchEnable=", this.toingEarlyFetchEnable, ")");
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d$b, reason: from kotlin metadata */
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

    public d(int i2) {
        this.dineoutEarlyFetchEnable = false;
        this.dineoutShellEarlyFetchEnable = false;
        this.giftingEarlyFetchEnable = false;
        this.toingEarlyFetchEnable = false;
    }

    public d() {
        this(0);
    }
}
