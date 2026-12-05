package in.swiggy.android.rive;

import app.rive.runtime.kotlin.core.ViewModelTriggerProperty;
import kotlin.Unit;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewModelTriggerProperty.TriggerUnit f62920a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f62921c;

    public i(ViewModelTriggerProperty.TriggerUnit triggerUnit, j jVar, String str) {
        this.f62920a = triggerUnit;
        this.b = jVar;
        this.f62921c = str;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        if (((ViewModelTriggerProperty.TriggerUnit) obj) != this.f62920a) {
            j.a(this.b, this.f62921c, true);
        }
        return Unit.f87273a;
    }
}
