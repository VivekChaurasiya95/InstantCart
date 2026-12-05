package app.rive;

import androidx.compose.runtime.c0;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a#\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\"\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lapp/rive/RiveFile;", "file", "", "artboardName", "Lapp/rive/Artboard;", "rememberArtboard", "(Lapp/rive/RiveFile;Ljava/lang/String;Landroidx/compose/runtime/m;II)Lapp/rive/Artboard;", "ARTBOARD_TAG", "Ljava/lang/String;", "kotlin_release"}, k = 2, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ArtboardKt {

    @NotNull
    private static final String ARTBOARD_TAG = "Rive/Artboard";

    @NotNull
    public static final Artboard rememberArtboard(@NotNull RiveFile riveFile, String str, m mVar, int i2, int i3) {
        riveFile.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.j0(976856554);
        if ((i3 & 2) != 0) {
            str = null;
        }
        i0Var.j0(-829640483);
        boolean z = true;
        boolean z2 = (((i2 & 14) ^ 6) > 4 && i0Var.g(riveFile)) || (i2 & 6) == 4;
        if ((((i2 & 112) ^ 48) <= 32 || !i0Var.g(str)) && (i2 & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objU = i0Var.U();
        if (z3 || objU == l.f6605a) {
            objU = Artboard.INSTANCE.fromFile(riveFile, str);
            i0Var.t0(objU);
        }
        final Artboard artboard = (Artboard) objU;
        i0Var.s(false);
        j.e(artboard, new Function1<d0, c0>() { // from class: app.rive.ArtboardKt.rememberArtboard.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final c0 invoke(@NotNull d0 d0Var) {
                d0Var.getClass();
                final Artboard artboard2 = artboard;
                return new c0() { // from class: app.rive.ArtboardKt$rememberArtboard$1$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.c0
                    public void dispose() {
                        artboard2.close();
                    }
                };
            }
        }, i0Var);
        i0Var.s(false);
        return artboard;
    }
}
