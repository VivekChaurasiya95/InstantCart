package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import androidx.compose.runtime.q;
import androidx.compose.ui.node.o1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewFactoryHolder extends c {
    public final View B;
    public final androidx.compose.ui.input.nestedscroll.b C;
    public androidx.compose.runtime.saveable.e D;
    public Function1 E;
    public Function1 F;
    public Function1 G;

    public ViewFactoryHolder(Context context, Function1 function1, q qVar, androidx.compose.runtime.saveable.f fVar, int i2, o1 o1Var) {
        View view = (View) function1.invoke(context);
        androidx.compose.ui.input.nestedscroll.b bVar = new androidx.compose.ui.input.nestedscroll.b();
        super(context, qVar, i2, bVar, view, o1Var);
        this.B = view;
        this.C = bVar;
        setClipChildren(false);
        String strValueOf = String.valueOf(i2);
        Object objD = fVar != null ? fVar.d(strValueOf) : null;
        SparseArray<Parcelable> sparseArray = objD instanceof SparseArray ? (SparseArray) objD : null;
        if (sparseArray != null) {
            view.restoreHierarchyState(sparseArray);
        }
        if (fVar != null) {
            setSavableRegistryEntry(fVar.a(strValueOf, new Function0<Object>() { // from class: androidx.compose.ui.viewinterop.ViewFactoryHolder$registerSaveStateProvider$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    SparseArray<Parcelable> sparseArray2 = new SparseArray<>();
                    this.b.B.saveHierarchyState(sparseArray2);
                    return sparseArray2;
                }
            }));
        }
        Function1 function2 = g.f8790a;
        AndroidView_androidKt$NoOpUpdate$1 androidView_androidKt$NoOpUpdate$1 = AndroidView_androidKt$NoOpUpdate$1.b;
        this.E = androidView_androidKt$NoOpUpdate$1;
        this.F = androidView_androidKt$NoOpUpdate$1;
        this.G = androidView_androidKt$NoOpUpdate$1;
    }

    public static final void n(ViewFactoryHolder viewFactoryHolder) {
        viewFactoryHolder.setSavableRegistryEntry(null);
    }

    private final void setSavableRegistryEntry(androidx.compose.runtime.saveable.e eVar) {
        androidx.compose.runtime.saveable.e eVar2 = this.D;
        if (eVar2 != null) {
            ((com.facebook.applinks.c) eVar2).m();
        }
        this.D = eVar;
    }

    @NotNull
    public final androidx.compose.ui.input.nestedscroll.b getDispatcher() {
        return this.C;
    }

    @NotNull
    public final Function1<View, Unit> getReleaseBlock() {
        return this.G;
    }

    @NotNull
    public final Function1<View, Unit> getResetBlock() {
        return this.F;
    }

    public /* bridge */ /* synthetic */ androidx.compose.ui.platform.a getSubCompositionView() {
        return null;
    }

    @NotNull
    public final Function1<View, Unit> getUpdateBlock() {
        return this.E;
    }

    @NotNull
    public View getViewRoot() {
        return this;
    }

    public final void setReleaseBlock(@NotNull Function1<View, Unit> function1) {
        this.G = function1;
        setRelease(new Function0<Unit>() { // from class: androidx.compose.ui.viewinterop.ViewFactoryHolder$releaseBlock$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ViewFactoryHolder viewFactoryHolder = this.b;
                viewFactoryHolder.getReleaseBlock().invoke(viewFactoryHolder.B);
                ViewFactoryHolder.n(viewFactoryHolder);
                return Unit.f87273a;
            }
        });
    }

    public final void setResetBlock(@NotNull Function1<View, Unit> function1) {
        this.F = function1;
        setReset(new Function0<Unit>() { // from class: androidx.compose.ui.viewinterop.ViewFactoryHolder$resetBlock$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ViewFactoryHolder viewFactoryHolder = this.b;
                viewFactoryHolder.getResetBlock().invoke(viewFactoryHolder.B);
                return Unit.f87273a;
            }
        });
    }

    public final void setUpdateBlock(@NotNull Function1<View, Unit> function1) {
        this.E = function1;
        setUpdate(new Function0<Unit>() { // from class: androidx.compose.ui.viewinterop.ViewFactoryHolder$updateBlock$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ViewFactoryHolder viewFactoryHolder = this.b;
                viewFactoryHolder.getUpdateBlock().invoke(viewFactoryHolder.B);
                return Unit.f87273a;
            }
        });
    }
}
