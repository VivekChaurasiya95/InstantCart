package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/ComposePausableCompositionException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ComposePausableCompositionException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.collection.l0 f6213a;
    public final androidx.collection.l0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.collection.a0 f6214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6215d;

    public ComposePausableCompositionException(androidx.collection.l0 l0Var, androidx.collection.l0 l0Var2, androidx.collection.a0 a0Var, int i2, Exception exc) {
        super(exc);
        this.f6213a = l0Var;
        this.b = l0Var2;
        this.f6214c = a0Var;
        this.f6215d = i2;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        List listC;
        StringBuilder sb = new StringBuilder("\n            |Failed to execute op number ");
        sb.append(this.f6215d);
        sb.append(":\n            |");
        kotlin.sequences.m mVarA = kotlin.sequences.o.a(new ComposePausableCompositionException$operationsSequence$1(this, null));
        if (mVarA.hasNext()) {
            Object next = mVarA.next();
            if (mVarA.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (mVarA.hasNext()) {
                    arrayList.add(mVarA.next());
                }
                listC = arrayList;
            } else {
                listC = kotlin.collections.z.c(next);
            }
        } else {
            listC = EmptyList.f87280a;
        }
        sb.append(CollectionsKt.b0(CollectionsKt.x0(50, listC), "\n", null, null, null, 62));
        sb.append("\n            ");
        return kotlin.text.r.d(sb.toString());
    }
}
