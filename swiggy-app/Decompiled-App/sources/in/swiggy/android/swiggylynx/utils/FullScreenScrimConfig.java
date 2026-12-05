package in.swiggy.android.swiggylynx.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/utils/FullScreenScrimConfig;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class FullScreenScrimConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66044a;
    public final String b;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lin/swiggy/android/swiggylynx/utils/FullScreenScrimConfig$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/utils/FullScreenScrimConfig;", "serializer", "()Lkotlinx/serialization/KSerializer;", "", "FULL_SCREEN_SCRIM_CONFIG_KEY", "Ljava/lang/String;", "FULL_SCREEN_SCRIM_CONFIG_DEFAULT", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return FullScreenScrimConfig$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FullScreenScrimConfig(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, FullScreenScrimConfig$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f66044a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FullScreenScrimConfig)) {
            return false;
        }
        FullScreenScrimConfig fullScreenScrimConfig = (FullScreenScrimConfig) obj;
        return Intrinsics.e(this.f66044a, fullScreenScrimConfig.f66044a) && Intrinsics.e(this.b, fullScreenScrimConfig.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f66044a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("FullScreenScrimConfig(lightScrim=", this.f66044a, ", darkScrim=", this.b, ")");
    }
}
