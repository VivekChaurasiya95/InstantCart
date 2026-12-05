package in.swiggy.android.tejas.feature.order.legacy.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087\b\u0018\u0000 \u000e2\u00020\u0001:\u0002\r\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000b¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/feature/order/legacy/model/g;", "", "", "strikeOffEnabled", "Z", "b", "()Z", "", "textColor", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "intermediateTextColor", "a", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class g {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @SerializedName("intermediateTextColor")
    @NotNull
    private final String intermediateTextColor;

    @SerializedName("strike_off_enabled")
    private final boolean strikeOffEnabled;

    @SerializedName("textColor")
    @NotNull
    private final String textColor;

    public /* synthetic */ g(int i2, String str, String str2, boolean z) {
        this.strikeOffEnabled = (i2 & 1) == 0 ? false : z;
        if ((i2 & 2) == 0) {
            this.textColor = "";
        } else {
            this.textColor = str;
        }
        if ((i2 & 4) == 0) {
            this.intermediateTextColor = "";
        } else {
            this.intermediateTextColor = str2;
        }
    }

    public static final /* synthetic */ void d(g gVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        if (bVar.o(serialDescriptor) || gVar.strikeOffEnabled) {
            bVar.y(serialDescriptor, 0, gVar.strikeOffEnabled);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(gVar.textColor, "")) {
            bVar.z(serialDescriptor, 1, gVar.textColor);
        }
        if (!bVar.o(serialDescriptor) && Intrinsics.e(gVar.intermediateTextColor, "")) {
            return;
        }
        bVar.z(serialDescriptor, 2, gVar.intermediateTextColor);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getIntermediateTextColor() {
        return this.intermediateTextColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getStrikeOffEnabled() {
        return this.strikeOffEnabled;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.strikeOffEnabled == gVar.strikeOffEnabled && Intrinsics.e(this.textColor, gVar.textColor) && Intrinsics.e(this.intermediateTextColor, gVar.intermediateTextColor);
    }

    public final int hashCode() {
        return this.intermediateTextColor.hashCode() + w.b(Boolean.hashCode(this.strikeOffEnabled) * 31, 31, this.textColor);
    }

    public final String toString() {
        boolean z = this.strikeOffEnabled;
        String str = this.textColor;
        return l.v(com.google.android.gms.internal.mlkit_genai_prompt.a.h("OrderItemMeta(strikeOffEnabled=", ", textColor=", str, z, ", intermediateTextColor="), this.intermediateTextColor, ")");
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.order.legacy.model.g$b, reason: from kotlin metadata */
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

    public g() {
        this.strikeOffEnabled = false;
        this.textColor = "";
        this.intermediateTextColor = "";
    }
}
