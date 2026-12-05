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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\"\u0014\u0010\b\u001a\u00020\u00078\u0000X\u0080T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lapp/rive/RiveFile;", "file", "Lapp/rive/ViewModelInstanceSource;", "source", "Lapp/rive/ViewModelInstance;", "rememberViewModelInstance", "(Lapp/rive/RiveFile;Lapp/rive/ViewModelInstanceSource;Landroidx/compose/runtime/m;II)Lapp/rive/ViewModelInstance;", "", "VM_INSTANCE_TAG", "Ljava/lang/String;", "kotlin_release"}, k = 2, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ViewModelInstanceKt {

    @NotNull
    public static final String VM_INSTANCE_TAG = "Rive/VMI";

    @NotNull
    public static final ViewModelInstance rememberViewModelInstance(@NotNull RiveFile riveFile, ViewModelInstanceSource viewModelInstanceSource, m mVar, int i2, int i3) {
        riveFile.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.j0(-2097877121);
        if ((i3 & 2) != 0) {
            viewModelInstanceSource = null;
        }
        i0Var.j0(-1220332537);
        if (viewModelInstanceSource == null) {
            viewModelInstanceSource = ViewModelSource.DefaultForArtboard.m89defaultInstanceimpl(ViewModelSource.DefaultForArtboard.m88constructorimpl(ArtboardKt.rememberArtboard(riveFile, null, i0Var, i2 & 14, 2)));
        }
        i0Var.s(false);
        i0Var.j0(-1220329110);
        boolean zG = ((((i2 & 14) ^ 6) > 4 && i0Var.g(riveFile)) || (i2 & 6) == 4) | i0Var.g(viewModelInstanceSource);
        Object objU = i0Var.U();
        if (zG || objU == l.f6605a) {
            objU = ViewModelInstance.INSTANCE.fromFile(riveFile, viewModelInstanceSource);
            i0Var.t0(objU);
        }
        final ViewModelInstance viewModelInstance = (ViewModelInstance) objU;
        i0Var.s(false);
        j.e(viewModelInstance, new Function1<d0, c0>() { // from class: app.rive.ViewModelInstanceKt.rememberViewModelInstance.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final c0 invoke(@NotNull d0 d0Var) {
                d0Var.getClass();
                final ViewModelInstance viewModelInstance2 = viewModelInstance;
                return new c0() { // from class: app.rive.ViewModelInstanceKt$rememberViewModelInstance$1$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.c0
                    public void dispose() {
                        viewModelInstance2.close();
                    }
                };
            }
        }, i0Var);
        i0Var.s(false);
        return viewModelInstance;
    }
}
