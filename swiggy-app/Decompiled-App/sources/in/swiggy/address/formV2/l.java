package in.swiggy.address.formV2;

import in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceRecordingState;
import kotlin.Unit;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27860a;
    public final /* synthetic */ m b;

    public /* synthetic */ l(m mVar, int i2) {
        this.f27860a = i2;
        this.b = mVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f27860a;
        m mVar = this.b;
        switch (i2) {
            case 0:
                mVar.J3((in.swiggy.address.formV2.data.c) obj);
                break;
            case 1:
                mVar.J3((in.swiggy.address.formV2.data.c) obj);
                break;
            case 2:
                mVar.J3((in.swiggy.address.formV2.data.c) obj);
                break;
            case 3:
                mVar.K3((in.swiggy.address.formV2.data.h) obj);
                break;
            default:
                VoiceRecordingState voiceRecordingState = (VoiceRecordingState) obj;
                in.swiggy.address.formV2.analytics.b bVar = mVar.f27868i;
                bVar.getClass();
                voiceRecordingState.getClass();
                in.swiggy.address.formV2.analytics.b.j(bVar, "impression-vn", voiceRecordingState.name(), null, 12);
                break;
        }
        return Unit.f87273a;
    }
}
