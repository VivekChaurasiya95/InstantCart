package in.swiggy.address.formV2.statemanagers;

import in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceRecordingState;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f28000a;

    static {
        int[] iArr = new int[VoiceRecordingState.values().length];
        try {
            iArr[VoiceRecordingState.RECORDING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f28000a = iArr;
    }
}
