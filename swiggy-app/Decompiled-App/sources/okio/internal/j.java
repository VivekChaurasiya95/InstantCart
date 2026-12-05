package okio.internal;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import okio.k0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class j implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88869a = 1;
    public final /* synthetic */ Ref$ObjectRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k0 f88870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f88871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f88872e;

    public /* synthetic */ j(Ref$ObjectRef ref$ObjectRef, k0 k0Var, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3) {
        this.b = ref$ObjectRef;
        this.f88870c = k0Var;
        this.f88871d = ref$ObjectRef2;
        this.f88872e = ref$ObjectRef3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws IOException {
        int i2 = this.f88869a;
        Ref$ObjectRef ref$ObjectRef = this.f88872e;
        Ref$ObjectRef ref$ObjectRef2 = this.f88871d;
        k0 k0Var = this.f88870c;
        Ref$ObjectRef ref$ObjectRef3 = this.b;
        switch (i2) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                if (iIntValue == 21589) {
                    if (jLongValue < 1) {
                        kotlinx.io.a.B("bad zip: extended timestamp extra too short");
                        return null;
                    }
                    byte b = k0Var.readByte();
                    boolean z = (b & 1) == 1;
                    boolean z2 = (b & 2) == 2;
                    boolean z3 = (b & 4) == 4;
                    long j2 = z ? 5L : 1L;
                    if (z2) {
                        j2 += 4;
                    }
                    if (z3) {
                        j2 += 4;
                    }
                    if (jLongValue < j2) {
                        kotlinx.io.a.B("bad zip: extended timestamp extra too short");
                        return null;
                    }
                    if (z) {
                        ref$ObjectRef3.f87429a = Integer.valueOf(k0Var.Z0());
                    }
                    if (z2) {
                        ref$ObjectRef2.f87429a = Integer.valueOf(k0Var.Z0());
                    }
                    if (z3) {
                        ref$ObjectRef.f87429a = Integer.valueOf(k0Var.Z0());
                    }
                }
                return Unit.f87273a;
            default:
                int iIntValue2 = ((Integer) obj).intValue();
                long jLongValue2 = ((Long) obj2).longValue();
                if (iIntValue2 == 1) {
                    if (ref$ObjectRef3.f87429a != null) {
                        kotlinx.io.a.B("bad zip: NTFS extra attribute tag 0x0001 repeated");
                        return null;
                    }
                    if (jLongValue2 != 24) {
                        kotlinx.io.a.B("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                        return null;
                    }
                    ref$ObjectRef3.f87429a = Long.valueOf(k0Var.c0());
                    ref$ObjectRef2.f87429a = Long.valueOf(k0Var.c0());
                    ref$ObjectRef.f87429a = Long.valueOf(k0Var.c0());
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ j(k0 k0Var, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3) {
        this.f88870c = k0Var;
        this.b = ref$ObjectRef;
        this.f88871d = ref$ObjectRef2;
        this.f88872e = ref$ObjectRef3;
    }
}
