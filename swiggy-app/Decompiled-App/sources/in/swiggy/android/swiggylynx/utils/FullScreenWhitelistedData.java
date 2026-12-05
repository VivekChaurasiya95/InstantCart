package in.swiggy.android.swiggylynx.utils;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/utils/FullScreenWhitelistedData;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class FullScreenWhitelistedData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final Lazy[] b = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.swiggylynx.plugin.payment.upiplugin.isupiavailable.a(28))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f66045a;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lin/swiggy/android/swiggylynx/utils/FullScreenWhitelistedData$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/utils/FullScreenWhitelistedData;", "serializer", "()Lkotlinx/serialization/KSerializer;", "", "FULL_SCREEN_WEBVIEW_SWIGGY_DOMAINS_KEY", "Ljava/lang/String;", "FULL_SCREEN_WEBVIEW_SWIGGY_DOMAINS_DEFAULT", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return FullScreenWhitelistedData$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FullScreenWhitelistedData(int i2, List list) {
        if (1 == (i2 & 1)) {
            this.f66045a = list;
        } else {
            a2.b(i2, 1, FullScreenWhitelistedData$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FullScreenWhitelistedData) && Intrinsics.e(this.f66045a, ((FullScreenWhitelistedData) obj).f66045a);
    }

    public final int hashCode() {
        return this.f66045a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("FullScreenWhitelistedData(whitelisted=", ")", this.f66045a);
    }
}
