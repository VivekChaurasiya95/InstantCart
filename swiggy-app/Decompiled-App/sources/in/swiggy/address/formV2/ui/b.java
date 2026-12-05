package in.swiggy.address.formV2.ui;

import android.view.View;
import in.swiggy.address.formV2.ui.voice.VoiceRecordingAction;
import in.swiggy.android.addresskit.models.AddressTag;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28140a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f28141c;

    public /* synthetic */ b(int i2, View view, Function1 function1) {
        this.f28140a = i2;
        this.b = view;
        this.f28141c = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AddressTag addressTag;
        int i2 = this.f28140a;
        Function1 function1 = this.f28141c;
        View view = this.b;
        switch (i2) {
            case 0:
                VoiceRecordingAction voiceRecordingAction = (VoiceRecordingAction) obj;
                voiceRecordingAction.getClass();
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                function1.invoke(voiceRecordingAction);
                break;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                if (iIntValue == 0) {
                    addressTag = AddressTag.HOUSE;
                } else if (iIntValue != 1) {
                    addressTag = iIntValue != 2 ? AddressTag.HOUSE : AddressTag.OTHER;
                } else {
                    addressTag = AddressTag.OFFICE;
                }
                function1.invoke(addressTag);
                break;
            case 2:
                in.swiggy.address.formV2.statemanagers.common.e eVar = (in.swiggy.address.formV2.statemanagers.common.e) obj;
                eVar.getClass();
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                function1.invoke(eVar);
                break;
            default:
                in.swiggy.address.formV2.statemanagers.common.e eVar2 = (in.swiggy.address.formV2.statemanagers.common.e) obj;
                eVar2.getClass();
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                function1.invoke(eVar2);
                break;
        }
        return Unit.f87273a;
    }
}
