package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.userinfo;

import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/userinfo/UserInfoResponsePayload;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class UserInfoResponsePayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65876a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f65879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InternationalUserInfo f65880f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SuperData f65881g;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/userinfo/UserInfoResponsePayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/userinfo/UserInfoResponsePayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return UserInfoResponsePayload$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ UserInfoResponsePayload(int i2, String str, String str2, String str3, String str4, boolean z, InternationalUserInfo internationalUserInfo, SuperData superData) {
        if (63 != (i2 & 63)) {
            a2.b(i2, 63, UserInfoResponsePayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65876a = str;
        this.b = str2;
        this.f65877c = str3;
        this.f65878d = str4;
        this.f65879e = z;
        this.f65880f = internationalUserInfo;
        if ((i2 & 64) == 0) {
            this.f65881g = null;
        } else {
            this.f65881g = superData;
        }
    }

    public UserInfoResponsePayload(String str, String str2, String str3, String str4, boolean z, InternationalUserInfo internationalUserInfo, SuperData superData) {
        str.getClass();
        this.f65876a = str;
        this.b = str2;
        this.f65877c = str3;
        this.f65878d = str4;
        this.f65879e = z;
        this.f65880f = internationalUserInfo;
        this.f65881g = superData;
    }
}
