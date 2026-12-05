package androidx.camera.lifecycle;

import android.content.Context;
import androidx.camera.core.s;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\n \u0001*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/camera/core/s;", "kotlin.jvm.PlatformType", "cameraX", "Landroidx/camera/lifecycle/h;", "invoke", "(Landroidx/camera/core/s;)Landroidx/camera/lifecycle/h;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ProcessCameraProvider$Companion$getInstance$1 extends Lambda implements Function1<s, h> {
    public final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessCameraProvider$Companion$getInstance$1(Context context) {
        super(1);
        this.b = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        s sVar = (s) obj;
        h hVar = h.f1969g;
        sVar.getClass();
        hVar.f1972d = sVar;
        Context contextO = in.swiggy.android.notificationkit.processors.b.o(this.b);
        contextO.getClass();
        hVar.f1973e = contextO;
        return hVar;
    }
}
