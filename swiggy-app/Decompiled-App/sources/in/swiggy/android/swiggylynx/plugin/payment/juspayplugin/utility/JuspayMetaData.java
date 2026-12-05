package in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility;

import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/juspayplugin/utility/JuspayMetaData;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class JuspayMetaData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65511a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f65514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f65515f;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/juspayplugin/utility/JuspayMetaData$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/payment/juspayplugin/utility/JuspayMetaData;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return JuspayMetaData$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ JuspayMetaData(int i2, String str, String str2, String str3, String str4, String str5, String str6) {
        if ((i2 & 1) == 0) {
            this.f65511a = null;
        } else {
            this.f65511a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f65512c = null;
        } else {
            this.f65512c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f65513d = null;
        } else {
            this.f65513d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f65514e = null;
        } else {
            this.f65514e = str5;
        }
        if ((i2 & 32) == 0) {
            this.f65515f = null;
        } else {
            this.f65515f = str6;
        }
    }
}
