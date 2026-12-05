package androidx.compose.ui.focus;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/focus/z;", "it", "", "invoke", "(Landroidx/compose/ui/focus/z;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class FocusOwnerImpl$focusSearch$1 extends Lambda implements Function1<z, Boolean> {
    public final /* synthetic */ z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f6938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f6939d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusOwnerImpl$focusSearch$1(z zVar, m mVar, Function1 function1) {
        super(1);
        this.b = zVar;
        this.f6938c = mVar;
        this.f6939d = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zBooleanValue;
        z zVar = (z) obj;
        if (Intrinsics.e(zVar, this.b)) {
            zBooleanValue = false;
        } else {
            if (Intrinsics.e(zVar, this.f6938c.f6964c)) {
                defpackage.e.f("Focus search landed at the root.");
                return null;
            }
            zBooleanValue = ((Boolean) this.f6939d.invoke(zVar)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }
}
