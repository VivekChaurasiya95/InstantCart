package in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI.request;

import com.swiggy.lynx.model.request.f;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.json.z;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/juspayInAppUPI/request/JuspayOnboardingAndPayRequestPayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class JuspayOnboardingAndPayRequestPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65478a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f65481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f65482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f65483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f65484h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final z f65485i;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/juspayInAppUPI/request/JuspayOnboardingAndPayRequestPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/payment/juspayInAppUPI/request/JuspayOnboardingAndPayRequestPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return JuspayOnboardingAndPayRequestPayload$$serializer.INSTANCE;
        }
    }

    public JuspayOnboardingAndPayRequestPayload(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, z zVar) {
        if (19 != (i2 & 19)) {
            a2.b(i2, 19, JuspayOnboardingAndPayRequestPayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65478a = str;
        this.b = str2;
        if ((i2 & 4) == 0) {
            this.f65479c = null;
        } else {
            this.f65479c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f65480d = null;
        } else {
            this.f65480d = str4;
        }
        this.f65481e = str5;
        if ((i2 & 32) == 0) {
            this.f65482f = null;
        } else {
            this.f65482f = str6;
        }
        if ((i2 & 64) == 0) {
            this.f65483g = null;
        } else {
            this.f65483g = str7;
        }
        if ((i2 & 128) == 0) {
            this.f65484h = null;
        } else {
            this.f65484h = str8;
        }
        if ((i2 & 256) == 0) {
            this.f65485i = null;
        } else {
            this.f65485i = zVar;
        }
    }
}
