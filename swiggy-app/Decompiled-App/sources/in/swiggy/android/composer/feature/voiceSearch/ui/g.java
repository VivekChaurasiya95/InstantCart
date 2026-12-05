package in.swiggy.android.composer.feature.voiceSearch.ui;

import in.swiggy.android.composer.feature.voiceSearch.data.VoiceSearchStates;
import in.swiggy.android.dls.theme.ThemeType;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f38993a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[ThemeType.values().length];
        try {
            iArr[ThemeType.POP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ThemeType.INSTAMART_LIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f38993a = iArr;
        int[] iArr2 = new int[VoiceSearchStates.values().length];
        try {
            iArr2[VoiceSearchStates.VOICE_BEGINNING.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[VoiceSearchStates.VOICE_LISTENING.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[VoiceSearchStates.VOICE_COMPLETE.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[VoiceSearchStates.VOICE_ERROR.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        b = iArr2;
    }
}
