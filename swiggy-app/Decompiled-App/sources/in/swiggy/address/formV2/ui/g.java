package in.swiggy.address.formV2.ui;

import in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceRecordingState;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f28252a;

    static {
        int[] iArr = new int[VoiceRecordingState.values().length];
        try {
            iArr[VoiceRecordingState.RECORDING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[VoiceRecordingState.PLAYING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f28252a = iArr;
    }
}
