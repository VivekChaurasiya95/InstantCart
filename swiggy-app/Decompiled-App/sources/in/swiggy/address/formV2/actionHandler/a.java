package in.swiggy.address.formV2.actionHandler;

import in.swiggy.address.formV2.ui.voice.VoiceRecordingAction;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f27831a;

    static {
        int[] iArr = new int[VoiceRecordingAction.values().length];
        try {
            iArr[VoiceRecordingAction.PLAY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[VoiceRecordingAction.PAUSE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[VoiceRecordingAction.RECORD.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[VoiceRecordingAction.STOP.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[VoiceRecordingAction.DELETE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[VoiceRecordingAction.RETRY.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[VoiceRecordingAction.DELETE_DIALOG.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        f27831a = iArr;
    }
}
