package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.getNextStepDetails;

import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/getNextStepDetails/GetNextStepDetailsResponsePayload;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class GetNextStepDetailsResponsePayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65735a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65737d;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/getNextStepDetails/GetNextStepDetailsResponsePayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/getNextStepDetails/GetNextStepDetailsResponsePayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return GetNextStepDetailsResponsePayload$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ GetNextStepDetailsResponsePayload(int i2, String str, String str2, String str3, String str4) {
        if ((i2 & 1) == 0) {
            this.f65735a = null;
        } else {
            this.f65735a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f65736c = null;
        } else {
            this.f65736c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f65737d = null;
        } else {
            this.f65737d = str4;
        }
    }

    public GetNextStepDetailsResponsePayload(String str, String str2, String str3, String str4, int i2) {
        str = (i2 & 1) != 0 ? null : str;
        str2 = (i2 & 2) != 0 ? null : str2;
        str3 = (i2 & 4) != 0 ? null : str3;
        str4 = (i2 & 8) != 0 ? null : str4;
        this.f65735a = str;
        this.b = str2;
        this.f65736c = str3;
        this.f65737d = str4;
    }
}
