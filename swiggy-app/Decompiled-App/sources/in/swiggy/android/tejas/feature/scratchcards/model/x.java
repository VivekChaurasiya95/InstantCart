package in.swiggy.android.tejas.feature.scratchcards.model;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class x {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;

    @NotNull
    public static final w Companion = new w(0);

    @NotNull
    private final f callout;

    @NotNull
    private final List<String> claimDetails;

    @NotNull
    private final i cta;

    @NotNull
    private final List<r> faqs;

    @NotNull
    private final List<String> tnc;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.systemcheck.tools.c(20)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.systemcheck.tools.c(21)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.systemcheck.tools.c(22)), null};
    }

    public /* synthetic */ x(int i2, f fVar, List list, List list2, List list3, i iVar) {
        if (31 != (i2 & 31)) {
            a2.b(i2, 31, v.INSTANCE.getDescriptor());
            throw null;
        }
        this.callout = fVar;
        this.tnc = list;
        this.claimDetails = list2;
        this.faqs = list3;
        this.cta = iVar;
    }

    public static final /* synthetic */ void b(x xVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        bVar.C(serialDescriptor, 0, d.INSTANCE, xVar.callout);
        bVar.C(serialDescriptor, 1, lazyArr[1].getF87262a(), xVar.tnc);
        bVar.C(serialDescriptor, 2, lazyArr[2].getF87262a(), xVar.claimDetails);
        bVar.C(serialDescriptor, 3, lazyArr[3].getF87262a(), xVar.faqs);
        bVar.C(serialDescriptor, 4, g.INSTANCE, xVar.cta);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Intrinsics.e(this.callout, xVar.callout) && Intrinsics.e(this.tnc, xVar.tnc) && Intrinsics.e(this.claimDetails, xVar.claimDetails) && Intrinsics.e(this.faqs, xVar.faqs) && Intrinsics.e(this.cta, xVar.cta);
    }

    public final int hashCode() {
        return this.cta.hashCode() + androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(this.callout.hashCode() * 31, 31, this.tnc), 31, this.claimDetails), 31, this.faqs);
    }

    public final String toString() {
        f fVar = this.callout;
        List<String> list = this.tnc;
        List<String> list2 = this.claimDetails;
        List<r> list3 = this.faqs;
        i iVar = this.cta;
        StringBuilder sb = new StringBuilder("RewardComm(callout=");
        sb.append(fVar);
        sb.append(", tnc=");
        sb.append(list);
        sb.append(", claimDetails=");
        com.google.android.gms.internal.ads.a.y(sb, list2, ", faqs=", list3, ", cta=");
        sb.append(iVar);
        sb.append(")");
        return sb.toString();
    }

    public x(f fVar, List list, List list2, List list3, i iVar) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.callout = fVar;
        this.tnc = list;
        this.claimDetails = list2;
        this.faqs = list3;
        this.cta = iVar;
    }
}
