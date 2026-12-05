package androidx.compose.runtime;

import com.google.firebase.crashlytics.internal.persistence.CrashlyticsReportPersistence;
import com.newrelic.agent.android.AndroidAgentImpl;
import com.newrelic.agent.android.api.common.TransactionData;
import java.io.File;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j0 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6595a;

    public /* synthetic */ j0(int i2) {
        this.f6595a = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f6595a) {
            case 0:
                return Intrinsics.f(((q0) obj).b, ((q0) obj2).b);
            case 1:
                androidx.compose.ui.node.f0 f0Var = (androidx.compose.ui.node.f0) obj;
                androidx.compose.ui.node.f0 f0Var2 = (androidx.compose.ui.node.f0) obj2;
                float f2 = f0Var.H.p.F;
                float f3 = f0Var2.H.p.F;
                return f2 == f3 ? Intrinsics.f(f0Var.w(), f0Var2.w()) : Float.compare(f2, f3);
            case 2:
                IntRange intRange = (IntRange) obj;
                IntRange intRange2 = (IntRange) obj2;
                return (intRange.b - intRange.f87487a) - (intRange2.b - intRange2.f87487a);
            case 3:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i2 = 0; i2 < bArr.length; i2++) {
                    byte b = bArr[i2];
                    byte b2 = bArr2[i2];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            case 4:
                return CrashlyticsReportPersistence.lambda$static$0((File) obj, (File) obj2);
            case 5:
                return CrashlyticsReportPersistence.oldestEventFileFirst((File) obj, (File) obj2);
            default:
                return AndroidAgentImpl.lambda$static$0((TransactionData) obj, (TransactionData) obj2);
        }
    }
}
