package kotlin.reflect;

import androidx.work.impl.model.p;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.a0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/reflect/KTypeProjection;", "", "c", "kotlin/reflect/m", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class KTypeProjection {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final m f87500c = new m(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final KTypeProjection f87501d = new KTypeProjection(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KVariance f87502a;
    public final l b;

    public KTypeProjection(KVariance kVariance, a0 a0Var) {
        String str;
        this.f87502a = kVariance;
        this.b = a0Var;
        if ((kVariance == null) == (a0Var == null)) {
            return;
        }
        if (kVariance == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + kVariance + " requires type to be specified.";
        }
        kotlinx.io.a.q(str);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KTypeProjection)) {
            return false;
        }
        KTypeProjection kTypeProjection = (KTypeProjection) obj;
        return this.f87502a == kTypeProjection.f87502a && Intrinsics.e(this.b, kTypeProjection.b);
    }

    public final int hashCode() {
        KVariance kVariance = this.f87502a;
        int iHashCode = (kVariance == null ? 0 : kVariance.hashCode()) * 31;
        l lVar = this.b;
        return iHashCode + (lVar != null ? lVar.hashCode() : 0);
    }

    public final String toString() {
        KVariance kVariance = this.f87502a;
        int i2 = kVariance == null ? -1 : n.f87503a[kVariance.ordinal()];
        if (i2 == -1) {
            return ComposeSessionReplayConstants.Masking.MASK_CHARACTER;
        }
        l lVar = this.b;
        if (i2 == 1) {
            return String.valueOf(lVar);
        }
        if (i2 == 2) {
            return "in " + lVar;
        }
        if (i2 != 3) {
            p.j();
            return null;
        }
        return "out " + lVar;
    }
}
