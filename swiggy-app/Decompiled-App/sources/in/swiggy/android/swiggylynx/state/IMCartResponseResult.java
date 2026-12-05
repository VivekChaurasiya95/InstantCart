package in.swiggy.android.swiggylynx.state;

import defpackage.w;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.json.l;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/state/IMCartResponseResult;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class IMCartResponseResult {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy[] f65908e = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.swiggylynx.plugin.payment.upiplugin.isupiavailable.a(19)), null, null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IMCartResponseStatus f65909a;
    public final l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65911d;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/state/IMCartResponseResult$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/state/IMCartResponseResult;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return IMCartResponseResult$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ IMCartResponseResult(int i2, IMCartResponseStatus iMCartResponseStatus, l lVar, String str, String str2) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, IMCartResponseResult$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65909a = iMCartResponseStatus;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = lVar;
        }
        if ((i2 & 4) == 0) {
            this.f65910c = "";
        } else {
            this.f65910c = str;
        }
        if ((i2 & 8) == 0) {
            this.f65911d = "";
        } else {
            this.f65911d = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMCartResponseResult)) {
            return false;
        }
        IMCartResponseResult iMCartResponseResult = (IMCartResponseResult) obj;
        return this.f65909a == iMCartResponseResult.f65909a && Intrinsics.e(this.b, iMCartResponseResult.b) && Intrinsics.e(this.f65910c, iMCartResponseResult.f65910c) && Intrinsics.e(this.f65911d, iMCartResponseResult.f65911d);
    }

    public final int hashCode() {
        int iHashCode = this.f65909a.hashCode() * 31;
        l lVar = this.b;
        return this.f65911d.hashCode() + w.b((iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31, 31, this.f65910c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IMCartResponseResult(status=");
        sb.append(this.f65909a);
        sb.append(", cartData=");
        sb.append(this.b);
        sb.append(", error=");
        return androidx.camera.camera2.internal.l.w(sb, this.f65910c, ", source=", this.f65911d, ")");
    }

    public IMCartResponseResult(IMCartResponseStatus iMCartResponseStatus, l lVar, String str, String str2, int i2) {
        lVar = (i2 & 2) != 0 ? null : lVar;
        str = (i2 & 4) != 0 ? "" : str;
        iMCartResponseStatus.getClass();
        str.getClass();
        str2.getClass();
        this.f65909a = iMCartResponseStatus;
        this.b = lVar;
        this.f65910c = str;
        this.f65911d = str2;
    }
}
