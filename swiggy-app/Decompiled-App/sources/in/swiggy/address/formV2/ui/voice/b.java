package in.swiggy.address.formV2.ui.voice;

import in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceRecordingState;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f28338a;

    static {
        int[] iArr = new int[VoiceRecordingState.values().length];
        try {
            iArr[VoiceRecordingState.IDLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[VoiceRecordingState.RECORDED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[VoiceRecordingState.PLAYING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[VoiceRecordingState.PAUSED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[VoiceRecordingState.RECORDING.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[VoiceRecordingState.DOWNLOADING.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[VoiceRecordingState.DOWNLOAD_FAILED.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[VoiceRecordingState.RETRY_FAILED.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[VoiceRecordingState.UNKNOWN_ERROR.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        f28338a = iArr;
    }
}
