package androidx.compose.runtime.tooling;

import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.f0;
import kotlin.collections.g0;
import kotlin.collections.u0;
import kotlin.collections.x;
import kotlin.collections.z;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/tooling/DiagnosticComposeException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DiagnosticComposeException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f6802a;

    public DiagnosticComposeException(a aVar) {
        this.f6802a = aVar;
        if (aVar.b) {
            return;
        }
        int[] iArr = {MlKitException.CODE_SCANNER_CANCELLED, MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED, MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR, MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD, 125, -127, 126665345, 200};
        List list = aVar.f6803a;
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            b bVar = (b) list.get(i2);
            if (!x.s(bVar.f6804a, iArr)) {
                if (bVar.f6804a == 100) {
                    int i4 = i2 + 2;
                    if (i4 < size && ((b) list.get(i4)).f6804a == 1000) {
                        break;
                    } else {
                        f0.D(arrayList);
                    }
                } else {
                    arrayList.add(bVar);
                }
            }
            i2 = i3;
        }
        int size2 = arrayList.size();
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[size2];
        for (int i5 = 0; i5 < size2; i5++) {
            stackTraceElementArr[i5] = new StackTraceElement("$$compose", "m$" + ((b) arrayList.get(i5)).f6804a, "SourceFile", 1);
        }
        setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        a aVar = this.f6802a;
        if (!aVar.b) {
            return "Composition stack when thrown:";
        }
        StringBuilder sb = new StringBuilder("Composition stack when thrown:\n");
        ListBuilder listBuilderB = z.b();
        u0 u0VarG = g0.G(aVar.f6803a);
        int size = u0VarG.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((b) u0VarG.get(i2)).getClass();
        }
        u0 u0VarG2 = g0.G(z.a(listBuilderB));
        int size2 = u0VarG2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            String str = (String) u0VarG2.get(i3);
            sb.append("\tat ");
            sb.append(str);
            sb.append('\n');
        }
        return sb.toString();
    }
}
