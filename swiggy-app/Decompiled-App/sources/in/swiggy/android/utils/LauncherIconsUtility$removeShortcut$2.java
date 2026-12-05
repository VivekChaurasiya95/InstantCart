package in.swiggy.android.utils;

import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.utils.LauncherIconsUtility$removeShortcut$2", f = "LauncherIconsUtility.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LauncherIconsUtility$removeShortcut$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f67976a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LauncherIconsUtility$removeShortcut$2(s sVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f67976a = sVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LauncherIconsUtility$removeShortcut$2(this.f67976a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LauncherIconsUtility$removeShortcut$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        ShortcutManager shortcutManagerB = androidx.compose.runtime.f.b(this.f67976a.b.getSystemService(androidx.compose.runtime.f.n()));
        List<ShortcutInfo> pinnedShortcuts = shortcutManagerB != null ? shortcutManagerB.getPinnedShortcuts() : null;
        if (pinnedShortcuts != null) {
            List<ShortcutInfo> list = pinnedShortcuts;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.e(in.swiggy.android.perfkit.perfprofiling.network.a.b(it.next()).getId(), "instamart_shortcut")) {
                        if (shortcutManagerB == null) {
                            break;
                        }
                        shortcutManagerB.disableShortcuts(kotlin.collections.z.c("instamart_shortcut"));
                        break;
                    }
                }
            }
        }
        return Unit.f87273a;
    }
}
