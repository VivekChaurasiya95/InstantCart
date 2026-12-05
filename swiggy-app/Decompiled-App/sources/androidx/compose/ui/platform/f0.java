package androidx.compose.ui.platform;

import android.content.Context;
import android.view.PointerIcon;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f0 f8037a = new f0();

    public static PointerIcon b(Context context, androidx.compose.ui.input.pointer.n nVar) {
        return nVar instanceof androidx.compose.ui.input.pointer.a ? PointerIcon.getSystemIcon(context, ((androidx.compose.ui.input.pointer.a) nVar).b) : PointerIcon.getSystemIcon(context, 1000);
    }

    public final void a(@NotNull View view, androidx.compose.ui.input.pointer.n nVar) {
        PointerIcon pointerIconB = b(view.getContext(), nVar);
        if (Intrinsics.e(view.getPointerIcon(), pointerIconB)) {
            return;
        }
        view.setPointerIcon(pointerIconB);
    }
}
