package in.swiggy.android.discovery.shortcuts;

import android.content.Context;
import defpackage.e;
import in.swiggy.android.discovery.shortcuts.data.InstamartShortcutInfo;
import in.swiggy.android.utils.j;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InstamartShortcutInfo f42467a;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Context context, ContinuationImpl continuationImpl) {
        InstamartAppShortcutUseCase$addInstamartShortcut$1 instamartAppShortcutUseCase$addInstamartShortcut$1;
        if (continuationImpl instanceof InstamartAppShortcutUseCase$addInstamartShortcut$1) {
            instamartAppShortcutUseCase$addInstamartShortcut$1 = (InstamartAppShortcutUseCase$addInstamartShortcut$1) continuationImpl;
            int i2 = instamartAppShortcutUseCase$addInstamartShortcut$1.f42464c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                instamartAppShortcutUseCase$addInstamartShortcut$1.f42464c = i2 - Integer.MIN_VALUE;
            } else {
                instamartAppShortcutUseCase$addInstamartShortcut$1 = new InstamartAppShortcutUseCase$addInstamartShortcut$1(this, continuationImpl);
            }
        } else {
            instamartAppShortcutUseCase$addInstamartShortcut$1 = new InstamartAppShortcutUseCase$addInstamartShortcut$1(this, continuationImpl);
        }
        Object obj = instamartAppShortcutUseCase$addInstamartShortcut$1.f42463a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = instamartAppShortcutUseCase$addInstamartShortcut$1.f42464c;
        if (i3 == 0) {
            l.b(obj);
            if (this.f42467a == InstamartShortcutInfo.HasInstamartShortcut) {
                return Unit.f87273a;
            }
            instamartAppShortcutUseCase$addInstamartShortcut$1.f42464c = 1;
            j jVar = j.f68037a;
            Object objF = j.f(context, instamartAppShortcutUseCase$addInstamartShortcut$1);
            if (objF != obj2) {
                objF = Unit.f87273a;
            }
            if (objF == obj2) {
                return obj2;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        this.f42467a = InstamartShortcutInfo.HasInstamartShortcut;
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Context context, ContinuationImpl continuationImpl) {
        InstamartAppShortcutUseCase$removeInstamartShortcut$1 instamartAppShortcutUseCase$removeInstamartShortcut$1;
        if (continuationImpl instanceof InstamartAppShortcutUseCase$removeInstamartShortcut$1) {
            instamartAppShortcutUseCase$removeInstamartShortcut$1 = (InstamartAppShortcutUseCase$removeInstamartShortcut$1) continuationImpl;
            int i2 = instamartAppShortcutUseCase$removeInstamartShortcut$1.f42466c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                instamartAppShortcutUseCase$removeInstamartShortcut$1.f42466c = i2 - Integer.MIN_VALUE;
            } else {
                instamartAppShortcutUseCase$removeInstamartShortcut$1 = new InstamartAppShortcutUseCase$removeInstamartShortcut$1(this, continuationImpl);
            }
        } else {
            instamartAppShortcutUseCase$removeInstamartShortcut$1 = new InstamartAppShortcutUseCase$removeInstamartShortcut$1(this, continuationImpl);
        }
        Object obj = instamartAppShortcutUseCase$removeInstamartShortcut$1.f42465a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = instamartAppShortcutUseCase$removeInstamartShortcut$1.f42466c;
        if (i3 == 0) {
            l.b(obj);
            if (this.f42467a == InstamartShortcutInfo.DoesNotHaveInstamartShortcut) {
                return Unit.f87273a;
            }
            instamartAppShortcutUseCase$removeInstamartShortcut$1.f42466c = 1;
            Object objN = j.f68037a.n(context, instamartAppShortcutUseCase$removeInstamartShortcut$1);
            if (objN != coroutineSingletons) {
                objN = Unit.f87273a;
            }
            if (objN == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        this.f42467a = InstamartShortcutInfo.DoesNotHaveInstamartShortcut;
        return Unit.f87273a;
    }
}
