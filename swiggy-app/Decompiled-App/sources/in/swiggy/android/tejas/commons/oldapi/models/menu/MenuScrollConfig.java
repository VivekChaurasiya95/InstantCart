package in.swiggy.android.tejas.commons.oldapi.models.menu;

import com.appsflyer.internal.k;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0002\u0005\u000eR(\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR*\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\f\u0010\r\u0012\u0004\b\u0012\u0010\n\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/menu/MenuScrollConfig;", "Ljava/io/Serializable;", "", "disableScroll", "Z", "a", "()Z", "setDisableScroll", "(Z)V", "getDisableScroll$annotations", "()V", "", "scrollIdentifier", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setScrollIdentifier", "(Ljava/lang/String;)V", "getScrollIdentifier$annotations", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class MenuScrollConfig implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);
    private boolean disableScroll;
    private String scrollIdentifier;

    public /* synthetic */ MenuScrollConfig(int i2, String str, boolean z) {
        this.disableScroll = (i2 & 1) == 0 ? false : z;
        if ((i2 & 2) == 0) {
            this.scrollIdentifier = null;
        } else {
            this.scrollIdentifier = str;
        }
    }

    public static final /* synthetic */ void c(MenuScrollConfig menuScrollConfig, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        if (bVar.o(serialDescriptor) || menuScrollConfig.disableScroll) {
            bVar.y(serialDescriptor, 0, menuScrollConfig.disableScroll);
        }
        if (!bVar.o(serialDescriptor) && menuScrollConfig.scrollIdentifier == null) {
            return;
        }
        bVar.i(serialDescriptor, 1, z1.f88597a, menuScrollConfig.scrollIdentifier);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getDisableScroll() {
        return this.disableScroll;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getScrollIdentifier() {
        return this.scrollIdentifier;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MenuScrollConfig)) {
            return false;
        }
        MenuScrollConfig menuScrollConfig = (MenuScrollConfig) obj;
        return this.disableScroll == menuScrollConfig.disableScroll && Intrinsics.e(this.scrollIdentifier, menuScrollConfig.scrollIdentifier);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.disableScroll) * 31;
        String str = this.scrollIdentifier;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return k.h("MenuScrollConfig(disableScroll=", ", scrollIdentifier=", this.scrollIdentifier, this.disableScroll, ")");
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig$b, reason: from kotlin metadata */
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

    public MenuScrollConfig(boolean z, String str) {
        this.disableScroll = z;
        this.scrollIdentifier = str;
    }

    public MenuScrollConfig() {
        this(false, null);
    }
}
