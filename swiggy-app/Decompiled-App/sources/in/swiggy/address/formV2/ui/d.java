package in.swiggy.address.formV2.ui;

import androidx.compose.runtime.h1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceRecordingState;
import in.swiggy.address.formV2.ui.voice.VoiceRecordingAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28230a = 0;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28231c;

    public /* synthetic */ d(h1 h1Var, Function1 function1) {
        this.b = h1Var;
        this.f28231c = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f28230a;
        Object obj3 = this.f28231c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                h1 h1Var = (h1) obj4;
                Function1 function1 = (Function1) obj3;
                Lifecycle.Event event = (Lifecycle.Event) obj2;
                ((LifecycleOwner) obj).getClass();
                event.getClass();
                if (event == Lifecycle.Event.ON_PAUSE) {
                    int i3 = g.f28252a[((VoiceRecordingState) h1Var.getValue()).ordinal()];
                    if (i3 == 1) {
                        function1.invoke(VoiceRecordingAction.STOP);
                    } else if (i3 == 2) {
                        function1.invoke(VoiceRecordingAction.PAUSE);
                    }
                }
                break;
            default:
                ((Integer) obj2).getClass();
                j.e((in.swiggy.address.formV2.m) obj4, (in.swiggy.address.formV2.actionHandler.b) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ d(in.swiggy.address.formV2.m mVar, in.swiggy.address.formV2.actionHandler.b bVar, int i2) {
        this.b = mVar;
        this.f28231c = bVar;
    }
}
